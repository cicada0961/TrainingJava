# 📚 TrainingJava – Mini bibliothèque en Java (CLI)

Projet d’entraînement en **Java** : une application **console** de gestion de bibliothèque, sans base de données (tout est en mémoire).

## 🎯 Objectifs
- Appliquer une architecture propre (**Model / Service / UI**)
- Manipuler les collections Java (`List`, `Set`, `Map`)
- Utiliser les **Streams** (`filter`, `map`, `collect`, `groupingBy`)
- Centraliser les **règles métier** dans un service
- Gérer les **exceptions** et s’entraîner au débogage via stacktrace

## ✅ Fonctionnalités
- Livres : ajout, listing, recherche
- Membres : ajout, listing, suppression sécurisée
- Emprunts : emprunter / rendre un livre
- Stock géré automatiquement
- Emprunts en retard
- Stats : livres les plus empruntés
- Menu interactif en console (CLI)

## 🏗️ Architecture
```text
app/
 ├─ model/      (Book, Member, Loan, Identifiable)
 ├─ service/    (LibraryService – logique métier)
 ├─ ui/         (ConsoleMenu – interface console)
 └─ Main.java   (point d’entrée)
