---
title: Versionshinweise
layout: page
nav_order: 5
has_toc: false
lang: de
permalink: /release-notes.html
machine-translated: true
---

# Versionshinweise

Soundscape 2.0 ist eine große Veröffentlichung und ist nun auf Android als Produktionsversion verfügbar.
Die wichtigste Neuerung ist, dass Soundscape nun auch dann etwas Nützliches zu sagen hat, wenn
Sie mit dem Auto, dem Bus oder der Bahn unterwegs sind, und nicht mehr nur zu Fuß. Hinzu kommen viele
kleinere Verbesserungen bei der Beschreibung von Orten, einundzwanzig neue Sprachen und eine lange Liste
von Fehlerbehebungen.

Hinweise zu älteren Versionen finden Sie auf der Seite
[Versionshinweise für 1.x]({{ "/v1.0-release-notes.html" | relative_url }}).

## Änderungen in 2.0.134

Dies sind die Änderungen seit der vorherigen Produktionsversion 2.0.120.

* **Soundscape warnt Sie beim Öffnen, wenn der Standort nicht funktioniert**, und sagt, warum es
  Ihnen nicht mitteilen kann, was um Sie herum ist: zum Beispiel, weil es Ihren Standort nicht
  verwenden darf oder weil der Standort auf Ihrem Telefon ausgeschaltet ist. Die Warnung wird von
  Ihrem Screenreader vorgelesen oder, wenn Sie keinen verwenden, von Soundscape gesprochen. Auf dem
  iPhone warnt es Sie auch, wenn die Ansagen beim Sperren des Telefons aufhören würden.
* **Ein neuer Bildschirm *Problembehandlung* im Hauptmenü** zeigt, ob Soundscape die nötigen
  Berechtigungen und Telefoneinstellungen hat. Tippen Sie auf einen Punkt, der nicht stimmt, um ihn
  zu beheben. Der Bildschirm zeigt außerdem, wie genau Ihr Standort ist, spielt eine Testnachricht
  ab, mit der Sie den Ton prüfen können, und enthält *Support kontaktieren*. *Einstellungen auf
  Standardwerte zurücksetzen* finden Sie jetzt hier statt in den *Einstellungen*.
* **Beim Gehen sagt Soundscape, in welche Richtung Sie auf der Straße vor Ihnen unterwegs sind**,
  zum Beispiel *Voraus Moor Road, in Richtung Norden*.
* **Orte werden genauer beschrieben.** Ein Pub wird nicht mehr als *Spirituosenladen* bezeichnet und
  eine Ladestation nicht mehr als *Tankstelle*. Viele weitere Arten von Orten werden beschrieben,
  etwa Escape-Rooms und Paketautomaten, und Tore, Zauntritte und Schranken haben klarere Namen.
* **Bauernhöfe werden angesagt.** Auf kleineren Straßen nennt Soundscape Bauernhöfe mit Namen, wenn
  Sie in einem Fahrzeug daran vorbeifahren. Ein Bauernhof ohne Namen heißt jetzt *Bauernhof*, sowohl
  beim Gehen als auch bei *Um mich herum* und *Vor mir*.
* **Eine neue Einstellung *Modus für Richtungsangaben***, die den *Modus für relative
  Richtungsangaben* ersetzt. Die Standardeinstellung *Himmelsrichtungen* funktioniert wie bisher:
  *Um mich herum*, *Vor mir* und *Markierungen in der Nähe* nennen Himmelsrichtungen, und die
  automatischen Ansagen verwenden links, rechts und geradeaus. Wenn Sie *Zifferblatt*, *Grad* oder
  *Links/Rechts* wählen, gilt das jetzt auch für *Um mich herum*, *Vor mir* und *Markierungen in der
  Nähe*, nicht nur für die automatischen Ansagen. Die Richtung, in die Sie unterwegs sind, wird
  immer als Himmelsrichtung angegeben.
* **Drei Klänge aus der ursprünglichen Soundscape-App sind zurück**: ein Klang, wenn Soundscape
  startet oder aufwacht, ein Klang, wenn Sie das Beacon stummschalten, und ein Klang, bevor
  Soundscape Ihnen sagt, welche Straße vor Ihnen liegt oder auf welcher Straße Sie unterwegs sind.
* ***Mein Standort* sagt eine Hausnummer oder einen Ort in der Nähe aus dessen Richtung an**, statt
  von Ihrem Standpunkt aus, sodass Sie hören, auf welcher Seite er liegt.
* ***Mein Standort* antwortet schneller**, wenn die Internetverbindung langsam ist und Ihr Telefon
  die Adresse bereits kennt.
* **Korrekturen am Beacon.** Ein verstummtes Beacon ist wieder zu hören, wenn Sie die Stummschaltung
  aufheben, sowie nach einem Telefonat oder einem Wechsel der Kopfhörer. Ein neues Beacon oder eine
  neue Route beginnt immer mit Ton, auch wenn Sie das vorherige Beacon stummgeschaltet hatten.
  Schnelles Drücken von Weiter oder Zurück auf einer Route lässt nicht mehr das falsche Beacon
  spielen, und *Beacon stoppen* über eine Verknüpfung oder einen Sprachassistenten entfernt das
  Beacon jetzt auch vom Startbildschirm.
* **Unter Android werden Hinweise nicht mehr abgeschnitten**, wenn ein ausgelastetes Telefon die
  Sprache nur langsam erzeugt. Dadurch konnte auch der nächste Hinweis ausfallen.
* **Auf Android geht eine Ansage nicht mehr verloren**, wenn das Telefon seine Sprachausgabe gerade
  beendet hat, um Speicher freizugeben, und sie schnell neu starten kann.
* **Auf Android bleiben die Ansagen nicht mehr minutenlang aus**, wenn die Sprachausgabe des
  Telefons nicht zu sprechen beginnt.
* Auf Android wurde ein Absturz behoben, der auftreten konnte, wenn Kopfhörer oder ein anderes
  Audiogerät getrennt wurden.
* Auf dem iPhone stürzt das Öffnen der *Einstellungen* nicht mehr ab, nachdem Sie dort einige
  Schalter geändert haben.
* ***Markierung erstellt* und *Route erstellt* werden wieder gesprochen**, wenn Sie eine Markierung
  oder eine Route speichern.
* **Bei der Suche nach einer Adresse steht der nächstgelegene Treffer an erster Stelle**, wenn es
  dieselbe Adresse in mehreren Orten gibt.
* **Ortsnamen.** Ein Ort wird mit seinem Namen in Ihrer Sprache genannt, danach mit seinem
  englischen Namen, wenn Ihre Sprache in lateinischen Buchstaben geschrieben wird, und sonst mit
  seinem örtlichen Namen. Computergenerierte Schreibweisen in lateinischen Buchstaben werden nicht
  mehr verwendet.
* **Offline-Karten lassen sich an andere weitergeben**, die sie installieren können, ohne etwas
  herunterzuladen. Wann das nützlich ist und wie es geht, steht unter [Offline-Karten
  weitergeben](#sharing-offline-maps).
* **Die Details einer Offline-Karte zeigen, wann sie erstellt wurde**, damit Sie die Karte auf Ihrem
  Telefon mit der neuesten vergleichen können.
* **Offline-Karten geben an, was sie abdecken**: eine Stadt und ihre Umgebung, ein ganzes Bundesland
  oder eine ganze Provinz oder ein ganzes Land. Manche, etwa Quebec und New York, heißen genauso wie
  eine Stadt, die darin liegt.
* **Ansagen und Ortsbezeichnungen sind in den meisten Sprachen verständlicher**, mit vielen
  Korrekturen an Grammatik und Formulierung. Die meisten davon wurden mit KI erstellt und nicht von
  Muttersprachlerinnen oder Muttersprachlern geprüft. Bitte melden Sie uns über *Support
  kontaktieren* alles, was falsch klingt.

### Offline-Karten weitergeben {#sharing-offline-maps}

Mit einer Offline-Karte funktioniert Soundscape ohne Internetverbindung. Bisher musste jeder seine
eigene herunterladen. Jetzt kann eine Person eine Karte herunterladen und weitergeben. Das hilft,
wenn:

* jemand keine Karten herunterladen kann, weil die Verbindung langsam oder unzuverlässig ist oder
  unser Server nicht erreichbar ist
* mobile Daten teuer oder begrenzt sind: Eine Karte lässt sich direkt an ein Telefon in der Nähe
  senden, ohne welche zu verbrauchen
* eine Gruppe an denselben Ort geht und nur eine Person die Karte herunterladen muss.

Um eine heruntergeladene Karte an jemanden weiterzugeben, öffnen Sie *Offline-Karten*, wählen die
Karte aus und wählen dann *Offline-Karte teilen*. Kartendateien sind oft zu groß für E-Mails, lassen
sich aber über viele Messaging-Apps oder direkt an ein Telefon in der Nähe senden. Auf
Android-Telefonen speichert *Kopie speichern* die Datei an einem Ort Ihrer Wahl, zum Beispiel auf
einem USB-Stick.

Um eine Karte an ein Telefon in der Nähe zu senden, verwenden Sie Quick Share unter Android oder
AirDrop auf dem iPhone. Auf dem iPhone können Sie die Karte über die Teilen-Optionen auch in der App
„Dateien“ sichern.

Wenn Sie keine Offline-Karte herunterladen können, kann Ihnen jemand, der es kann, die Kartendatei
schicken, zum Beispiel über eine Messaging-App. Zum Installieren öffnen Sie *Offline-Karten*, wählen
*Offline-Karte aus Datei importieren* und wählen die Datei aus.

Sie können die Datei auch direkt aus der App, in der Sie sie erhalten haben, mit Soundscape öffnen.
Karten lassen sich zwischen Android und iPhone weitergeben, aber beide Personen brauchen diese oder
eine neuere Version von Soundscape.

## Änderungen zwischen 2.0.95 und 2.0.120

Wir haben mehrere Probleme behoben, die seit 2.0.95 gemeldet wurden. Die Ansagen sind zuverlässiger
und die Adressen genauer:

* Ansagen beim Gehen beginnen früher, nachdem Sie aus einem Bus oder Auto ausgestiegen sind, und
  Soundscape bemerkt schneller, dass Ihr Zug aus dem Bahnhof ausgefahren ist.
* Die Ansagen an Kreuzungen sind klarer und genauer, auch wenn Sie auf einem Gehweg gehen, der
  getrennt von der Straße kartiert ist. Zwei Kreuzungen wenige Meter voneinander, die zum selben
  Ziel führen, werden jetzt nur noch einmal angesagt.
* Soundscape sagt Ihnen, wenn ein Weg an einem Tor endet, durch das Sie nicht hindurchkommen.
* Wege rund um Bahnhöfe werden besser beschrieben, zum Beispiel *Pfad nach Bahnsteig*, und
  gemeinsame Geh- und Radwege wie Treidelpfade an Kanälen werden angesagt, wenn Sie auf sie
  gelangen, statt als Gehweg einer Straße behandelt zu werden.
* *Mein Standort* bleibt bei schlechter Netzverbindung nicht mehr stumm.
* Ein Problem beim Herunterladen von Offline-Karten wurde behoben.
* Die Straßen an einer Kreuzung werden immer der Reihe nach von links nach rechts beschrieben.
* Hausnummern werden zuverlässiger gefunden, wenn die Adresse die Straße anders schreibt als die
  Karte, zum Beispiel mit oder ohne Akzente oder abgekürzt.
* Flüsse, die als Wasserfläche kartiert sind, werden mit dem Namen des Flusses genannt.
* Litauisch ist hinzugekommen, und viele Übersetzungen beschreiben eine unbenannte Bahn- oder
  Straßenbahnstrecke jetzt korrekt, statt den Zug oder die Straßenbahn zu nennen.

Manches funktioniert etwas anders. Soundscape kann jetzt den Schrittzähler Ihres Telefons nutzen, um
zu erkennen, wann Sie gehen, und bemerkt dadurch früher, dass Sie aus einem Fahrzeug ausgestiegen
oder stehen geblieben sind; beim ersten Öffnen dieser Version werden Sie um eine neue Berechtigung
gebeten: *Körperliche Aktivität* (auf dem iPhone *Bewegung und Fitness*). Die Stimmen sind jetzt
nach Sprache gruppiert, ein Tippen auf eine Stimme spielt eine Hörprobe ab, und mit *Automatisch*
wird die Standardstimme für Ihre Sprache verwendet. Der Menüpunkt *Reiseaufzeichnung teilen* ist
entfallen: Wenn *Aufzeichnung von Reisen aktivieren* eingeschaltet ist, fragt *Support
kontaktieren*, ob Ihre aufgezeichnete Reise mitgeschickt werden soll. Die Aufzeichnung umfasst jetzt
immer die letzte Stunde. Die Sprache der App lässt sich wieder in den *Einstellungen* wählen. Auf
dem iPhone fragt die Einrichtung jetzt gleich zu Beginn nach dem Standortzugriff und der neuen
Berechtigung und erklärt, wie Sie den Standortzugriff auf *Immer* stellen, den Soundscape braucht,
um in der Tasche weiterzuarbeiten.

## Was ist neu in 2.0

* **Ansagen während der Fahrt mit Auto, Bus oder Bahn.** Soundscape erkennt, wenn Sie sich mit
  höherer Geschwindigkeit fortbewegen, und beschreibt Ihre Reise statt Ihrer unmittelbaren Umgebung.
* **Hinweise beim Überqueren von Gewässern und Bahnstrecken.** Flüsse, Kanäle, Meeresarme und
  Bahnlinien werden angesagt, wenn Sie sie überqueren – zu Fuß ebenso wie unterwegs.
* **Bestimmen, wie viel Soundscape sagt.** Die neue Einstellung *Detailgrad der Hinweise* macht
  Soundscape an belebten Orten leiser, und unter *Anzusagende Orte* wählen Sie, über welche Arten von
  Orten Sie etwas hören. Den Detailgrad können Sie unterwegs mit den Tasten Ihres Kopfhörers ändern.
* **Wissen, wie weit die nächste Kreuzung entfernt ist.** Kreuzungen werden beim Näherkommen in
  gleichbleibendem Abstand angesagt, und der Hinweis nennt jetzt die Entfernung bis zur Bordsteinkante.
* **Nach einer Art von Ort oder nach Koordinaten suchen.** Suchen Sie nach „Apotheke“ oder
  „Bushaltestelle“, um die nächstgelegenen zu finden, egal wie sie heißen, oder fügen Sie
  Koordinaten, einen Kartenlink oder einen Plus Code ein.
* **Getrennte Schaltflächen für Markierungen und Routen.** Der Bildschirm *Markierungen und Routen*
  mit seinen zwei Registerkarten wurde in einen Bildschirm *Markierungen* und einen Bildschirm
  *Routen* aufgeteilt, jeder mit einer eigenen Schaltfläche auf dem Startbildschirm. Der Bildschirm
  Markierungen hat eine Schaltfläche *Neu*, mit der Sie Ihren aktuellen Standort oder einen Ort in
  der Nähe speichern.
* **Einen Ort in einer anderen Karten-App öffnen**, etwa in Google Maps, aus den Standortdetails oder
  aus den Listen.
* **Mehr vom Beacon auf dem Startbildschirm.** Er zeigt jetzt Entfernung und Richtung an und bietet
  Screenreader-Aktionen, um auf den Beacon hinzuweisen, mehr darüber zu hören oder ihn als Markierung
  zu speichern.
* **Bessere Adressen und Ortsnamen.** Orte ohne eigene Adresse erhalten nun die Straße und das
  Gebiet, in dem sie liegen, Hausnummern werden der richtigen Straßenseite zugeordnet, und
  Bushaltestellen in Großbritannien verwenden ihre offiziellen Namen.
* **Einundzwanzig neue Sprachen**, womit es nun insgesamt 47 sind. Auch diese Dokumentationswebsite wurde
  übersetzt.
* **Beim Verlassen aufwecken.** Wenn Sie Soundscape in den Ruhemodus versetzen, schaltet die neue
  Schaltfläche *Beim Verlassen aufwecken* stattdessen in den Standbymodus, und Soundscape wacht von
  selbst auf, sobald Sie den Ort verlassen.
* **Kürzere, natürlichere Entfernungsangaben**, mit größeren Einheiten, wenn Sie schnell unterwegs
  sind.
* **Ein schnellerer Weg hinaus.** *Soundscape beenden* steht jetzt ganz oben im Hauptmenü.
* **Verbesserungen bei Offline-Karten**, darunter das Aktualisieren einer bereits heruntergeladenen
  Karte und eine Karte der verfügbaren Regionen auf dieser Website.
* **Viel Arbeit an der Barrierefreiheit** mit TalkBack, insbesondere rund um die Einführungsbildschirme.
* **Sehr viele Absturz- und Stabilitätskorrekturen.**

Die Sprachsteuerung wurde in 2.0 **entfernt**. Unter [Entfernte
Funktionen](#things-that-have-been-removed) weiter unten steht, was Sie stattdessen tun können.

---

## Ausführlicher

### Unterwegs mit Auto, Bus oder Bahn

Dies ist die größte Neuerung für bestehende Nutzerinnen und Nutzer. Bisher hatte Soundscape in einem
Fahrzeug sehr wenig zu sagen – es beschrieb weiterhin die unmittelbare Umgebung, was bei höherer
Geschwindigkeit einen Strom von Dingen bedeutete, an denen Sie längst vorbeigefahren waren.

Soundscape bemerkt nun, wenn Sie schneller als im Gehtempo unterwegs sind, und ändert entsprechend,
was es Ihnen mitteilt. Es gibt nichts einzuschalten, und sobald Sie langsamer werden oder aussteigen
und gehen, kehrt es von selbst zum normalen Verhalten zurück.

Während der Fahrt hören Sie:

* **Wo Sie sind**, in gewissen Abständen – die Straße, auf der Sie sich befinden, und Ihre
  Fahrtrichtung, zum Beispiel „Fahrt nach Norden auf der M8“. Straßen mit einer Nummer werden mit
  ihrer Nummer angesagt, und Soundscape wiederholt dieselbe Straße nicht jedes Mal, wenn sich deren
  Straßenname ändert. Eine Straße wird erst genannt, wenn Sie ein kurzes Stück darauf gefahren sind, sodass eine Folge von Abbiegungen durch ein Wohngebiet nicht an jeder Ecke einen Hinweis auslöst.
* **Städte und Dörfer**, auf die Sie zufahren, mit Entfernungsangabe, sowie solche, von denen Sie
  sich entfernen oder an denen Sie schlicht vorbeikommen.
* **Autobahnkreuze und -ausfahrten**, sobald Sie sie erreichen. Nur die auf der Fahrbahn, auf der Sie fahren – nicht auf einer Straße in der Nähe oder auf der Gegenfahrbahn der Autobahn.
* **Große Orientierungspunkte**, an denen Sie vorbeikommen, etwa Parks, Krankenhäuser, Stadien und
  Einkaufszentren.
* **Bus-, Straßenbahn- und Bahnhaltestellen**, an denen Sie vorbeikommen. Soundscape nennt nur die
  Haltestellen auf Ihrer Straßenseite, da die auf der Gegenseite der Gegenrichtung dienen.
* **Flüsse, Kanäle und Bahnstrecken, die Sie überqueren.**
* **Tunnel**, was vor allem erklärt, warum Soundscape gleich still wird – darin gibt es kein
  GPS-Signal.

In einem **Zug** erkennt Soundscape, dass Sie sich auf einer Bahnstrecke und nicht auf einer Straße
befinden, und nennt Ihnen die Orte, an denen Sie vorbeikommen, sowie die zurückgelegte Strecke seit
dem letzten Bahnhof. Das ist schwieriger, als es klingt, denn Autobahnen und Bahnstrecken verlaufen
oft kilometerweit nebeneinander. Ein guter Teil der Arbeit in dieser Version floss deshalb darin,
das eine nicht mit dem anderen zu verwechseln.

Die gewöhnlichen Ansagen für Fußgänger – nahe gelegene Geschäfte, Straßenüberquerungen und so weiter
– werden während der Fahrt bewusst zurückgehalten, und die Entfernungen, ab denen etwas angesagt
wird, sind deutlich vergrößert, damit Sie davon erfahren, bevor Sie daran vorbei sind.

### Kreuzungen

Die häufigste Frage zu Kreuzungshinweisen war, wie weit die Kreuzung eigentlich entfernt ist.
Soundscape sagt es Ihnen jetzt: „Kreuzung 30 Meter entfernt“. Gemessen wird bis zur Bordsteinkante
der Straße, die Sie gleich überqueren, und nicht bis zur Mitte der Kreuzung, denn dort bleiben Sie
tatsächlich stehen.

Der Hinweis kommt außerdem an einer gleichmäßigeren Stelle. Bisher konnte er 45 Meter vorher oder
10 Meter vorher kommen, ohne dass man beides unterscheiden konnte. Jetzt wartet er, bis die Kreuzung
etwa 30 Meter entfernt ist, sodass die Entfernung jedes Mal ungefähr dasselbe bedeutet.

### Überqueren von Gewässern und Bahnstrecken

Soundscape sagt Ihnen nun, wenn Sie einen Fluss, einen Kanal, einen Meeresarm, eine Bucht oder eine
Bahnlinie überqueren. Das funktioniert zu Fuß ebenso wie unterwegs und umfasst sowohl das
Darunterhindurch- als auch das Darüberhinweggehen, sodass eine Fußgängerbrücke und eine
Unterführung beide beschrieben werden.

### Bestimmen, wie viel Soundscape sagt

Das, was wir über Soundscape am häufigsten hören, ist, dass es an belebten Orten wie einer
Innenstadt zu viel sagt. Der Abschnitt *Hinweise verwalten* in den *Einstellungen* hat anstelle der
alten Liste von Schaltern jetzt drei Einstellungen:

* **Detailgrad der Hinweise** ist Stumm, Wesentlich, Vereinfacht oder Ausführlich. *Ausführlich* ist das,
  was Soundscape schon immer gemacht hat, und die Voreinstellung. *Vereinfacht* lässt kleinere Wege
  und Zufahrtsstraßen weg und wiederholt sich seltener. *Wesentlich* sagt nur Straßen, Kreuzungen und
  Orientierungspunkte an. *Stumm* macht überhaupt keine automatischen Hinweise mehr, während Beacons,
  Routen und die Tasten auf dem Startbildschirm weiter funktionieren. Die Einstellung ersetzt den alten
  Schalter *Hinweise zulassen*; wenn Sie diesen ausgeschaltet hatten, steht der Detailgrad auf Stumm. Die Stufen gelten auch während der Fahrt: *Vereinfacht* nennt die Straße, auf der Sie fahren, seltener, und *Wesentlich* nennt nur Hauptstraßen und nummerierte Straßen und lässt Bushaltestellen weg.
* **Straßen und Kreuzungen** schaltet die Hinweise zu Kreuzungen und zur Straße, auf der Sie sich
  befinden, ein oder aus.
* **Anzusagende Orte** ist eine Liste zum Ankreuzen: Alles, Orientierungspunkte, Öffentliche
  Verkehrsmittel, Essen und Trinken, Lebensmittelgeschäfte und Supermärkte, Banken und Geldautomaten
  oder Keine Orte. Kreuzen Sie so viele an, wie Sie möchten – zum Beispiel Orientierungspunkte und
  Bushaltestellen. Ihre Markierungen werden immer angesagt.

Wie viel Detail passt, ändert sich unterwegs, deshalb müssen Sie dafür nicht in die Einstellungen.
Mit der Taste *Zurück* an Ihrem Kopfhörer senken Sie den Detailgrad jeweils um eine Stufe, von
Ausführlich über Vereinfacht und Wesentlich bis Stumm und dann wieder zu Ausführlich. Die neue Stufe wird
jedes Mal angesagt. Das funktioniert in beiden Modi der Medientasten, und deshalb haben sich die
Kopfhörertasten etwas geändert:

* Im *Originalmodus* sagt *Weiter* jetzt *Um mich herum* an, wenn keine Route läuft, und *Mein
  Standort* liegt nicht mehr auf den Tasten. Während eine Route läuft, wechseln *Weiter* und
  *Zurück* weiterhin zwischen den Wegpunkten.
* Im *Audio‑Menü* geht *Zurück* nicht mehr rückwärts durch das Menü. *Weiter* bewegt sich weiterhin
  hindurch und *Wiedergabe/Pause* wählt weiterhin aus. Markierungen und Routen stehen im Menü jetzt
  nach Namen sortiert, und nachdem Sie eine gestartet haben, springt das Menü wieder an den Anfang,
  statt Sie tief in der Liste zu lassen.

### Suchen

Die Suchleiste versteht jetzt mehr als Ortsnamen:

* **Arten von Orten.** Suchen Sie in Ihrer eigenen Sprache nach „Apotheke“, „Toilette“,
  „Geldautomat“ und so weiter, und Soundscape listet die nächstgelegenen Orte dieser Art auf, egal
  wie sie heißen. Orte ohne Namen, wie die meisten Toiletten und Bänke, werden nach ihrer Art
  aufgeführt, mit ihrer Adresse.
* **Koordinaten, Kartenlinks und Plus Codes.** Fügen Sie ein Zahlenpaar, Grad und Minuten, einen Link
  aus Google Maps, Apple Karten oder OpenStreetMap oder einen Plus Code ein, und Soundscape zeigt
  Ihnen genau diese Stelle. Ein einfaches Zahlenpaar lässt sich in beide Richtungen lesen; wo beides
  sinnvoll ist, bekommen Sie beides angeboten, das Nähere zuerst.
* **Offline suchen.** Die Suche schaut jetzt immer auch in Ihren heruntergeladenen Karten nach, nicht
  nur online, und findet so viel mehr Orte ohne Namen. Wenn Sie ohne Internetverbindung suchen und
  keine Offline-Karte von Ihrem Standort haben, sagt Soundscape das, statt einfach nichts zu finden.

### Einen Ort in einer anderen App öffnen

In den Standortdetails gibt es eine neue Taste **In Karten-App öffnen**, die die Karten- und
Navigations-Apps auf Ihrem Telefon auflistet. Kreuzen Sie *Immer diese App verwenden* an, dann heißt
die Taste zum Beispiel *In Google Maps öffnen* und öffnet die App sofort; langes Drücken bringt die
Liste zurück. Die Listen *Orte in der Nähe* und *Markierungen* haben außerdem die Screenreader-Aktionen
*In … öffnen* und *Teilen*.

### Markierungen und Routen

Markierungen und Routen teilten sich bisher einen Bildschirm, *Markierungen und Routen*, mit je
einer Registerkarte, und man verlor leicht den Überblick, auf welcher Registerkarte man gerade war.
Jetzt sind es zwei getrennte Bildschirme, jeder mit einer eigenen Schaltfläche auf dem
Startbildschirm: *Markierungen* und *Routen*, direkt unter *Orte in der Nähe*.

Jeder Bildschirm hat oben rechts eine Schaltfläche *Neu*. Auf dem Bildschirm Routen erstellt sie wie
bisher eine Route. Auf dem Bildschirm Markierungen ist sie neu: Sie zeigt *Aktueller Standort* und
die Kategorien von *Orte in der Nähe*, sodass Sie eine Markierung speichern können, ohne zuerst zum
Startbildschirm zurückzukehren, um den Ort zu suchen. Screenreader kündigen die Schaltflächen als
*Neue Markierung* und *Neue Route* an.

### Beacon und Markierungen

* Der Beacon auf dem Startbildschirm zeigt jetzt seine **Entfernung und Richtung** an, und ein
  Screenreader liest ihn zum Beispiel als „Beacon auf Milngavie Library, 390 Meter, Südost“. Routen
  zeigen auf dieselbe Weise die Entfernung zum aktuellen Wegpunkt.
* Der Beacon hat drei **Screenreader-Aktionen**: *Auf Beacon hinweisen* sagt, wo er ist, *Weitere
  Informationen* fügt die Straßenadresse hinzu, und *Zu Markierungen hinzufügen* speichert ihn.
* Sie können eine **Markierung wieder verschieben**, indem Sie in *Markierung bearbeiten* die Karte
  ziehen.

### Bessere Adressen und Ortsnamen

Es wurde viel daran gearbeitet, dass Soundscape Orte so beschreibt, wie ein Mensch es täte:

* Orte ohne eigene Adresse werden nun über die Straße und das Gebiet beschrieben, in dem sie liegen,
  statt vage zu bleiben.
* Hausnummern werden der richtigen Straßenseite zugeordnet. Zuvor konnte eine Adresse vom
  gegenüberliegenden Gehweg gemeldet werden.
* Die Adresse eines Ortes wiederholt nicht mehr den Namen des Ortes selbst.
* Bushaltestellen in Großbritannien verwenden ihre offiziellen Namen aus dem öffentlichen Nahverkehr,
  also in der Regel jene, die im Fahrplan und auf dem Schild an der Haltestelle stehen.
* Unbenannte Fußwege entlang eines Flusses oder Kanals werden nun nach dem Gewässer benannt, dem sie
  folgen.
* Wege und Straßen ohne Namen werden sinnvoller beschrieben, und die dafür verwendeten Wörter sind
  ordentlich übersetzt, statt auf Englisch zu erscheinen.

### Sprachen

In 2.0 sind einundzwanzig neue Sprachen hinzugekommen: Arabisch, Bengalisch, Bulgarisch, Katalanisch,
Kroatisch, Tschechisch, Hausa, Ungarisch, Indonesisch, Koreanisch, Litauisch, Marathi, Serbisch, Slowakisch,
Slowenisch, Suaheli, Tamil, Telugu, Thailändisch, Urdu und Vietnamesisch. Diese Sprachen befinden
sich alle im Alpha-Stadium, und wir freuen uns über Rückmeldungen zu ihrer Genauigkeit. Insgesamt
ist Soundscape nun in 47 Sprachen verfügbar, und auch diese Dokumentationswebsite wurde übersetzt.

Ägyptisches Arabisch wurde in Arabisch überführt und Luganda zurückgezogen, da beide nicht genug
übersetzten Text hatten, um nützlich zu sein.

Übersetzungen sind Gemeinschaftsarbeit, und wir freuen uns über Ihre Hilfe dabei oder über
Korrekturen, wenn sich etwas schlecht liest. Jede Zeichenkette kann unter
<https://hosted.weblate.org/projects/soundscape-android/androidkmp/> verbessert werden.

### Ruhemodus

Der Ruhemodus hat eine neue Schaltfläche: ***Beim Verlassen aufwecken***. Wenn Sie sie wählen,
wechselt Soundscape in den Standbymodus: Es bleibt still, bis Sie das Gebiet verlassen, und wacht
dann von selbst auf. Das ist nützlich, wenn Sie irgendwo ankommen und Ruhe haben möchten, bis Sie
wieder aufbrechen.

### Entfernungen und Sprachausgabe

Gesprochene Entfernungen wurden gekürzt und natürlicher gestaltet, und Soundscape wechselt nun zu
größeren Einheiten, wenn Sie schnell unterwegs sind – Meilen oder Kilometer statt einer langen Zahl
in Fuß oder Metern. Jede Sprache entscheidet selbst, wie eine Bruchteilsentfernung gesagt wird; zuvor
war dies in ein englisch geprägtes Muster gezwängt.

### Offline-Karten

Offline-Karten kamen mit 1.0 und wurden seither stetig verbessert:

* Eine heruntergeladene Karte kann nun direkt aktualisiert werden, wenn eine neuere Fassung
  verfügbar ist – über den Detailbildschirm des Kartenausschnitts.
* Karten, die nicht verwendet werden können – etwa ein beschädigter Download –, werden nun deutlich
  gekennzeichnet, statt stillschweigend zu versagen.
* Downloads sind zuverlässiger, und der Bildschirm zeigt an, was gerade geschieht, während die Liste
  der verfügbaren Karten abgerufen wird, statt eines bildschirmfüllenden Ladekreises.
* Ein abgeschlossener Download wird erst dann als abgeschlossen angezeigt, wenn er wirklich
  einsatzbereit ist.
* Es gibt eine [Karte der verfügbaren Regionen]({{ "/users/help-offline-map-extracts.html" | relative_url }})
  auf dieser Website.

### Barrierefreiheit

Es wurde sehr viel am Verhalten der Bildschirmleseprogramme gearbeitet, insbesondere bei den
Einführungsbildschirmen, bei denen der Fokus zuvor an die falsche Stelle sprang. Weitere
Verbesserungen betreffen das bessere Vorlesen von Dateigrößen und Dezimalzahlen, korrekte Hinweise
der Art „Zum Aktivieren doppeltippen“ in Sprachen mit nachgestelltem Verb sowie sinnvolle Hinweise
dort, wo bislang gar keine hinterlegt waren.

### Menüs und Navigation

* **Soundscape beenden** ist nun der erste Eintrag im Hauptmenü statt weiter unten zu stehen.
* Das Hauptmenü zeigt an einer Seite keinen Streifen des Bildschirms mehr, der Nutzenden von
  Bildschirmleseprogrammen einen verwirrenden zusätzlichen Bereich zum Antippen bot.
* Die Zurück-Geste des Systems überspringt keine Ebene mehr, wenn Sie unter „Orte in der Nähe“ durch
  Kategorien blättern.
* Das *Audio-Tutorial* heißt jetzt **Geführtes Tutorial**.
* Die Einstellungen wurden aufgeräumt, und *Einstellungen auf Standardwerte zurücksetzen* setzt nun wirklich alles
  zurück.

### Stabilität

2.0 enthält eine lange Liste behobener Abstürze und Einfrierungen, darunter das Einfrieren der App
im Startbildschirm, Einfrieren beim Zurücksetzen der Einstellungen, Abstürze bei beschädigten
heruntergeladenen Karten, Abstürze beim Öffnen der Routendetails vom Startbildschirm, Abstürze beim
Wechsel der Sprache sowie mehrere automatisch über den Play Store gemeldete Probleme. Auch das
Verhalten bei Akkuverwaltung und Start wurde auf Telefonen robuster gemacht, die
Hintergrund-Apps aggressiv beenden.

### Entfernte Funktionen
{: #things-that-have-been-removed }

* **Die Sprachsteuerung** wurde entfernt. Sie funktionierte nie zuverlässig genug, um sie
  beizubehalten, und die Medientasten an Kopfhörern decken weitgehend dasselbe ab – siehe
  [Hilfe zur Verwendung der Medientasten]({{ "/users/help-using-media-controls.html" | relative_url }}).
  Soundscape ist außerdem für Sprachbefehle über Gemini auf Android 16 und neuer vorbereitet, doch
  diese funktionieren erst, wenn Google die Unterstützung dafür in Gemini freigibt.

## Probleme melden

Wenn etwas nicht stimmt, würden wir gern davon erfahren. Schreiben Sie an den Help Desk unter
<{{ site.support_email }}> oder fragen Sie auf Slack, wenn Sie STA-Mitglied sind.

Wenn eine Ansage falsch war oder ausblieb, hilft uns eine Aufzeichnung Ihrer Fahrt außerordentlich –
wir können sie erneut abspielen und genau sehen, womit Soundscape gearbeitet hat. Eine Anleitung
dazu finden Sie unter
[Bereitstellen einer Standortaufzeichnung zur Fehlersuche]({{ "/testing/test-instructions.html" | relative_url }}#providing-a-debug-location-trace).

## Ein Hinweis zum iPhone

Alles oben Genannte betrifft die Android-App, aber es lohnt sich zu wissen, wohin die übrige Arbeit
dieser Version geflossen ist. Soundscape läuft nun auch auf dem iPhone, und beide Apps werden aus
demselben gemeinsamen Code erstellt – dieselben Bildschirme, dieselben Formulierungen und dieselben
Ansagen. Eine neue Funktion wie die oben beschriebenen Fahrtansagen erscheint dadurch auf beiden
zugleich, statt zweimal geschrieben zu werden. Diese gemeinsame Grundlage ist der Grund, warum 2.0
so lange gedauert hat, und sie sollte künftige Versionen auf beiden Plattformen schneller verfügbar
machen. Die iPhone-App ist jetzt als öffentliche Beta über Apples TestFlight-App erhältlich, und
jeder kann teilnehmen: Installieren Sie TestFlight aus dem App Store und öffnen Sie auf Ihrem iPhone
<https://testflight.apple.com/join/XFb7C5JN>.
