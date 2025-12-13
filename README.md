# 📘 ATL Integration des données

Ce projet Java illustre une intégration simple de données à l’aide d’**Apache Spark**.  
Il permet de charger un fichier de données (CSV, JSON, Parquet, etc.) dans un `Dataset<Row>` via une classe utilitaire `Master`.

---

## 🚀 Fonctionnement

### **Main.java**
Le point d’entrée du programme crée un objet `Master`, charge les données, puis affiche le contenu ainsi que des statistiques descriptives :

```java
Master master01 = new Master("toto", "local", "csv", "");
master01.getData().show();
master01.getData().describe();
````

---

## 🧩 Classe Master

La classe `Master` encapsule :

* La création d’une **SparkSession**
* Le chargement d’un dataset en utilisant un format donné (ex : CSV)
* Une API simple pour récupérer les données ou arrêter la session Spark

### **Chargement des données**

```java
Dataset<Row> dt = sp.read()
    .format(Format)
    .option("header", true)
    .option("delimiter", ";")
    .load(FilePath);
```

---

## 📦 Prérequis

* **Java 8+**
* **Apache Spark 3+**
* Un fichier de données compatible (CSV, JSON…)

Assurez-vous que Spark est correctement configuré (variables `SPARK_HOME`, etc.).

---

## ▶️ Utilisation

### 1. Compiler le projet :

```bash
mvn clean package
```

### 2. Lancer le programme :

```bash
java -jar target/ATLIntegrationDonnee.jar
```

---

## ⚠️ Remarques importantes

* Le paramètre `FilePath` doit être un chemin valide vers un fichier supporté par Spark.
* Le mode master `"local"` permet l'exécution en environnement local sans cluster.
* Veillez à arrêter la session Spark via :

```java
master01.stopSparkSession();
```

---

## 📄 Structure du projet

```
src/
 └── main/java/fr/thorbeorn/ATLIntegrationDonnee/
     ├── Main.java
     └── Masters/
         └── Master.java
```

---

## 🛠️ Améliorations possibles

* Gestion des erreurs (fichier manquant, format incorrect, etc.)
* Ajout de logs via Log4J/SLF4J
* Support d'autres options de lecture Spark
* Ajout de tests unitaires JUnit

---

## 👤 Auteur

Projet développé dans le cadre d’un module d’intégration de données utilisant Apache Spark.
