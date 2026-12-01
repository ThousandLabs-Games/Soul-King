# Soul King

**Le blind test des soirées**, sur un seul téléphone Android. Une appli Thousand Labs Games.

- Dépôt officiel : https://github.com/ThousandLabs-Games/Soul-King
- Télécharger la dernière version : https://github.com/ThousandLabs-Games/Soul-King/releases/latest
- Thousand Labs Games : https://thousandlabs-games.github.io

Gratuit, sans compte, sans publicité, sans suivi.

---

## Installer

1. Ouvrez la page **Releases** du dépôt sur le téléphone et téléchargez `SoulKing.apk`.
2. Ouvrez le fichier. Si Android le demande, autorisez l'installation depuis le navigateur.
3. Ensuite, les mises à jour s'installent depuis l'appli : **À propos › Mises à jour**.

Chaque version est signée avec la clé de Soul King. Android refuse toute mise à jour qui ne vient pas de ce dépôt.

---

## Comment jouer

### 1. Choisir la musique
- **Thèmes prêts à jouer** : Mix total, Rap US, Drill, R&B US, Pop internationale, Classiques, Hits mondiaux, Hits du moment, Viraux TikTok, Années 2000, Années 2010, Latino et reggaeton, K-pop, Openings cultes, Spécial One Piece (29 openings), Génériques de dessins animés (chaînes francophones), Chansons Disney, Jeux vidéo, Rap français.
- **Recherche libre** : tapez un artiste, un genre ou un animé. Soul King trouve les morceaux tout seul (artiste, playlists, titres liés).
- **Ma musique** : jouez avec les morceaux du téléphone, même sans connexion. Toute la bibliothèque, un artiste ou un animé.
- **Mode mixte** : dans les thèmes, l'option « Ajouter mes morceaux » mélange vos fichiers aux extraits en ligne. Idéal pour compléter Spécial One Piece avec vos openings.

### 2. Les joueurs
- De 1 à 4 joueurs ou équipes, chacun avec sa couleur.
- À deux, le téléphone se pose entre les joueurs : la zone du haut est retournée pour celui qui est en face.
- Seul, les propositions s'affichent directement pendant l'extrait.

### 3. Les réglages
- Manches : 10, 15, 20 ou 30.
- Durée de l'extrait : 2, 5, 10 ou 15 secondes.
- Réponse : 4 propositions, ou à l'oral avec un arbitre qui valide (il peut afficher la réponse discrètement).
- À deviner : le titre, l'artiste (le chanteur), les deux, ou l'animé pour les thèmes animés.
- Extrait : le moment le plus connu, au hasard dans le morceau, ou depuis le début.
- Le moment le plus connu : pendant la révélation, touchez « Retenir ce passage » au bon moment ; la fois suivante, le morceau démarrera là.
- Sons et vibrations activables.

### 4. Pendant la manche
- Compte à rebours, puis l'extrait démarre.
- Le premier qui appuie sur sa zone répond. La musique se met en pause.
- Mauvaise réponse : −50 points et le joueur est bloqué jusqu'à la manche suivante. Les autres peuvent encore tenter.
- Extrait fini : les buzzers restent ouverts. « Réécouter » rejoue l'extrait, mais les points sont divisés par deux. « Indice 50/50 » retire deux mauvaises propositions, points divisés par deux aussi.

### 5. Les points
- Bonne réponse : 100 points, plus jusqu'à 100 points de bonus selon la rapidité.
- La dernière manche compte double (réglage « Dernière manche à points doubles »).
- En solo, Soul King garde votre record pour chaque thème.
- Fin de partie : podium, réponse la plus rapide, meilleure série, plus de bonnes réponses.
- « Revanche » relance avec de nouveaux morceaux : un morceau déjà joué ne revient pas avant longtemps.
- Mauvaise version (instrumental, reprise, remix) ? « Mauvaise version ? » à la révélation l'écarte pour toujours. À propos permet de tout rétablir.

### Votre catalogue Tone Dial
1. Dans Tone Dial : Menu › Réglages › « Sauvegarder mes données ».
2. Dans Soul King : Ma musique › « Importer ma sauvegarde Tone Dial », puis choisissez le fichier.
3. Soul King reprend vos noms corrigés et vos openings reconnus, et propose de jouer avec vos favoris, vos plus écoutés et vos playlists. Le fichier reste dans l'espace privé de Soul King.

### Astuce : vos openings
Nommez vos fichiers `One Piece Opening 25 - The Peak` : Soul King reconnaît l'animé (One Piece) et le numéro de l'opening.

---

## Vos données
- Vos fichiers musicaux ne quittent jamais le téléphone.
- En ligne, seule la recherche tapée est envoyée au catalogue Deezer, qui fournit des extraits officiels de 30 secondes.
- Pour les animés et dessins animés, seul le nom de l'émission est envoyé à MyAnimeList (via Jikan) ou TVmaze, pour afficher son image.
- L'accès à la musique du téléphone n'est demandé que lorsque vous utilisez « Ma musique » ou le mode mixte.
- Autorisations : fichiers audio, Internet, vibrations, installation des mises à jour. Rien d'autre.

---

## Nouveautés

### Nouvelle version
- 9 nouveaux thèmes : Mix total, Pop internationale, Viraux TikTok, Années 2000, Années 2010, Latino et reggaeton, K-pop, Chansons Disney, Jeux vidéo.
- Mix total : un peu de tout, avec un échantillon d'artistes différent à chaque partie.
- Préparation plus rapide des thèmes qui comptent beaucoup d'artistes.
- Indice 50/50 quand l'extrait est fini (4 propositions) : deux mauvaises réponses disparaissent, la bonne rapporte moitié moins.

---

## Compilation
L'APK est compilé et publié automatiquement par GitHub Actions à chaque envoi sur `main` (voir `.github/workflows/build.yml`).
La clé de signature `signing/soulking.p12` est chiffrée : son mot de passe est le secret `SK_SIGNING_PASSWORD` du dépôt et n'apparaît jamais dans le code.
