---
title: Notes de version
layout: page
nav_order: 5
has_toc: false
lang: fr-CA
permalink: /release-notes.html
machine-translated: true
---

# Notes de version

Soundscape 2.0 est une version importante, désormais offerte en version de production sur Android.
Le changement principal est
que Soundscape a désormais quelque chose d'utile à dire lorsque vous voyagez en voiture, en bus ou
en train, et plus seulement lorsque vous marchez. S'y ajoutent de nombreux travaux plus modestes sur
la description des lieux, vingt et une nouvelles langues et une longue liste de corrections.

Les notes des versions précédentes se trouvent sur la page
[Notes de version pour la 1.x]({{ "/v1.0-release-notes.html" | relative_url }}).

## Changements dans la 2.0.136

Voici les changements depuis la version de production précédente, la 2.0.120.

* **Soundscape vous avertit à l’ouverture si la localisation ne fonctionne pas**, et explique
  pourquoi il ne peut pas vous dire ce qui vous entoure : par exemple, parce qu’il n’est pas
  autorisé à utiliser votre position, ou parce que la localisation est désactivée sur votre
  téléphone. L’avertissement est lu par votre lecteur d’écran, ou prononcé par Soundscape si vous
  n’en utilisez pas. Sur iPhone, il vous avertit aussi si les annonces vont s’arrêter quand vous
  verrouillez votre téléphone.
* **Un nouvel écran *Résolution des problèmes* dans le menu principal** indique si Soundscape
  dispose des autorisations et des réglages du téléphone dont il a besoin; touchez un élément qui
  pose problème pour le corriger. L’écran indique aussi la précision de votre position, lit un
  message d’essai pour vérifier le son, et contient *Contacter le support*. *Réinitialiser les
  réglages par défaut* se trouve désormais ici, et non plus dans les *Réglages*.
* **Quand vous marchez, Soundscape indique dans quelle direction vous suivez la route devant vous**,
  par exemple *Face à vous Moor Road, en direction du nord*.
* **Les lieux sont décrits plus précisément.** Un pub n’est plus décrit comme *Magasin d'alcool*, ni
  une station de recharge comme *Station-service*. Beaucoup d’autres types de lieux sont décrits,
  comme les jeux d’évasion et les casiers à colis, et les portails, échaliers et barrières ont des
  noms plus clairs.
* **Les fermes sont annoncées.** Sur les petites routes, Soundscape vous signale les fermes qui ont
  un nom quand vous passez devant en véhicule. Une ferme sans nom est maintenant appelée *Ferme*,
  aussi bien quand vous marchez que dans *Autour de moi* et *Devant moi*.
* **Un nouveau réglage *Mode des directions***, qui remplace le *Mode des directions relatives*. Le
  réglage par défaut, *Points cardinaux*, fonctionne comme avant : *Autour de moi*, *Devant moi* et
  *Marqueurs à proximité* donnent des points cardinaux, et les annonces automatiques utilisent
  gauche, droite et tout droit. Choisir *Cadran (heures)*, *Degrés* ou *Gauche/Droite* l’applique
  désormais à *Autour de moi*, *Devant moi* et *Marqueurs à proximité* ainsi qu’aux annonces
  automatiques. La direction dans laquelle vous vous déplacez est toujours donnée en point cardinal.
* **Trois sons de l’application Soundscape d’origine sont de retour** : un son quand Soundscape
  démarre ou se réveille, un son quand vous coupez le son de la balise, et un son avant que
  Soundscape vous dise quelle route se trouve devant vous ou le long de quelle route vous vous
  déplacez.
* ***Mon emplacement* annonce un numéro de maison ou un lieu proche depuis sa direction**, plutôt
  que depuis l’endroit où vous êtes, pour que vous entendiez de quel côté il se trouve.
* ***Mon emplacement* répond plus vite** quand la connexion Internet est lente et que votre
  téléphone connaît déjà l’adresse.
* **Corrections de la balise.** Une balise devenue silencieuse revient quand vous réactivez le son,
  ou après un appel téléphonique ou un changement d’écouteurs. Une nouvelle balise ou un nouvel
  itinéraire démarre toujours avec le son, même si vous aviez coupé le son de la précédente. Appuyer
  rapidement sur suivant ou précédent pendant un itinéraire ne laisse plus jouer la mauvaise balise,
  et *Arrêter la balise* depuis un raccourci ou un assistant vocal retire désormais aussi la balise
  de l’écran d’accueil.
* **Sur Android, les annonces ne sont plus coupées avant la fin** lorsqu’un téléphone très sollicité
  tarde à produire la voix. Cela pouvait aussi empêcher l’annonce suivante d’être prononcée.
* **Sur Android, une annonce n’est plus perdue** quand le téléphone vient de fermer son moteur de
  synthèse vocale pour libérer de la mémoire et peut le relancer rapidement.
* **Sur Android, les annonces ne s’arrêtent plus pendant plusieurs minutes** quand le moteur de
  synthèse vocale du téléphone ne se met pas à parler.
* Sur Android, un plantage qui pouvait se produire à la déconnexion d’un casque d’écoute ou d’un
  autre appareil audio a été corrigé.
* Sur iPhone, l’ouverture des *Réglages* ne plante plus après que vous y avez modifié certains
  interrupteurs.
* ***Marqueur créé* et *Itinéraire créé* sont de nouveau prononcés** quand vous enregistrez un
  marqueur ou un itinéraire.
* **La recherche d’une adresse affiche en premier le résultat le plus proche**, quand la même
  adresse existe dans plusieurs villes.
* **Noms de lieux.** Un lieu est désigné par son nom dans votre langue, puis par son nom anglais si
  votre langue s'écrit en lettres latines, et sinon par son nom local. Les graphies en lettres
  latines générées automatiquement ne sont plus utilisées.
* **Les cartes hors ligne peuvent être partagées avec d’autres personnes**, qui peuvent les
  installer sans rien télécharger. Consultez [Partager des cartes hors ligne](#sharing-offline-maps)
  pour savoir quand c’est utile et comment faire.
* **Les détails d’une carte hors ligne indiquent sa date de création**, pour que vous puissiez
  comparer la carte de votre téléphone avec la plus récente.
* **Les cartes hors ligne indiquent ce qu’elles couvrent** : une ville et ses environs, un État ou
  une province entière, ou un pays entier. Certaines, comme Québec et New York, portent le même nom
  qu’une ville qui s’y trouve.
* **Les annonces et les noms de lieux sont plus clairs dans la plupart des langues**, avec de
  nombreuses corrections de grammaire et de formulation. La plupart ont été faites avec une IA et
  n’ont pas été vérifiées par un locuteur natif : signalez-nous tout ce qui sonne faux avec
  *Contacter le support*.

### Partager des cartes hors ligne {#sharing-offline-maps}

Avec une carte hors ligne, Soundscape fonctionne sans connexion Internet. Jusqu’ici, chacun devait
télécharger la sienne. Désormais, une seule personne peut télécharger une carte et la transmettre,
ce qui est utile quand :

* quelqu’un ne peut pas télécharger de cartes, parce que sa connexion est lente ou peu fiable, ou
  qu’il n’a pas accès à notre serveur
* les données mobiles sont chères ou limitées : une carte peut être envoyée directement à un
  téléphone à proximité, sans en consommer
* un groupe se rend au même endroit et une seule personne a besoin de télécharger la carte.

Pour transmettre une carte téléchargée à une autre personne, ouvrez *Cartes hors ligne*,
sélectionnez la carte, puis *Partager la carte hors ligne*. Les fichiers de cartes sont souvent trop
volumineux pour un e-mail, mais peuvent être envoyés dans de nombreuses applications de messagerie
ou directement à un téléphone à proximité. Sur les téléphones Android, *Enregistrer une copie*
enregistre le fichier à l'endroit de votre choix, par exemple sur une clé USB.

Pour envoyer une carte à un téléphone à proximité, utilisez Quick Share sur Android ou AirDrop sur
iPhone. Sur iPhone, vous pouvez aussi enregistrer la carte dans l’app Fichiers depuis les options de
partage.

Si vous ne pouvez pas télécharger une carte hors ligne, une personne qui le peut peut vous envoyer
le fichier de la carte, par exemple dans une application de messagerie. Pour l'installer, ouvrez
*Cartes hors ligne*, sélectionnez *Importer une carte hors ligne depuis un fichier* et choisissez le
fichier.

Vous pouvez aussi ouvrir le fichier avec Soundscape directement depuis l’application dans laquelle
vous l’avez reçu. Les cartes peuvent être partagées entre Android et iPhone, mais les deux personnes
ont besoin de cette version de Soundscape ou d’une version ultérieure.

## Changements entre la 2.0.95 et la 2.0.120

Nous avons corrigé plusieurs problèmes signalés depuis la 2.0.95 : les annonces sont plus fiables et
les adresses plus précises.

* Les annonces à pied commencent plus tôt après votre descente de l’autobus ou de la voiture, et
  Soundscape remarque plus vite que votre train a quitté la gare.
* Les annonces d’intersections sont plus claires et plus précises, y compris lorsque vous marchez
  sur un trottoir cartographié séparément de la rue. Deux intersections distantes de quelques mètres
  qui mènent au même endroit ne sont plus annoncées qu’une seule fois.
* Soundscape vous signale quand une voie se termine à une barrière que vous ne pouvez pas franchir.
* Les sentiers autour des gares sont mieux décrits, par exemple *Sentier vers le quai*, et les voies
  partagées, comme les chemins de halage le long des canaux, sont annoncées quand vous les rejoignez
  au lieu d’être traitées comme le trottoir d’une rue.
* *Mon emplacement* ne reste plus silencieux en cas de mauvaise connexion réseau.
* Un problème de téléchargement des cartes hors ligne a été corrigé.
* Les rues d’une intersection sont toujours décrites dans l’ordre, de gauche à droite.
* Les numéros de maison sont trouvés plus sûrement quand l’adresse écrit la rue autrement que la
  carte, par exemple avec ou sans accents ou sous une forme abrégée.
* Les rivières cartographiées comme une étendue d’eau sont désignées par le nom de la rivière.
* Le lituanien a été ajouté, et de nombreuses traductions décrivent désormais correctement une ligne
  de chemin de fer ou de tramway sans nom, au lieu de nommer le train ou le tramway.

Certaines choses fonctionnent un peu différemment. Soundscape peut désormais utiliser le podomètre
de votre téléphone pour savoir quand vous marchez : il remarque ainsi plus tôt que vous êtes
descendu d’un véhicule ou que vous vous êtes arrêté, et une nouvelle autorisation, *Activité
physique* (*Mouvement et forme physique* sur iPhone), vous sera demandée à la première ouverture de
cette version. Les voix sont maintenant regroupées par langue, toucher une voix en fait entendre un
extrait, et choisir *Automatique* utilise la voix par défaut de votre langue. L’élément de menu
*Partager l'enregistrement du voyage* a disparu : lorsque *Activer l’enregistrement des voyages* est
activé, *Contacter le support* vous demande s’il faut joindre votre trajet enregistré, qui couvre
maintenant toujours la dernière heure. Vous pouvez de nouveau choisir la langue de l’application
dans les *Réglages*. Sur iPhone, la configuration demande désormais dès le début l’accès à la
position et la nouvelle autorisation, et explique comment autoriser l’accès à la position
*Toujours*, dont Soundscape a besoin pour continuer à fonctionner dans votre poche.

## Nouveautés de la version 2.0

* **Annonces pendant les trajets en voiture, en autobus ou en train.** Soundscape détecte que vous vous
  déplacez à vitesse élevée et décrit votre trajet plutôt que votre environnement immédiat.
* **Annonce des cours d'eau et des voies ferrées franchis.** Rivières, canaux, estuaires et lignes
  de chemin de fer sont annoncés lorsque vous les traversez, à pied comme en déplacement.
* **Choisir ce que Soundscape vous dit.** Le nouveau réglage *Détail des annonces* rend
  Soundscape plus discret dans les endroits animés, et *Lieux à annoncer* vous permet de choisir les
  types de lieux dont vous entendez parler. Vous pouvez changer le niveau de détail avec les boutons
  de vos écouteurs en marchant.
* **Savoir à quelle distance se trouve la prochaine intersection.** Les intersections sont annoncées
  à une distance régulière quand vous approchez, et l’annonce indique maintenant la distance
  jusqu’au bord du trottoir.
* **Rechercher un type de lieu, ou des coordonnées.** Cherchez « pharmacie » ou « arrêt de bus » pour
  trouver les plus proches, quel que soit leur nom, ou collez des coordonnées, un lien de carte ou un
  Plus Code.
* **Des boutons distincts pour les Marqueurs et les Itinéraires.** L’écran *Marqueurs et
  Itinéraires* et ses deux onglets ont été séparés en un écran *Marqueurs* et un écran
  *Itinéraires*, chacun avec son propre bouton sur l’écran d’accueil. L’écran Marqueurs dispose d’un
  bouton *Nouveau* pour enregistrer votre emplacement actuel ou un lieu à proximité.
* **Ouvrir un lieu dans une autre appli de cartes**, comme Google Maps, depuis les détails de
  l’emplacement ou depuis les listes.
* **Plus d’informations sur la balise sonore à l’écran d’accueil.** Elle affiche maintenant la distance et
  la direction, et propose des actions de lecteur d’écran pour annoncer la balise, en savoir plus ou
  l’enregistrer comme marqueur.
* **De meilleures adresses et de meilleurs noms de lieux.** Les lieux sans adresse propre reçoivent
  désormais la rue et le quartier où ils se trouvent, les numéros de rue sont rattachés au bon côté
  de la chaussée, et les arrêts d’autobus en Grande-Bretagne utilisent leur nom officiel.
* **Vingt et une nouvelles langues**, portant le total à 47. Ce site de documentation est également
  traduit.
* **Sortir de veille quand je m’éloigne.** Lorsque vous mettez Soundscape en veille, le nouveau
  bouton *Sortir de veille quand je m’éloigne* le désactive temporairement, et il sort de veille de
  lui-même dès que vous quittez les lieux.
* **Des distances plus courtes et plus naturelles**, avec des unités plus grandes lorsque vous vous
  déplacez rapidement.
* **Une sortie plus rapide.** *Quitter Soundscape* figure désormais en haut du menu principal.
* **Améliorations des cartes hors ligne**, notamment la mise à jour d'une carte déjà téléchargée et
  une carte des régions disponibles sur ce site.
* **De nombreux travaux d'accessibilité** sur TalkBack, en particulier autour des écrans de
  démarrage.
* **Un très grand nombre de corrections de plantages et de stabilité.**

La commande vocale a été **supprimée** dans la version 2.0. Voyez [Éléments
supprimés](#things-that-have-been-removed) ci-dessous pour savoir quoi faire à la place.

---

## Plus en détail

### Voyager en voiture, en autobus ou en train

Il s'agit de la principale nouveauté pour les personnes qui utilisent déjà l'appli. Auparavant,
Soundscape n'avait presque rien à dire une fois que vous montiez dans un véhicule : il continuait à
décrire votre environnement immédiat, ce qui, à vitesse élevée, se traduisait par un flot de choses
déjà dépassées.

Soundscape remarque désormais que vous vous déplacez plus vite qu'au pas et modifie ce qu'il vous
annonce. Il n'y a rien à activer, et tout revient à la normale de lui-même dès que vous ralentissez
ou que vous descendez pour marcher.

Pendant le trajet, vous entendrez :

* **Où vous êtes**, de temps à autre : la route sur laquelle vous circulez et votre direction, par
  exemple « En direction du nord sur la M8 ». Les routes numérotées sont annoncées par leur numéro,
  et Soundscape ne réannonce pas la même route à chaque changement de nom de rue. Une route n'est annoncée qu'après que vous l'avez suivie sur une courte distance, si bien qu'une série de virages dans un quartier résidentiel ne déclenche pas une annonce à chaque coin de rue.
* **Les villes et les villages** vers lesquels vous vous dirigez, avec la distance, ainsi que ceux
  dont vous vous éloignez ou devant lesquels vous passez simplement.
* **Les échangeurs et les sorties d'autoroute** au moment où vous les atteignez. Seulement ceux de la chaussée sur laquelle vous roulez, et non ceux d'une route voisine ou de l'autre sens de l'autoroute.
* **Les grands points de repère** devant lesquels vous passez : parcs, hôpitaux, stades et centres
  commerciaux.
* **Les arrêts d’autobus, de tramway et les gares** devant lesquels vous passez. Soundscape ne mentionne
  que les arrêts situés de votre côté de la route, ceux d'en face desservant le sens inverse.
* **Les rivières, canaux et voies ferrées que vous franchissez.**
* **Les tunnels**, ce qui explique surtout pourquoi Soundscape va se taire : il n'y a pas de signal
  GPS à l'intérieur.

Dans un **train**, Soundscape comprend que vous êtes sur une voie ferrée et non sur une route, et
vous indique les localités devant lesquelles vous passez ainsi que la distance parcourue depuis la
dernière gare. C'est plus difficile qu'il n'y paraît, car autoroutes et voies ferrées sont souvent
construites côte à côte sur des kilomètres; une bonne part du travail de cette version a donc
consisté à ne pas confondre l'une avec l'autre.

Les annonces habituelles pour la marche – commerces à proximité, traversées de rues, etc. – sont
volontairement mises en retrait pendant le trajet, et les distances auxquelles les éléments sont
annoncés sont nettement allongées afin que vous en soyez informé avant de les avoir dépassés.

### Intersections

La question la plus fréquente sur les annonces d’intersection était de savoir à quelle distance
se trouve vraiment l’intersection. Soundscape vous le dit maintenant : « Intersection à 30 mètres ».
La distance est mesurée jusqu’au bord du trottoir de la rue que vous allez traverser, et non
jusqu’au milieu de l’intersection, car c’est là que vous vous arrêtez réellement.

L’annonce arrive aussi à un moment plus régulier. Auparavant, elle pouvait venir à 45 mètres
ou à 10 mètres, sans rien pour les distinguer. Elle attend maintenant que l’intersection soit à
environ 30 mètres, pour que la distance veuille dire à peu près la même chose à chaque fois.

### Franchissement des cours d'eau et des voies ferrées

Soundscape vous indique désormais lorsque vous franchissez une rivière, un canal, un estuaire, une
baie ou une ligne de chemin de fer. Cela fonctionne à pied comme en déplacement, et couvre aussi
bien le passage en dessous qu'au-dessus : une passerelle et un passage souterrain sont donc tous
deux décrits.

### Choisir ce que Soundscape vous dit

Ce que l’on nous dit le plus souvent au sujet de Soundscape, c’est qu’il parle trop dans les endroits
animés comme un centre-ville. La section *Gérer les annonces* des *Réglages* propose maintenant
trois réglages à la place de l’ancienne liste d’interrupteurs :

* **Détail des annonces** vaut Silencieux, Essentiel, Simplifié ou Détaillé. *Détaillé* est ce que
  Soundscape a toujours fait, et c’est la valeur de départ. *Simplifié* laisse de côté les petits
  chemins et les voies de service et se répète moins souvent. *Essentiel* n’annonce que les rues, les
  intersections et les repères. *Silencieux* ne fait plus aucune annonce automatique, tandis que
  les balises sonores, les itinéraires et les boutons de l’écran d’accueil continuent de fonctionner. Il
  remplace l’ancien interrupteur *Autoriser les annonces* : si vous l’aviez désactivé, vous
  trouverez le Détail des annonces réglé sur Silencieux. Les niveaux s'appliquent aussi pendant vos déplacements : *Simplifié* annonce moins souvent la route sur laquelle vous êtes, et *Essentiel* ne nomme que les routes principales et numérotées, sans les arrêts de bus.
* **Rues et intersections** active ou désactive les annonces sur les intersections et sur la
  rue où vous êtes.
* **Lieux à annoncer** est une liste à cocher : Tout, Repères, Transport public, Alimentation et
  boissons, Épiceries et dépanneurs, Banques et guichets automatiques bancaires, ou Aucun lieu. Cochez-en
  autant que vous voulez, par exemple les repères et les arrêts de bus. Vos marqueurs sont toujours
  annoncés.

Le bon niveau de détail change au fil de la marche, et vous n’avez donc pas à passer par les
Réglages pour le modifier. Appuyer sur *précédent* sur vos écouteurs baisse le Détail des
annonces d’un niveau à la fois, de Détaillé à Simplifié, Essentiel puis Silencieux, avant de
revenir à Détaillé. Le nouveau niveau est annoncé à chaque fois. Cela fonctionne dans les deux modes
des contrôles multimédias, ce qui change un peu les boutons des écouteurs :

* En *Mode original*, *suivant* annonce maintenant *Autour de moi* quand aucun itinéraire n’est en
  cours, et *Mon emplacement* n’est plus sur les boutons. Pendant un itinéraire, *suivant* et
  *précédent* passent toujours d’une étape à l’autre.
* En mode *Menu audio*, *précédent* ne recule plus dans le menu. *Suivant* le parcourt toujours et
  *lecture/pause* sélectionne toujours. Les marqueurs et les itinéraires du menu sont maintenant
  classés par nom, et après en avoir lancé un, le menu revient au début au lieu de vous laisser au
  fond de la liste.

### Recherche

La barre de recherche comprend maintenant plus que des noms de lieux :

* **Types de lieux.** Cherchez « pharmacie », « toilettes », « guichet automatique bancaire » et ainsi de
  suite, dans votre langue, et Soundscape affiche les lieux de ce type les plus proches, quel que soit
  leur nom. Les lieux sans nom, comme la plupart des toilettes et des bancs, sont présentés selon ce
  qu’ils sont, avec leur adresse.
* **Coordonnées, liens de carte et Plus Codes.** Collez une paire de nombres, des degrés et minutes,
  un lien Google Maps, Apple Plans ou OpenStreetMap, ou un Plus Code, et Soundscape vous donne cet
  endroit précis. Une simple paire de nombres peut se lire dans les deux sens : quand les deux ont un
  sens, les deux vous sont proposés, le plus proche en premier.
* **Recherche hors ligne.** La recherche regarde maintenant toujours dans vos cartes téléchargées en
  plus d’Internet, ce qui trouve beaucoup plus de lieux sans nom. Si vous cherchez sans connexion
  Internet et sans carte hors ligne de l’endroit où vous êtes, Soundscape vous le dit au lieu de ne
  rien trouver.

### Ouvrir un lieu dans une autre appli

Les détails de l’emplacement ont un nouveau bouton **Ouvrir dans une appli de cartes**, qui
liste les applis de cartes et de navigation de votre téléphone. Cochez *Toujours utiliser
cette appli* et le bouton devient, par exemple, *Ouvrir dans Google Maps*, qui l’ouvre tout de
suite; un appui long fait revenir la liste. Les listes *Emplacements à proximité* et *Marqueurs* ont
aussi les actions de lecteur d’écran *Ouvrir dans…* et *Partager*.

### Marqueurs et Itinéraires

Les Marqueurs et les Itinéraires partageaient un seul écran, *Marqueurs et Itinéraires*, avec un
onglet pour chacun, et il était facile d’oublier dans quel onglet on se trouvait. Ce sont désormais
deux écrans distincts, chacun avec son propre bouton sur l’écran d’accueil : *Marqueurs* et
*Itinéraires*, juste sous *Emplacements à proximité*.

Chaque écran dispose d’un bouton *Nouveau* dans le coin supérieur droit. Sur l’écran Itinéraires, il
crée un Itinéraire, comme avant. Sur l’écran Marqueurs, il est nouveau : il propose *Emplacement
actuel* et les catégories des *Emplacements à proximité*, pour que vous puissiez enregistrer un
marqueur sans revenir d’abord à l’écran d’accueil pour trouver le lieu. Les lecteurs d’écran
annoncent ces boutons comme *Nouveau marqueur* et *Nouvel Itinéraire*.

### La balise sonore et les marqueurs

* La balise de l’écran d’accueil affiche maintenant sa **distance et sa direction**, et un lecteur
  d’écran la lit par exemple ainsi : « Balise sonore sur Milngavie Library, 390 mètres, sud-est ». Les
  itinéraires affichent de la même façon la distance jusqu’à l’étape en cours.
* La balise a trois **actions de lecteur d’écran** : *Annoncer la balise* dit où elle se trouve,
  *Renseignements supplémentaires* ajoute l’adresse, et *Ajouter aux marqueurs* l’enregistre.
* Vous pouvez de nouveau **déplacer un marqueur** en faisant glisser la carte depuis l’écran
  *Modifier le marqueur*.

### De meilleures adresses et de meilleurs noms de lieux

Beaucoup de travail a été consacré à ce que Soundscape décrive les lieux comme le ferait une
personne :

* Les lieux sans adresse propre sont désormais décrits par la rue et le quartier où ils se trouvent,
  au lieu de rester vagues.
* Les numéros de rue sont rattachés au bon côté de la chaussée. Auparavant, une adresse pouvait être
  annoncée depuis le trottoir d'en face.
* L'adresse d'un lieu ne répète plus le nom du lieu lui-même.
* Les arrêts d’autobus en Grande-Bretagne utilisent leur nom officiel de transport public, en général
  celui qui figure sur les horaires et sur le panneau de l'arrêt.
* Les sentiers sans nom qui longent une rivière ou un canal portent désormais le nom du cours d'eau
  qu'ils suivent.
* Les chemins et les routes sans nom sont décrits de façon plus sensée, et les mots employés sont
  correctement traduits au lieu d'apparaître en anglais.

### Langues

Vingt et une nouvelles langues ont été ajoutées dans la version 2.0 : arabe, bengali, bulgare, catalan,
croate, tchèque, haoussa, hongrois, indonésien, coréen, lituanien, marathi, serbe, slovaque, slovène, swahili,
tamoul, télougou, thaï, ourdou et vietnamien. Ces langues sont toutes au stade alpha et nous
souhaitons vivement recevoir des retours sur leur exactitude. Au total, Soundscape est désormais
disponible en 47 langues, et ce site de documentation a également été traduit.

L'arabe égyptien a été fusionné avec l'arabe, et le luganda a été retiré : ni l'un ni l'autre ne
disposait d'assez de texte traduit pour être utile.

Les traductions sont un travail collectif et nous accueillons volontiers votre aide, ou vos
corrections lorsqu'une formulation se lit mal. Chaque chaîne peut être améliorée sur
<https://hosted.weblate.org/projects/soundscape-android/androidkmp/>.

### Mode veille

Le mode veille a un nouveau bouton, ***Sortir de veille quand je m’éloigne***. Si vous le
choisissez, Soundscape est désactivé temporairement : il reste silencieux jusqu’à ce que vous
quittiez les lieux, puis sort de veille de lui-même, ce qui est utile quand vous arrivez quelque
part et souhaitez le silence jusqu’à votre prochain départ.

### Distances et parole

Les distances énoncées ont été raccourcies et rendues plus naturelles, et Soundscape passe désormais
à des unités plus grandes lorsque vous vous déplacez vite : des miles ou des kilomètres plutôt qu'un
long décompte en pieds ou en mètres. Chaque langue décide elle-même de la façon d'exprimer une
distance fractionnaire, ce qui était auparavant contraint dans un moule anglais.

### Cartes hors ligne

Les cartes hors ligne sont arrivées avec la version 1.0 et n'ont cessé d'être améliorées :

* Une carte téléchargée peut désormais être mise à jour sur place lorsqu'une version plus récente
  est disponible, depuis l'écran de détail de l'extrait.
* Les cartes inutilisables – un téléchargement corrompu, par exemple – sont désormais clairement
  signalées au lieu d'échouer en silence.
* Les téléchargements sont plus fiables, et l'écran indique ce qui se passe pendant la récupération
  de la liste des cartes disponibles, au lieu d'un indicateur de chargement plein écran.
* Un téléchargement terminé n'apparaît comme terminé qu'une fois réellement prêt à l'emploi.
* Une [carte des régions disponibles]({{ "/users/help-offline-map-extracts.html" | relative_url }})
  est proposée sur ce site.

### Accessibilité

Un travail considérable a été mené sur le comportement des lecteurs d'écran, en particulier dans les
écrans de démarrage où le focus se plaçait auparavant au mauvais endroit. Parmi les autres
améliorations : une meilleure lecture des tailles de fichiers et des nombres décimaux, des
indications « appuyez deux fois pour... » correctes dans les langues où le verbe est en fin de
phrase, et des indications pertinentes là où il n'y en avait aucune.

### Menus et navigation

* **Quitter Soundscape** est désormais le premier élément du menu principal au lieu de figurer plus
  bas.
* Le menu principal ne laisse plus apparaître une bande de l'écran sur le côté, qui offrait aux
  personnes utilisant un lecteur d'écran une zone supplémentaire déroutante.
* Le geste de retour du système ne saute plus un niveau lorsque vous parcourez les catégories dans
  Lieux à proximité.
* Le *tutoriel audio* a été renommé **tutoriel guidé**.
* Les réglages ont été réorganisés, et *Réinitialiser les réglages par défaut* efface désormais
  correctement tout.

### Stabilité

La version 2.0 comprend une longue liste de corrections de plantages et de blocages : blocage de
l'appli sur l'écran de démarrage, blocages lors de la réinitialisation des réglages, plantages
en cas de carte téléchargée endommagée, plantages à l'ouverture des détails d'un itinéraire depuis
l'écran d'accueil, plantages lors du changement de langue, ainsi que plusieurs problèmes signalés
automatiquement via le Play Store. Le comportement au démarrage et vis-à-vis de la batterie a aussi
été rendu plus robuste sur les téléphones qui ferment agressivement les applis en arrière-plan.

### Éléments supprimés
{: #things-that-have-been-removed }

* **La commande vocale** a été supprimée. Elle n'a jamais fonctionné de façon assez fiable pour être
  conservée, et les boutons de contrôle multimédia des écouteurs couvrent l'essentiel du même
  besoin – voyez
  [Aide sur l'utilisation des commandes multimédias]({{ "/users/help-using-media-controls.html" | relative_url }}).
  Soundscape est aussi prêt pour les commandes vocales avec Gemini sur Android 16 et versions
  ultérieures, mais elles ne fonctionneront pas tant que Google n’aura pas publié leur prise en charge
  dans Gemini.

## Nous signaler un problème

Si quelque chose ne va pas, nous aimerions le savoir. Écrivez au Help Desk à l'adresse
<{{ site.support_email }}>, ou demandez sur Slack si vous êtes membre de la STA.

Si une annonce était erronée ou n'a pas eu lieu, un enregistrement de votre trajet nous aide
énormément : nous pouvons le rejouer et voir exactement sur quoi Soundscape s'appuyait. Les
instructions figurent sous
[Fournir un relevé de position pour le débogage]({{ "/testing/test-instructions.html" | relative_url }}#providing-a-debug-location-trace).

## Une note à propos de l'iPhone

Tout ce qui précède concerne l'appli Android, mais il est utile de savoir où est passé le reste du
travail de cette version. Soundscape fonctionne désormais aussi sur iPhone, et les deux applis sont
construites à partir du même code partagé : mêmes écrans, mêmes formulations et mêmes annonces. Une
nouveauté comme les annonces de trajet décrites plus haut arrive donc sur les deux à la fois, au
lieu d'être écrite deux fois. C'est cette base commune qui explique la durée de développement de la
version 2.0, et c'est elle qui devrait permettre aux prochaines versions d'arriver plus vite sur les
deux plateformes. L'appli iPhone est maintenant en bêta publique dans l’appli TestFlight d’Apple, et
tout le monde peut y participer : installez TestFlight à partir de l’App Store, puis ouvrez
<https://testflight.apple.com/join/XFb7C5JN> sur votre iPhone.
