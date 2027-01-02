---
title: Catatan rilis
layout: page
nav_order: 5
has_toc: false
lang: id
permalink: /release-notes.html
machine-translated: true
---

# Catatan rilis

Soundscape 2.0 adalah rilis besar dan kini sudah menjadi rilis produksi di Android.
Perubahan paling
menonjol adalah kini Soundscape punya sesuatu yang berguna untuk dikatakan ketika Anda bepergian
dengan mobil, bus, atau kereta, bukan hanya ketika berjalan kaki. Selain itu ada banyak pekerjaan
yang lebih kecil pada cara tempat dideskripsikan, dua puluh satu bahasa baru, dan daftar perbaikan yang
panjang.

Catatan untuk versi lama ada di halaman
[Catatan rilis untuk 1.x]({{ "/v1.0-release-notes.html" | relative_url }}).

## Perubahan di 2.0.136

Inilah perubahan sejak rilis produksi sebelumnya, 2.0.120.

* **Soundscape memperingatkan Anda saat dibuka jika lokasi tidak berfungsi**, dan menjelaskan
  mengapa ia tidak dapat memberi tahu apa yang ada di sekitar Anda: misalnya, karena tidak diizinkan
  menggunakan lokasi Anda, atau karena lokasi dimatikan di ponsel. Peringatan ini dibacakan oleh
  pembaca layar Anda, atau diucapkan oleh Soundscape jika Anda tidak menggunakannya. Di iPhone,
  Soundscape juga memperingatkan jika pemberitahuan akan berhenti saat Anda mengunci ponsel.
* **Layar baru *Pemecahan Masalah* di menu utama** menunjukkan apakah Soundscape memiliki izin dan
  pengaturan ponsel yang diperlukan; ketuk item yang bermasalah untuk memperbaikinya. Layar ini juga
  menunjukkan seberapa akurat lokasi Anda, memutar pesan uji agar Anda dapat memeriksa suara, dan
  memuat *Hubungi Dukungan*. *Atur ulang pengaturan ke default* kini ada di sini, bukan lagi di
  *Pengaturan*.
* **Saat Anda berjalan kaki, Soundscape menyebutkan ke arah mana Anda menyusuri jalan di depan**,
  misalnya *Di depan ada Moor Road, berjalan ke utara*.
* **Tempat dideskripsikan dengan lebih akurat.** Pub tidak lagi disebut *Toko Minuman Keras*, dan
  stasiun pengisian daya tidak lagi disebut *Pom Bensin*. Lebih banyak jenis tempat dideskripsikan,
  seperti escape room dan loker paket, dan gerbang, tangga pagar, serta palang memiliki nama yang
  lebih jelas.
* **Lahan pertanian disebutkan.** Di jalan yang lebih kecil, Soundscape memberi tahu Anda tentang
  lahan pertanian yang memiliki nama saat Anda melewatinya dengan kendaraan. Lahan pertanian tanpa
  nama kini disebut *Lahan Pertanian*, baik saat Anda berjalan kaki maupun di *Di Sekitar Saya* dan
  *Di Depan Saya*.
* **Pengaturan baru, *Mode arah***, yang menggantikan *Mode arah relatif*. Pilihan bawaan, *Arah
  mata angin*, bekerja seperti sebelumnya: *Di Sekitar Saya*, *Di Depan Saya*, dan *Penanda
  Terdekat* menyebutkan arah mata angin, sedangkan pengumuman otomatis memakai kiri, kanan, dan
  lurus. Jika Anda memilih *Posisi jam*, *Derajat*, atau *Kiri/Kanan*, pilihan itu kini juga berlaku
  untuk *Di Sekitar Saya*, *Di Depan Saya*, dan *Penanda Terdekat*, tidak hanya untuk pengumuman
  otomatis. Arah perjalanan Anda selalu disebutkan sebagai arah mata angin.
* **Tiga suara dari aplikasi Soundscape asli kembali**: suara saat Soundscape dimulai atau bangun,
  suara saat Anda membisukan suar, dan suara sebelum Soundscape memberi tahu jalan mana yang ada di
  depan Anda atau jalan mana yang sedang Anda lalui.
* ***Lokasi Saya* menyebutkan nomor rumah atau tempat terdekat dari arah tempat itu berada**, bukan
  dari tempat Anda berdiri, sehingga Anda dapat mendengar di sisi mana letaknya.
* ***Lokasi Saya* menjawab lebih cepat** saat koneksi internet lambat dan ponsel Anda sudah
  mengetahui alamatnya.
* **Perbaikan suar.** Suar yang sempat senyap kini terdengar lagi ketika Anda membatalkan bisu, atau
  setelah panggilan telepon atau pergantian headphone. Suar atau rute baru selalu dimulai tanpa
  bisu, meskipun Anda membisukan yang sebelumnya. Menekan berikutnya atau sebelumnya dengan cepat
  saat mengikuti rute tidak lagi membuat suar yang salah berbunyi, dan *Hentikan Suar* dari pintasan
  atau asisten suara kini juga menghapus suar dari layar utama.
* **Di Android, pemberitahuan tidak lagi terpotong** saat ponsel yang sibuk lambat menghasilkan
  ucapan. Hal ini juga bisa membuat pemberitahuan berikutnya tidak diucapkan.
* **Di Android, pemberitahuan tidak lagi hilang** saat ponsel baru saja menutup mesin suaranya untuk
  mengosongkan memori dan dapat memulainya kembali dengan cepat.
* **Di Android, pemberitahuan tidak lagi berhenti selama beberapa menit** saat mesin suara ponsel
  gagal mulai berbicara.
* Di Android, crash yang dapat terjadi saat headphone atau perangkat audio lain terputus telah
  diperbaiki.
* Di iPhone, membuka *Pengaturan* tidak lagi membuat aplikasi mogok setelah Anda mengubah beberapa
  sakelar di sana.
* ***Penanda dibuat* dan *Rute dibuat* diucapkan lagi** saat Anda menyimpan penanda atau rute.
* **Pencarian alamat menampilkan hasil terdekat lebih dahulu**, jika beberapa kota memiliki alamat
  yang sama.
* **Nama tempat.** Sebuah tempat disebut dengan namanya dalam bahasa Anda, lalu dengan nama bahasa
  Inggrisnya jika bahasa Anda ditulis dengan huruf Latin, dan jika tidak, dengan nama lokalnya.
  Ejaan huruf Latin buatan komputer tidak lagi digunakan.
* **Peta offline dapat dibagikan kepada orang lain**, yang dapat memasangnya tanpa mengunduh apa
  pun. Lihat [Berbagi peta offline](#sharing-offline-maps) untuk mengetahui kapan ini berguna dan
  bagaimana caranya.
* **Detail peta offline menampilkan tanggal pembuatannya**, sehingga Anda dapat membandingkan peta
  di ponsel dengan yang terbaru.
* **Peta offline menyebutkan cakupannya**: kota dan sekitarnya, seluruh negara bagian atau provinsi,
  atau seluruh negara. Beberapa di antaranya, seperti Quebec dan New York, bernama sama dengan
  sebuah kota di dalamnya.
* **Pemberitahuan dan nama tempat lebih jelas di sebagian besar bahasa**, dengan banyak perbaikan
  tata bahasa dan susunan kata. Sebagian besar dibuat dengan AI dan belum diperiksa oleh penutur
  asli, jadi beri tahu kami lewat *Hubungi Dukungan* jika ada yang terdengar salah.

### Berbagi peta offline {#sharing-offline-maps}

Dengan peta offline, Soundscape berfungsi tanpa koneksi internet. Sebelumnya, setiap orang harus
mengunduh petanya sendiri. Sekarang satu orang dapat mengunduh peta lalu memberikannya kepada orang
lain, yang berguna ketika:

* seseorang tidak dapat mengunduh peta karena koneksinya lambat atau tidak stabil, atau tidak dapat
  menjangkau server kami
* data seluler mahal atau terbatas: peta dapat dikirim langsung ke ponsel di dekat Anda tanpa
  memakai data
* sebuah kelompok pergi ke tempat yang sama, dan hanya satu orang yang perlu mengunduh petanya.

Untuk memberikan peta yang sudah diunduh kepada orang lain, buka *Peta offline*, pilih petanya, lalu
pilih *Bagikan peta offline*. File peta sering kali terlalu besar untuk email, tetapi dapat dikirim
lewat banyak aplikasi pesan atau langsung ke ponsel di dekat Anda. Di ponsel Android, *Simpan
salinan* menyimpan file di tempat yang Anda pilih, misalnya drive USB.

Untuk mengirim peta ke ponsel di dekat Anda, gunakan Quick Share di Android atau AirDrop di iPhone.
Di iPhone, Anda juga dapat menyimpan peta di aplikasi File dari opsi berbagi.

Jika Anda tidak dapat mengunduh peta offline, orang yang bisa dapat mengirimkan file petanya kepada
Anda, misalnya lewat aplikasi pesan. Untuk memasangnya, buka *Peta offline*, pilih *Impor peta
offline dari file*, lalu pilih filenya.

Anda juga dapat membuka file dengan Soundscape langsung dari aplikasi tempat Anda menerimanya. Peta
dapat dibagikan antara Android dan iPhone, tetapi kedua orang memerlukan versi Soundscape ini atau
yang lebih baru.

## Perubahan antara 2.0.95 dan 2.0.120

Kami telah memperbaiki beberapa masalah yang dilaporkan sejak 2.0.95, dan pemberitahuan kini lebih
andal serta alamat lebih akurat:

* Pemberitahuan saat berjalan kaki dimulai lebih cepat setelah Anda turun dari bus atau mobil, dan
  Soundscape lebih cepat menyadari bahwa kereta Anda telah meninggalkan stasiun.
* Pemberitahuan persimpangan lebih jelas dan akurat, termasuk saat Anda berjalan di trotoar yang
  dipetakan terpisah dari jalan. Dua persimpangan berjarak beberapa meter yang menuju ke tempat yang
  sama kini hanya diumumkan sekali.
* Soundscape memberi tahu Anda saat sebuah jalan berakhir di gerbang yang tidak bisa Anda lewati.
* Jalur di sekitar stasiun dijelaskan lebih baik, misalnya *Jalur ke Peron*, dan jalur bersama untuk
  pejalan kaki dan sepeda, seperti jalur di tepi kanal, diumumkan saat Anda memasukinya alih-alih
  dianggap sebagai trotoar sebuah jalan.
* *Lokasi Saya* tidak lagi diam saat koneksi jaringan lemah.
* Masalah saat mengunduh peta offline telah diperbaiki.
* Jalan-jalan di persimpangan selalu dijelaskan berurutan dari kiri ke kanan.
* Nomor rumah ditemukan dengan lebih andal ketika alamat menulis nama jalan secara berbeda dari
  peta, misalnya dengan atau tanpa tanda aksen atau dalam bentuk singkatan.
* Sungai yang dipetakan sebagai area perairan kini disebut dengan nama sungainya.
* Bahasa Lituania telah ditambahkan, dan banyak terjemahan kini menjelaskan jalur kereta atau trem
  tanpa nama dengan benar, bukan menyebut kereta atau tremnya.

Beberapa hal kini bekerja sedikit berbeda. Soundscape kini dapat menggunakan penghitung langkah di
ponsel Anda untuk mengetahui kapan Anda berjalan, sehingga lebih cepat menyadari bahwa Anda turun
dari kendaraan atau berhenti; saat pertama kali membuka versi ini, Anda akan diminta izin baru
*Aktivitas fisik* (*Gerakan dan Kebugaran* di iPhone). Suara sekarang dikelompokkan menurut bahasa,
mengetuk salah satunya memutar contoh, dan memilih *Otomatis* memakai suara bawaan untuk bahasa
Anda. Item menu *Bagikan rekaman perjalanan* telah dihapus: saat *Aktifkan perekaman perjalanan*
menyala, *Hubungi Dukungan* menanyakan apakah perjalanan yang terekam akan disertakan, dan rekaman
itu kini selalu mencakup satu jam terakhir. Anda dapat kembali memilih bahasa aplikasi di
*Pengaturan*. Di iPhone, penyiapan kini langsung meminta akses lokasi dan izin baru di awal, serta
menjelaskan cara mengizinkan akses lokasi *Selalu*, yang diperlukan Soundscape agar tetap berfungsi
di saku Anda.

## Yang baru di 2.0

* **Pengumuman saat bepergian dengan mobil, bus, atau kereta.** Soundscape mengenali bahwa Anda
  bergerak dengan kecepatan tinggi dan mendeskripsikan perjalanan Anda alih-alih lingkungan terdekat.
* **Pemberitahuan saat Anda melintasi perairan dan rel kereta.** Sungai, kanal, teluk, dan jalur rel
  diumumkan saat Anda melintasinya, baik ketika berjalan maupun saat bepergian.
* **Pilih seberapa banyak yang dikatakan Soundscape.** Pengaturan baru *Tingkat Detail Pemberitahuan*
  membuat Soundscape lebih tenang di tempat ramai, dan *Tempat yang Diberitahukan* memungkinkan Anda
  memilih jenis tempat yang ingin Anda dengar. Anda dapat mengubah tingkat detail dengan tombol
  headphone sambil berjalan.
* **Ketahui seberapa jauh persimpangan berikutnya.** Persimpangan diumumkan pada jarak yang tetap saat
  Anda mendekat, dan pemberitahuannya kini menyebutkan jarak ke tepi trotoar.
* **Cari jenis tempat, atau koordinat.** Cari "apotek" atau "halte bus" untuk menemukan yang terdekat,
  apa pun namanya, atau tempelkan koordinat, tautan peta, atau Plus Code.
* **Tombol terpisah untuk Penanda dan Rute.** Layar *Penanda dan Rute* beserta dua tabnya telah
  dipisah menjadi layar *Penanda* dan layar *Rute*, masing-masing dengan tombolnya sendiri di layar
  utama. Layar Penanda memiliki tombol *Baru* untuk menyimpan lokasi Anda saat ini atau tempat di
  sekitar.
* **Buka tempat di aplikasi peta lain**, seperti Google Maps, dari Detail Lokasi atau dari daftar.
* **Lebih banyak dari suar di layar utama.** Kini suar menampilkan jarak dan arah, dan punya aksi
  pembaca layar untuk memberitahukan suar, mendengar lebih banyak tentangnya, atau menyimpannya sebagai
  penanda.
* **Alamat dan nama tempat yang lebih baik.** Tempat yang tidak punya alamat sendiri kini mendapat
  nama jalan dan kawasan tempatnya berada, nomor rumah dicocokkan dengan sisi jalan yang benar, dan
  halte bus di Britania Raya memakai nama resminya.
* **Dua puluh satu bahasa baru**, sehingga totalnya menjadi 47. Situs dokumentasi ini juga diterjemahkan.
* **Bangun Saat Pergi.** Saat Anda memasukkan Soundscape ke Mode Tidur, tombol baru *Bangun Saat
  Pergi* akan memasukkannya ke Mode Tunda, dan Soundscape bangun sendiri ketika Anda pergi.
* **Jarak yang lebih ringkas dan wajar**, dengan satuan lebih besar saat Anda bergerak cepat.
* **Jalan keluar yang lebih cepat.** *Keluar dari Soundscape* kini berada di bagian atas menu utama.
* **Peningkatan peta luring**, termasuk memperbarui peta yang sudah diunduh di tempatnya dan peta
  wilayah yang tersedia di situs ini.
* **Banyak pekerjaan aksesibilitas** dengan TalkBack, terutama di sekitar layar awal.
* **Sangat banyak perbaikan mogok dan kestabilan.**

Kendali suara **dihapus** di 2.0. Lihat [Fitur yang dihapus](#things-that-have-been-removed) di
bawah untuk mengetahui apa yang bisa Anda lakukan sebagai gantinya.

---

## Lebih rinci

### Bepergian dengan mobil, bus, atau kereta

Ini adalah fitur baru terbesar bagi pengguna yang sudah ada. Sebelumnya Soundscape hampir tidak punya
apa pun untuk dikatakan begitu Anda masuk ke kendaraan: ia terus mendeskripsikan lingkungan terdekat,
yang pada kecepatan tinggi berarti aliran hal-hal yang sudah lama Anda lewati.

Soundscape kini menyadari bahwa Anda bergerak lebih cepat daripada kecepatan berjalan dan mengubah apa
yang disampaikannya. Tidak ada yang perlu dinyalakan, dan semuanya kembali normal dengan sendirinya
begitu Anda melambat atau turun dan berjalan.

Selama perjalanan Anda akan mendengar:

* **Di mana Anda berada**, sesekali — jalan yang Anda lalui dan arah Anda, misalnya «Melaju ke utara
  di M8». Jalan bernomor diumumkan dengan nomornya, dan Soundscape tidak mengumumkan ulang jalan yang
  sama setiap kali nama jalannya berubah. Sebuah jalan baru disebutkan setelah Anda melewatinya sejauh beberapa saat, sehingga serangkaian belokan di kompleks perumahan tidak memicu pemberitahuan di setiap tikungan.
* **Kota dan desa** yang Anda tuju, lengkap dengan jaraknya, serta yang Anda tinggalkan atau sekadar
  Anda lewati.
* **Simpang susun dan pintu keluar jalan tol** saat Anda mencapainya. Hanya yang ada di jalur yang Anda lalui — bukan di jalan yang Anda lewati di dekatnya, atau di sisi lain jalan tol.
* **Penanda besar** yang Anda lewati, seperti taman, rumah sakit, stadion, dan pusat perbelanjaan.
* **Halte bus, trem, dan stasiun kereta** yang Anda lewati. Soundscape hanya menyebut halte di sisi
  jalan Anda, karena yang di seberang melayani arah sebaliknya.
* **Sungai, kanal, dan rel kereta yang Anda lintasi.**
* **Terowongan**, yang terutama menjelaskan mengapa Soundscape sebentar lagi akan senyap — di dalamnya
  tidak ada sinyal GPS.

Di **kereta**, Soundscape mengetahui bahwa Anda berada di jalur rel, bukan di jalan raya, dan
memberitahu kota-kota yang Anda lewati serta seberapa jauh Anda telah melaju sejak stasiun terakhir.
Menentukan hal ini lebih sulit daripada kedengarannya, karena jalan tol dan jalur rel sering dibangun
berdampingan sepanjang berkilo-kilometer, sehingga sebagian besar pekerjaan pada rilis ini dicurahkan
untuk tidak salah mengira yang satu sebagai yang lain.

Pengumuman biasa untuk pejalan kaki — toko di dekat sini, penyeberangan jalan, dan sebagainya —
sengaja ditahan selama perjalanan, dan jarak saat sesuatu diumumkan diperlebar cukup jauh agar Anda
mengetahuinya sebelum terlewat.

### Persimpangan

Pertanyaan yang paling sering tentang pemberitahuan persimpangan adalah seberapa jauh sebenarnya
persimpangan itu. Kini Soundscape memberitahukannya: "Persimpangan berjarak 30 meter". Jarak diukur ke
tepi trotoar jalan yang akan Anda seberangi, bukan ke tengah persimpangan, karena di situlah Anda
benar-benar berhenti.

Pemberitahuan juga datang pada titik yang lebih tetap. Sebelumnya pemberitahuan bisa datang 45 meter
atau 10 meter sebelumnya, tanpa ada yang membedakan keduanya. Kini pemberitahuan menunggu sampai
persimpangan berjarak sekitar 30 meter, sehingga jaraknya selalu berarti kurang lebih sama.

### Melintasi perairan dan rel kereta

Soundscape kini memberitahu Anda saat melintasi sungai, kanal, teluk, atau jalur rel. Ini berlaku baik
saat berjalan maupun saat bepergian, dan mencakup lewat di bawah sebagaimana lewat di atas, sehingga
jembatan penyeberangan maupun terowongan pejalan kaki sama-sama dideskripsikan.

### Memilih seberapa banyak yang dikatakan Soundscape

Hal yang paling sering kami dengar tentang Soundscape adalah terlalu banyak bicara di tempat ramai
seperti pusat kota. Bagian *Kelola Pemberitahuan* di *Pengaturan* kini punya tiga pengaturan sebagai
pengganti daftar sakelar yang lama:

* **Tingkat Detail Pemberitahuan** berupa Senyap, Esensial, Sederhana, atau Rinci. *Rinci* adalah yang
  selama ini dilakukan Soundscape, dan menjadi pengaturan awal. *Sederhana* melewatkan jalan setapak
  kecil dan jalan servis serta lebih jarang mengulang. *Esensial* hanya menyebutkan jalan, persimpangan,
  dan landmark. *Senyap* tidak memberikan pemberitahuan otomatis sama sekali, sementara suar, rute,
  dan tombol di layar utama tetap berfungsi. Pengaturan ini menggantikan sakelar lama *Izinkan
  Pemberitahuan*; jika sakelar itu mati, Tingkat Detail Pemberitahuan kini diatur ke Senyap. Tingkat ini juga berlaku saat bepergian: *Sederhana* lebih jarang menyebutkan jalan yang Anda lalui, dan *Esensial* hanya menyebutkan jalan utama dan jalan bernomor serta mengabaikan halte bus.
* **Jalan dan Persimpangan** menyalakan atau mematikan pemberitahuan tentang persimpangan dan jalan
  yang sedang Anda lalui.
* **Tempat yang Diberitahukan** adalah daftar yang bisa dicentang: Semua, Landmark, Transportasi Umum,
  Makanan dan Minuman, Toko Kelontong dan Swalayan, Bank dan ATM, atau Tanpa Tempat. Centang sebanyak
  yang Anda mau, misalnya landmark dan halte bus. Penanda Anda selalu diberitahukan.

Tingkat detail yang pas berubah saat Anda berjalan, jadi Anda tidak perlu masuk ke Pengaturan untuk
mengubahnya. Menekan *Sebelumnya* di headphone menurunkan Tingkat Detail Pemberitahuan satu tingkat
setiap kali, dari Rinci ke Sederhana dan Esensial lalu Senyap, kemudian kembali ke Rinci. Tingkat yang
baru diucapkan setiap kali. Ini berfungsi di kedua mode kontrol media, sehingga tombol headphone sedikit
berubah:

* Di *Mode asli*, *Berikutnya* kini menyebutkan *Di Sekitar Saya* saat tidak ada rute yang diputar,
  dan *Lokasi Saya* tidak lagi ada di tombol. Saat rute diputar, *Berikutnya* dan *Sebelumnya* tetap
  berpindah antar titik rute.
* Di mode *Menu audio*, *Sebelumnya* tidak lagi mundur di menu. *Berikutnya* tetap menelusurinya dan
  *Putar/Jeda* tetap memilih. Penanda dan rute di menu kini diurutkan berdasarkan nama, dan setelah
  Anda memulai salah satunya, menu kembali ke awal alih-alih meninggalkan Anda di dalam daftar.

### Pencarian

Bilah pencarian kini memahami lebih dari sekadar nama tempat:

* **Jenis tempat.** Cari "apotek", "toilet", "ATM", dan seterusnya dalam bahasa Anda sendiri, dan
  Soundscape menampilkan tempat terdekat dari jenis itu, apa pun namanya. Tempat tanpa nama, seperti
  kebanyakan toilet dan bangku, ditampilkan menurut jenisnya, beserta alamatnya.
* **Koordinat, tautan peta, dan Plus Code.** Tempelkan sepasang angka, derajat dan menit, tautan dari
  Google Maps, Apple Maps, atau OpenStreetMap, atau Plus Code, dan Soundscape memberi Anda titik yang
  tepat itu. Sepasang angka saja bisa dibaca dua arah, jadi jika keduanya masuk akal, Anda ditawari
  keduanya, yang terdekat lebih dulu.
* **Pencarian offline.** Pencarian kini selalu juga melihat peta yang telah Anda unduh, selain online,
  sehingga menemukan jauh lebih banyak tempat tanpa nama. Jika Anda mencari tanpa koneksi internet dan
  tidak punya peta offline untuk tempat Anda berada, Soundscape memberitahukannya alih-alih tidak
  menemukan apa pun begitu saja.

### Membuka tempat di aplikasi lain

Detail Lokasi punya tombol baru, **Buka di Aplikasi Peta**, yang menampilkan aplikasi peta dan navigasi
di ponsel Anda. Centang *Selalu gunakan aplikasi ini* dan tombol berubah menjadi, misalnya, *Buka di
Google Maps*, yang langsung membukanya; tekan lama untuk memunculkan daftar lagi. Daftar *Tempat di
Sekitar* dan *Penanda* juga punya aksi pembaca layar *Buka di…* dan *Bagikan*.

### Penanda dan Rute

Penanda dan rute dulu berbagi satu layar, *Penanda dan Rute*, dengan satu tab untuk masing-masing,
dan mudah lupa sedang berada di tab mana. Sekarang keduanya menjadi dua layar terpisah,
masing-masing dengan tombolnya sendiri di layar utama: *Penanda* dan *Rute*, tepat di bawah *Tempat
di Sekitar*.

Setiap layar memiliki tombol *Baru* di pojok kanan atas. Di layar Rute, tombol ini membuat rute
seperti sebelumnya. Di layar Penanda, tombol ini baru: menampilkan *Lokasi Saat Ini* dan kategori
*Tempat di Sekitar*, sehingga Anda dapat menyimpan penanda tanpa harus kembali ke layar utama untuk
mencari tempatnya terlebih dahulu. Pembaca layar mengumumkan tombol-tombol ini sebagai *Penanda
Baru* dan *Rute Baru*.

### Suar dan penanda

* Suar di layar utama kini menampilkan **jarak dan arahnya**, dan pembaca layar membacanya, misalnya,
  sebagai "Suar di Milngavie Library, 390 meter, tenggara". Rute menampilkan jarak ke titik rute saat
  ini dengan cara yang sama.
* Suar punya tiga **aksi pembaca layar**: *Beritahukan Suar* menyebutkan lokasinya, *Info
  Selengkapnya* menambahkan alamat, dan *Tambahkan ke Penanda* menyimpannya.
* Anda bisa lagi **memindahkan penanda** dengan menyeret peta dari layar *Edit Penanda*.

### Alamat dan nama tempat yang lebih baik

Banyak upaya dicurahkan agar Soundscape mendeskripsikan tempat sebagaimana manusia melakukannya:

* Tempat yang tidak punya alamat sendiri kini dideskripsikan dengan jalan dan kawasan tempatnya
  berada, alih-alih dibiarkan samar.
* Nomor rumah dicocokkan dengan sisi jalan yang benar. Sebelumnya sebuah alamat bisa dilaporkan dari
  trotoar seberang.
* Alamat sebuah tempat tidak lagi mengulang nama tempat itu sendiri.
* Halte bus di Britania Raya memakai nama resmi angkutan umum, biasanya yang tercantum di jadwal dan
  di papan halte.
* Jalan setapak tanpa nama yang menyusuri sungai atau kanal kini dinamai sesuai perairan yang
  diikutinya.
* Jalan setapak dan jalan tanpa nama dideskripsikan dengan lebih masuk akal, dan kata-kata yang
  dipakai untuknya diterjemahkan dengan benar alih-alih muncul dalam bahasa Inggris.

### Bahasa

Dua puluh satu bahasa baru ditambahkan di 2.0: Arab, Bengali, Bulgaria, Katalan, Kroasia, Ceko, Hausa,
Hungaria, Indonesia, Korea, Lituania, Marathi, Serbia, Slovakia, Slovenia, Swahili, Tamil, Telugu, Thai, Urdu,
dan Vietnam. Semua bahasa ini masih dalam tahap alfa, dan kami sangat ingin mendapat masukan tentang
ketepatannya. Secara keseluruhan Soundscape kini tersedia dalam 47 bahasa, dan situs dokumentasi ini
juga telah diterjemahkan.

Bahasa Arab Mesir digabungkan ke dalam bahasa Arab, dan bahasa Luganda ditarik, karena keduanya tidak
punya cukup teks terjemahan untuk bisa berguna.

Terjemahan adalah kerja komunitas dan kami menyambut bantuan Anda, atau koreksi di tempat yang terbaca
janggal. Setiap teks dapat diperbaiki di
<https://hosted.weblate.org/projects/soundscape-android/androidkmp/>.

### Mode Tidur

Mode Tidur kini punya tombol baru, ***Bangun Saat Pergi***. Jika Anda memilihnya, Soundscape masuk
ke Mode Tunda: Soundscape tetap diam sampai Anda meninggalkan kawasan tersebut, lalu bangun sendiri.
Ini berguna ketika Anda tiba di suatu tempat dan ingin tenang sampai berangkat lagi.

### Jarak dan ucapan

Jarak yang diucapkan dibuat lebih ringkas dan wajar, dan Soundscape kini beralih ke satuan yang lebih
besar saat Anda bergerak cepat — mil atau kilometer alih-alih hitungan panjang dalam kaki atau meter.
Setiap bahasa menentukan sendiri cara menyebut jarak pecahan, yang sebelumnya dipaksakan ke pola
berbentuk Inggris.

### Peta luring

Peta luring hadir di 1.0 dan terus disempurnakan:

* Peta yang sudah diunduh kini dapat diperbarui di tempatnya ketika tersedia versi lebih baru, dari
  layar detail petikan peta.
* Peta yang tidak dapat dipakai — misalnya unduhan yang rusak — kini ditandai dengan jelas alih-alih
  gagal diam-diam.
* Unduhan lebih andal, dan layar menunjukkan apa yang sedang terjadi saat daftar peta yang tersedia
  diambil, alih-alih pemutar muat satu layar penuh.
* Unduhan yang selesai baru tampil sebagai selesai ketika benar-benar siap dipakai.
* Di situs ini tersedia
  [peta wilayah yang tersedia]({{ "/users/help-offline-map-extracts.html" | relative_url }}).

### Aksesibilitas

Banyak sekali pekerjaan dicurahkan pada perilaku pembaca layar, terutama di layar awal tempat fokus
dulu melompat ke tempat yang keliru. Peningkatan lain mencakup pembacaan ukuran berkas dan angka
desimal yang lebih baik, petunjuk «ketuk dua kali untuk...» yang benar pada bahasa yang meletakkan
kata kerja di akhir, serta petunjuk yang masuk akal di tempat yang sebelumnya tidak diatur sama sekali.

### Menu dan navigasi

* **Keluar dari Soundscape** kini menjadi butir pertama di menu utama, bukan berada lebih ke bawah.
* Menu utama tidak lagi menyisakan pita layar di satu sisi, yang dulu memberi pengguna pembaca layar
  area sentuh tambahan yang membingungkan.
* Gestur kembali sistem tidak lagi melewati satu tingkat saat Anda menelusuri kategori di «Tempat
  Terdekat».
* *Tutorial audio* berganti nama menjadi **tutorial terpandu**.
* Pengaturan telah dirapikan, dan *Atur ulang pengaturan ke default* kini benar-benar membersihkan semuanya.

### Kestabilan

2.0 memuat daftar panjang perbaikan mogok dan macet, di antaranya aplikasi macet di layar pembuka,
macet saat menyetel ulang pengaturan, mogok karena peta unduhan yang rusak, mogok saat membuka detail
rute dari layar utama, mogok saat mengganti bahasa, serta beberapa masalah yang dilaporkan otomatis
melalui Play Store. Perilaku terkait baterai dan pengaktifan juga dibuat lebih tangguh pada ponsel
yang menutup aplikasi latar secara agresif.

### Fitur yang dihapus
{: #things-that-have-been-removed }

* **Kendali suara** telah dihapus. Fitur ini tidak pernah bekerja cukup andal untuk dipertahankan, dan
  tombol media pada headphone mencakup sebagian besar kebutuhan yang sama — lihat
  [Bantuan penggunaan tombol media]({{ "/users/help-using-media-controls.html" | relative_url }}).
  Soundscape juga sudah siap untuk perintah suara melalui Gemini di Android 16 atau lebih baru, tetapi
  perintah itu baru akan berfungsi setelah Google merilis dukungannya di Gemini.

## Cara memberi tahu kami tentang masalah

Jika ada yang tidak beres, kami ingin mendengarnya. Kirim surel ke Help Desk di
<{{ site.support_email }}>, atau bertanyalah di Slack jika Anda anggota STA.

Jika sebuah pengumuman keliru atau tidak muncul sama sekali, rekaman perjalanan Anda sangat membantu
kami — kami dapat memutarnya ulang dan melihat persis data apa yang dipakai Soundscape. Petunjuknya
ada di
[Menyediakan rekaman lokasi untuk penelusuran galat]({{ "/testing/test-instructions.html" | relative_url }}#providing-a-debug-location-trace).

## Catatan tentang iPhone

Semua hal di atas adalah tentang aplikasi Android, tetapi ada baiknya mengetahui ke mana sisa
pekerjaan rilis ini pergi. Soundscape kini juga berjalan di iPhone, dan kedua aplikasi dibangun dari
kode bersama yang sama — layar yang sama, kata-kata yang sama, dan pengumuman yang sama. Fitur baru
seperti pengumuman perjalanan di atas dengan demikian tiba di keduanya sekaligus alih-alih ditulis
dua kali. Fondasi bersama itulah yang menjelaskan mengapa 2.0 memakan waktu selama ini, dan itu pula
yang seharusnya membuat rilis mendatang tiba lebih cepat di kedua platform. Aplikasi iPhone kini
tersedia dalam beta publik melalui aplikasi TestFlight dari Apple, dan siapa pun bisa bergabung:
pasang TestFlight dari App Store, lalu buka <https://testflight.apple.com/join/XFb7C5JN> di iPhone
Anda.
