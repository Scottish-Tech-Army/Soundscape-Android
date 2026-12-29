package org.scottishtecharmy.ttslogger;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * The files in Download/tts-log, one per app and session, such as
 * lazarillo-2026-12-29_14-03-22.txt. Each line is the time, a tab and the text.
 *
 * An app that has been quiet for SESSION_GAP_MS starts a new file. That is judged
 * by the file's own age rather than by anything held in memory, because Android can
 * stop this engine whenever nothing is being said, and some apps connect afresh for
 * every utterance. Moving or deleting a file also makes the next utterance start one.
 */
final class SpeechLog {
    static final String TAG = "TtsLogger";
    private static final long SESSION_GAP_MS = 10 * 60 * 1000;
    private static final DateTimeFormatter FILE_TIME =
            DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss", Locale.ROOT);
    private static final DateTimeFormatter LINE_TIME =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSxxx", Locale.ROOT);

    private SpeechLog() {}

    /** Writes what the app with this uid said; returns the file, or null if it couldn't. */
    static File said(Context context, int uid, String text) {
        PackageManager pm = context.getPackageManager();
        String[] packages = pm.getPackagesForUid(uid);
        String pkg = packages == null || packages.length == 0 ? "uid-" + uid : packages[0];
        String label = pkg;
        String version = "";
        try {
            PackageInfo info = pm.getPackageInfo(pkg, 0);
            label = info.applicationInfo.loadLabel(pm).toString();
            version = " " + info.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            // keep the package name
        }
        String name = fileName(label);
        if (name.isEmpty()) {
            name = pkg;
        }

        File dir = new File(Environment.getExternalStoragePublicDirectory(
                Environment.DIRECTORY_DOWNLOADS), "tts-log");
        dir.mkdirs();
        File file = current(dir, name);
        if (file == null) {
            file = new File(dir, name + "-" + LocalDateTime.now().format(FILE_TIME) + ".txt");
            if (!append(file, "# " + label + " (" + pkg + version + "), Android "
                    + Build.VERSION.RELEASE + ", " + Build.MODEL + "\n")) {
                return null;
            }
        }
        Log.i(TAG, name + ": " + text);
        return line(file, text) ? file : null;
    }

    static boolean line(File file, String text) {
        return append(file, OffsetDateTime.now().format(LINE_TIME) + "\t"
                + text.replaceAll("\\s+", " ").trim() + "\n");
    }

    /** "Lazarillo" gives "lazarillo", "Android Accessibility Suite" "android-accessibility-suite". */
    private static String fileName(String label) {
        return label.toLowerCase(Locale.ROOT)
                .replaceAll("[^\\p{L}\\p{M}\\p{N}]+", "-")
                .replaceAll("^-|-$", "");
    }

    /** The app's newest file, if it was written to recently enough to carry on with. */
    private static File current(File dir, String name) {
        File newest = null;
        File[] files = dir.listFiles((d, f) -> f.startsWith(name + "-")
                && f.substring(name.length() + 1)
                        .matches("\\d{4}-\\d\\d-\\d\\d_\\d\\d-\\d\\d-\\d\\d\\.txt"));
        if (files != null) {
            for (File f : files) {
                if (newest == null || f.getName().compareTo(newest.getName()) > 0) {
                    newest = f;
                }
            }
        }
        return newest != null
                && System.currentTimeMillis() - newest.lastModified() < SESSION_GAP_MS
                ? newest : null;
    }

    private static boolean append(File file, String text) {
        try (FileOutputStream out = new FileOutputStream(file, true)) {
            out.write(text.getBytes(StandardCharsets.UTF_8));
            return true;
        } catch (IOException e) {
            Log.e(TAG, "couldn't write " + file, e);
            return false;
        }
    }
}
