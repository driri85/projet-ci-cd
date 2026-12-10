## TP 07

### 4

| Run     | Heure | Durée | Lien du run   |
| ------- |-------|-------|---------------|
| prévu   | 12:43 | 30    | —             |
| 1er run | 12:43 | 24    | 147429314080  |
| 2e run  | 12:44 | 18    | 147429955244  |

### 5

1er run :
```shell
maven cache is not found
```

2eme run: 
```shell
Cache restored from key: setup-java-Linux-x64-maven-974bfc784c9d04a6451ec145a6807a5948839e0e28d852b51072ccce688520a7
```

### 7

```shell
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.15.0:compile (default-compile) on project projet-ci-cd: Fatal error compiling: error: release version 25 not supported -> [Help 1]
```
build 21: Process completed with exit code 1.
build 25: BUILD SUCCESS

### 9
```html
{"version":"0.1.0-SNAPSHOT"}
```

### 10
```shell
Warning: No files were found with the provided path: traget/projet-ci-cd-*.jar. No artifacts will be uploaded.
```

couleur du job: vert


### pour aller plus loin

rien ne casse 

## VersionTest.java : les trois temps des tests

### 1
| Test                                   | Préparé                                                | Exécuté                               | Vérifié                                            |
|----------------------------------------|--------------------------------------------------------|---------------------------------------|----------------------------------------------------|
| `parse_reads_the_three_numbers` (l. 15) | la chaîne `"1.4.2"`                                    | `Version.parse(...)`                  | `major() == 1`, `minor() == 4`, `patch() == 2`     |
| `next_minor_resets_the_patch` (l. 25)  | une version 1.4.2, obtenue par `Version.parse("1.4.2")` | `.nextMinor()`                        | le résultat s'écrit `"1.5.0"`                      |
| `compare_is_numeric` (l. 33)           | deux versions, 1.10.0 et 1.9.0                         | `compareTo(...)`                      | le résultat est `> 0`, donc 1.10.0 est après 1.9.0 |
| `parse_rejects_garbage` (l. 39)        | la chaîne mal formée `"1.4"`                           | `Version.parse("1.4")`, dans la lambda | une `IllegalArgumentException` est levée           |

### 2

| Moment  | Tests | Couverture `Version` | Couverture `App` |
| ------- |-------|----------------------|------------------|
| étape 2 | 4     | 65%                  | 0%               |
| étape 6 | 6     | 68%                  | 0%               |
| étape 8 |       | 82%                  | 0%               |


### 3

```shell
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.13.0:testCompile (default-testCompile) on project projet-ci-cd: Compilation failure
[ERROR] /home/adrien/Nextcloud/Adrien/SDV/M1/CI-CD/projet-ci-cd/src/test/java/org/sebsy/cicd/VersionTest.java:[34,46] cannot find symbol
[ERROR]   symbol:   method nextMajor()
[ERROR]   location: class org.sebsy.cicd.Version
```

### 4

```shell
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
```

### 7

Prediction: verify va crashé car couverture de version < 80%

```shell
[WARNING] Rule violated for class org.sebsy.cicd.Version: instructions covered ratio is 0.74, but expected minimum is 0.80
```

### 12

```shell
[ERROR] Low: Comparison of String objects using == or != in org.sebsy.cicd.App.health(HttpExchange) [org.sebsy.cicd.App] At App.java:[line 38] ES_COMPARING_STRINGS_WITH_EQ
```

### 13

```shell
Some checks were not successful
4 failing, 2 expected, 1 successful checks.
```

### Pour aller plus loin

```shell
[INFO] ------------------------------------------------------------------------
[ERROR] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  3.255 s
[INFO] Finished at: 2026-12-08T15:58:24+01:00
[INFO] ------------------------------------------------------------------------
```
```shell
[ERROR] Failed to execute goal com.diffplug.spotless:spotless-maven-plugin:3.10.4:check (spotless) on project projet-ci-cd: Unable to format file /home/adrien/Nextcloud/Adrien/SDV/M1/CI-CD/projet-ci-cd/src/main/java/org/sebsy/cicd/App.java
[ERROR] Step 'palantir-java-format' found problem in 'App.java':
[ERROR] App.java:L19 palantir-java-format(palantir-java-format) error: java.lang.NoSuchFieldError: Class com.sun.tools.javac.tree.JCTree$JCCompilationUnit does not have member field 'com.sun.tools.javac.tree.EndPosTable endPositions' (...)
```

Pour mesurer comme SonarQube Cloud la couverture du seul code nouveau, et non de toute la classe, `jacoco:check` devrait connaître les lignes ajoutées ou modifiées depuis une référence (branche `main`, tag ou version précédente), donc avoir accès à l'historique Git.


## TP 09

### 3

| Mesure                                        | Valeur   |
| --------------------------------------------- |----------|
| taille de `demo-cicd:local` (étape 3)         | 109MB    |
| taille de `maven:3.9-eclipse-temurin-25`      | 181MB    |
| contexte avant `.dockerignore` (étape 5)      | ?        |
| contexte après `.dockerignore`                | ?        |
| premier build en CI (étape 7)                 | 1.13 min |
| second build en CI                            | 34 sec   |
| visibilité du paquet à sa création (étape 12) | public   |


### 4

Prediction: 
- pour App.java:
  - FROM eclipse-temurin:25-jre-noble
- pour pom.xml:
  - FROM maven:3.9-eclipse-temurin-25 AS build

### 9

```shell
Run docker run -d --name app -p 8080:8080 "$IMAGE:ci"
  docker run -d --name app -e HEALTH=down -p 8080:8080 "$IMAGE:ci"
  for i in $(seq 1 15); do curl -fs localhost:8080/health && break || sleep 1; done
  curl -fsS http://localhost:8080/health | grep -q '"UP"' \
    || { docker logs app; echo "::error::/health KO"; exit 1; }
  docker rm -f app
  shell: /usr/bin/bash -e {0}
  env:
    IMAGE: ghcr.io/driri85/projet-ci-cd
f9afe2c12bb96ac0b409d1be4a3994a3e68e481b5eebd6d33687729e8a03150b
curl: (22) The requested URL returned error: 503
Error: /health KO
Error: Process completed with exit code 1.
```

### 11

```shell

Recent tagged image versions

    main
    latest

```

le tag "latest" sera mis sur le push le plus récent


### Pour aller plus loin

Ce qui cesse de fonctionner
- Shell et outils : il n'y a plus de sh, bash, curl, wget, apt ni ls dans l'image. docker exec -it app sh échoue.
- Healthcheck : un HEALTHCHECK CMD curl ... ne marcherait plus. Aucun n'existe dans ce projet. La sonde doit venir de l'extérieur, comme dans votre smoke test et comme le fait
  Kubernetes.
- Commandes en forme shell : ENTRYPOINT java -jar app.jar ou CMD sans crochets ne marcheraient plus. Vous êtes déjà en forme exec.
- Débogage : pour déboguer, il faut le tag :debug (avec busybox) ou docker debug / un conteneur éphémère.

Pourquoi c'est plutôt une bonne nouvelle
- Moins de surface d'attaque : avec seulement le JRE et ses bibliothèques, il y a moins de paquets, donc moins de CVE dans les scans. Un attaquant qui obtient une exécution de
  code n'a ni shell, ni curl pour télécharger un outil, ni gestionnaire de paquets.
- Plus petit : l'image est plus petite que eclipse-temurin:25-jre-noble, donc plus rapide à pousser et à tirer.
- Plus propre : l'image ne contient que l'application, sans outil de débogage laissé en production.



## TP 10

### 1

```
$ git ls-remote --tags https://github.com/aquasecurity/trivy-action 'v0.36.0*'
a9c7b0f06e461e9d4b4d1711f154ee024b8d7ab8	refs/tags/v0.36.0
ed142fd0673e97e23eac54620cfb913e5ce36c25	refs/tags/v0.36.0^{}
```

C'est la ligne `refs/tags/v0.36.0^{}` (`ed142fd0…`) qui désigne le commit. La première ligne est l'objet
du tag annoté lui-même (a9c7b0f…), pas un commit : le suffixe `^{}` est le tag « déréférencé ».
On épingle donc `ed142fd0673e97e23eac54620cfb913e5ce36c25`.

### 2

Toutes les lignes de l'extrait sont `HIGH` (aucune `CRITICAL` visible). La seule qui a un correctif :

| Library | Vulnerability | Severity | Status | Installed | Fixed |
|---|---|---|---|---|---|
| libc-bin (et libc6) | CVE-2026-136270 | HIGH | fixed | 2.41-12+deb13u5 | 2.41-12+deb13u6 |

Les autres (libexpat1 x5, libuuid1 x4) sont `affected` : pas de version corrigée disponible.

Total annoncé par Trivy : non lisible dans l'extrait (la ligne `Total: N (HIGH: x, CRITICAL: y)` qui précède
le tableau n'a pas été collée). Comptage à la main du seul tableau collé : 10 CVE distinctes (1 + 5 + 4),
sur 4 paquets. À remplacer par le total officiel.


### 5

Résumé du rapport :

| Cible | Type | Vulnérabilités | Secrets |
|---|---|---|---|
| `ghcr.io/driri85/projet-ci-cd:ci` (debian 13.8) | debian | **11** | - |
| `app/app.jar` | jar | **0** | - |

Total Debian : `Total: 11 (HIGH: 11, CRITICAL: 0)`. Le jar est propre : plus de Log4Shell
(CVE-2021-44228), ni de CVE-2021-45046 / CVE-2021-45105.

Détail des 11 CVE, toutes `HIGH` :

| Paquet | CVE | Statut | Version installée | Version corrigée | Titre |
|---|---|---|---|---|---|
| libc-bin, libc6 | CVE-2026-136270 | fixed | 2.41-12+deb13u5 | 2.41-12+deb13u6 | `OUTPUT_CHARSET` non assaini, transmis… |
| libexpat1 | CVE-2026-113351 | affected | 2.9.0-1~deb13u1 | - | DoS : suivi mémoire incorrect dans `XML_ParserReset` |
| libexpat1 | CVE-2026-115506 | affected | 2.9.0-1~deb13u1 | - | DoS : détection tardive de l'amplification d'entités |
| libexpat1 | CVE-2026-117610 | affected | 2.9.0-1~deb13u1 | - | DoS : déréférencement NULL dans une entité externe |
| libexpat1 | CVE-2026-118370 | affected | 2.9.0-1~deb13u1 | - | DoS : dépassement d'entier à l'analyse des attributs XML |
| libexpat1 | CVE-2026-137992 | affected | 2.9.0-1~deb13u1 | - | DoS : déclarations d'attributs XML dupliquées |
| libuuid1 | CVE-2026-76642 | affected | 2.41.5-0+deb13u1 | - | util-linux : un helper de montage en échec exécute quand même les post-hooks X-mount privilégiés |
| libuuid1 | CVE-2026-78408 | affected | 2.41.5-0+deb13u1 | - | util-linux : `nsenter --join-cgroup` divulgue l'autorité de migration du cgroup racine |
| libuuid1 | CVE-2026-78409 | affected | 2.41.5-0+deb13u1 | - | util-linux : `X-mount.subdir` peut s'échapper via des liens symboliques intermédiaires |
| libuuid1 | CVE-2026-78410 | affected | 2.41.5-0+deb13u1 | - | util-linux : les bind mounts restreints n'épinglent pas la source |

(libc-bin et libc6 partagent la même CVE : 10 CVE distinctes, 11 lignes paquet/CVE, d'où le total de 11.)

Le job reste rouge (`Error: Process completed with exit code 1`) : `exit-code: '1'` bloque sur toute CVE
`HIGH`/`CRITICAL`, y compris celles sans correctif (`affected`). Seule CVE réellement corrigeable : celle de
libc (`2.41-12+deb13u6`), via une image de base reconstruite. Les 9 autres n'ont pas de version corrigée.



### 13

Ligne `purl` de `log4j-core` dans `target/bom.json` (CycloneDX 1.6) :

```
"purl" : "pkg:maven/org.apache.logging.log4j/log4j-core@2.26.1?type=jar"
```

Composants de la livraison : **2** (`log4j-core` et `log4j-api`, tous deux en `2.26.1`, scope `required`).
Le projet lui-même (`pkg:maven/org.sebsy/projet-ci-cd@0.1.0-SNAPSHOT`) est le composant racine du SBOM
(`metadata.component`), pas un composant livré en plus.

JUnit en est écarté par `<scope>test</scope>` sur la dépendance `junit-jupiter` dans le `pom.xml` : une
dépendance de scope `test` n'est ni sur le classpath de compilation/exécution, ni embarquée par le plugin
shade dans le jar livré. Le plugin CycloneDX est configuré avec `<includeTestScope>false</includeTestScope>`
pour que le SBOM suive la même règle. Le driver `postgresql` (scope `test` aussi) en est écarté de la même façon.


### Pour aller plus loin : SBOM CycloneDX (Maven) contre SBOM Trivy

SBOM Trivy généré en local sur l'image construite (`trivy image --format cyclonedx`, Trivy 0.70.0),
comparé à `target/bom.json`. Les deux ne décrivent pas le même objet.

| | CycloneDX (Maven) | Trivy (image) |
|---|---|---|
| Périmètre | ce que le build livre (le `pom.xml`) | ce qu'il y a dans l'image (OS + jar) |
| Composants | 2 (`log4j-core`, `log4j-api`) | 29 : 25 paquets Debian, 1 système, 3 `pkg:maven` |
| Racine | `projet-ci-cd` (type `library`) | `projet-sbom` (type `container`) |

Ce que Trivy voit et que CycloneDX ignore :
- les 25 paquets système `pkg:deb` (dont `temurin-25-jre`, `libc6`, `libexpat1`, `libuuid1`, `zlib1g`) et la
  version de l'OS (Debian 13.8) : ce sont ceux des CVE Debian du scan de la PR, Maven ne peut pas les voir ;
- le contenu réel de `app/app.jar` : Trivy y retrouve aussi `projet-ci-cd` lui-même (3 `pkg:maven` en tout) ;
- pour chaque composant, l'emplacement où il a été trouvé dans l'image (propriété `aquasecurity:trivy:FilePath`).

Ce que CycloneDX voit et que Trivy ignore :
- les métadonnées de chaque dépendance : éditeur (« The Apache Software Foundation »), description, licences,
  références externes, et le hash SHA-1 propre à chaque jar (chez Trivy, les trois hashes sont identiques :
  c'est celui de `app.jar`) ;
- le suffixe `?type=jar` des purl ;
- le contexte du build : scopes et exclusions déclarés dans le `pom.xml` (JUnit, driver Postgres).

Dans les deux cas `vulnerabilities` est vide : `--format cyclonedx` désactive le scan de vulnérabilités,
sauf avec `--scanners vuln`. Pour tout inventorier il faut les deux : CycloneDX pour la chaîne de build et les
licences, Trivy pour l'image déployée.

### Pour aller plus loin : de la CVE au correctif (Log4Shell)

| | Date (UTC) | Source |
|---|---|---|
| Publication de CVE-2021-44228 | 2021-12-10 10:15 | API NVD |
| `log4j-core` 2.15.0 (première version corrigée) | 2021-12-09 18:26 | Maven Central |

Écart : le correctif est sorti environ **16 heures avant** la fiche NVD (15 h 49 min). Il n'y a donc pas eu
de délai entre la CVE et le correctif : le correctif existait déjà quand la CVE est devenue publique.

La 2.15.0 était incomplète : CVE-2021-45046 a demandé la 2.16.0, et CVE-2021-45105 la 2.17.0 (les trois
étaient signalées par le scan de la PR sur la 2.14.1). Le projet est maintenant en 2.26.1.

## TP 11

### 4

| PR fusionnée | Version attendue (heure) | Version proposée |
| ------------ |--------------------------|------------------|
| `fix: …`     | 0.1.1(9:50)              | 0.1.1            |
| `feat: …`    | 0.2.0(9:50)              | 0.2.0            |
| `feat!: …`   | 1.0.0(9:50)              | 1.0.0            |

### 7

combien de checks vous y voyez: 9
combien vous en attendez si vous la fermez puis la rouvrez vous-même: 9
nombre de checks réel: 9

### 9

tag: v2.0.0

```markdown
# Changelog

## [2.0.0](https://github.com/driri85/projet-ci-cd/compare/v1.0.0...v2.0.0) (2026-12-10)


### ⚠ BREAKING CHANGES

* created etape 7

### Features

* PR release pour etape 8 ([0e1803c](https://github.com/driri85/projet-ci-cd/commit/0e1803c97de9dc73b193a6a6e5d148945e6c5338))

## [1.0.0](https://github.com/driri85/projet-ci-cd/compare/v0.2.0...v1.0.0) (2026-12-10)


### ⚠ BREAKING CHANGES

* updated journal.md

### Features

* updated journal.md ([6a91188](https://github.com/driri85/projet-ci-cd/commit/6a91188ef4c97ef94cb4f953929f854c50c84e3c))

## [0.2.0](https://github.com/driri85/projet-ci-cd/compare/v0.1.1...v0.2.0) (2026-12-10)


### Features

* updated etape 4 ([153d8f7](https://github.com/driri85/projet-ci-cd/commit/153d8f771048dadd5d21b4754b3da29b7a753cc4))

## [0.1.1](https://github.com/driri85/projet-ci-cd/compare/v0.1.0...v0.1.1) (2026-12-10)


### Bug Fixes

* test etape 4 ([76fafbf](https://github.com/driri85/projet-ci-cd/commit/76fafbfff5b0fcc099f7c93d46f8ed5c6df694db))
* test etape 4 ([9599d85](https://github.com/driri85/projet-ci-cd/commit/9599d85a5a63b0fb98593529c4907bad871b43ea))
```

image.yml s'est lancé 
jeton:
```yml
cache-from:
  - type=gha
cache-to:
  - type=gha,mode=max
context: .
load: true
tags:
  - ghcr.io/driri85/projet-ci-cd:ci
```

## TP 12

### 3

Some checks are waiting for approval
This workflow requires approval from a maintainer.

d'après les réglages, les seul personnes qui peuvent aprouvé sont moi (propriétaire) et les colaborateurs (ici: ssy-sdv)

### 6

{"version":"2.1.1"}
heure: 11:57

### 7

{"version":"2.1.0"}
temps pris: 17s

### 8

```shell
curl: (22) The requested URL returned error: 503
Error: /health KO
Error: Process completed with exit code 1.
```

### 11
{"status":"UP"}{"version":"2.1.5"}

Déploiement 2.1.5 : OK #52


### Pour aller plus loin

1. Quelle stratégie ?

Aucune des trois. docker rm -f app puis docker run correspond à un déploiement recreate : on arrête l'ancienne version avant de démarrer la nouvelle, avec une coupure entre les
deux.

Pour en faire un blue-green, il manque :
- deux conteneurs en parallèle (app-blue sur 8080, app-green sur 8081) ;
- un reverse proxy (nginx, Traefik…) devant eux, qui dirige le trafic vers l'un des deux ;
- une vérification de /health et /version sur la nouvelle version avant la bascule ;
- l'ancienne version conservée pour revenir en arrière en rebasculant le proxy ;
- un serveur persistant, car sur le runner il n'y a jamais d'ancienne version.

Le rôle de production devient une promotion : une personne décide de mettre en production une version déjà publiée et vérifiée en staging. C'est la même image, sans
reconstruction.

L'information manquante est la version qui tournait avant. Il faut la lire avant le docker rm, car ensuite elle est perdue.


### 7

|                  | Prédiction (heure) | Étape 7     | Étape 8, après `if: always()` |
| ---------------- |--------------------|-------------|-------------------------------|
| État de ci-gate  | exit-code 1       | skipped     | exit code 1                   |
| Bouton de fusion | grisé              | fonctionnel | grisé                         |

Required checks failing
Fix the failing required checks.

### 10

ci-gateExpected — Waiting for status to be reported

il faut changer ci-gate en gate dans le ruleset sous "Require status checks to pass"

### 13

git diff --stat donne 16 lignes ajoutées et 91 supprimées, soit 75 lignes de moins.


### Pour aller plus loin


**GitHub App**

release.yml génère un jeton d'installation avec actions/create-github-app-token et le passe à release-please (variable APP_CLIENT_ID, secret APP_PRIVATE_KEY).

- Ce que l'App peut faire et pas le GITHUB_TOKEN : ses PR, push et tags déclenchent d'autres workflows. La Release PR reçoit donc sa CI sans réouverture manuelle.
- Ce que je lui ai confié : l'écriture sur le code (Contents) et les pull requests de ce dépôt. La clé privée n'expire pas toute seule : quiconque la lit peut créer des jetons jusqu'à sa révocation.

**Composite action ou reusable workflow ?**

J'ai créé l'action composite setup-jdk dans le dépôt partagé. Une composite action remplace des étapes et s'exécute sur le runner du job appelant ; un reusable workflow remplace des jobs entiers, avec leurs propres runners.
Je préfère la composite action quand le morceau répété doit préparer le job en cours (installer le JDK avant mvn).

**Second projet : qu'est-ce qui casse en premier ?** 

- image.yml : les permissions. Sans packages: write sur le job appelant, le run est refusé au démarrage.
- java-ci.yml : les inputs, si artifact-path est oublié ou ne correspond à aucun fichier.
- Secrets : probablement rien, seul le GITHUB_TOKEN est utilisé.
- Ensuite, les hypothèses cachées qui ne sont pas des inputs : Maven, un Dockerfile à la racine, le port 8080 et /health.
