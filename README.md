# 📌 TP Java -- Injection Dynamique des Dépendances avec Reflection

Ce projet Java illustre le principe de **couplage faible** à travers une
**injection dynamique de dépendances**.\
Le choix des classes DAO et Métier ne se fait pas dans le code, mais
dans un fichier externe `config.txt`.\
Le programme charge ensuite ces classes **dynamiquement** grâce à **la
réflexion (Reflection API)**.

------------------------------------------------------------------------

## 📂 Structure du Projet

    untitled/
    │
    ├── src/
    │   ├── dao/
    │   │   ├── idao.java
    │   │   └── daoimpl.java
    │   │
    │   ├── metier/
    │   │   ├── imetier.java
    │   │   └── metierImpl.java
    │   │
    │   ├── presentation/
    │   │   └── Main.java
    │   │
    │   └── config.txt
    │
    └── out/ (généré automatiquement)

------------------------------------------------------------------------

## 📄 Fonctionnement Global

1.  Le programme lit deux lignes du fichier **config.txt** :

        dao.daoimpl
        metier.metierImpl

2.  Les classes sont chargées via :

    ``` java
    Class<?> c = Class.forName(className);
    ```

3.  Création dynamique des instances :

    ``` java
    c.getDeclaredConstructor().newInstance();
    ```

4.  Injection du DAO dans le Métier :

    ``` java
    Method setDaoMethod = cMetier.getMethod("setDao", idao.class);
    setDaoMethod.invoke(metier, dao);
    ```

5.  Exécution :

    ``` java
    metier.calcul();
    ```

------------------------------------------------------------------------

## 🔧 Exemple de `config.txt`

    dao.daoimpl
    metier.metierImpl

------------------------------------------------------------------------

## ▶️ Compilation & Exécution

### Compiler :

``` sh
javac -d out src/dao/*.java src/metier/*.java src/presentation/*.java
```

### Exécuter :

``` sh
java -cp out presentation.Main
```

------------------------------------------------------------------------

## 🎯 Objectifs Pédagogiques

-   Comprendre le **couplage faible**
-   Manipuler **Reflection**
-   Chargement dynamique de classes
-   Injection de dépendances sans framework (type Spring)
-   Utilisation d'un fichier de configuration externe

------------------------------------------------------------------------

## 👨‍💻 Auteur

**Ahmed Labchiri**
