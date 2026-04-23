# JNIDEMO - Laboratoire de Sécurité JNI / NDK

Ce projet Android illustre l'intégration de mécanismes de sécurité natifs via JNI (Java Native Interface) pour détecter les environnements de débogage et d'instrumentation.

## 📺 Démonstration (Exécution sur Émulateur )

 <img src="./demo/demo.gif" width="400">

## 🚀 Fonctionnalités
- **Détection Anti-Debug (ptrace)** : Utilise l'appel système `ptrace` pour vérifier si le processus est déjà tracé par un débogueur.
- **Scan de /proc/self/maps** : Analyse la mémoire du processus à la recherche de signatures d'outils suspects (Frida, Xposed, Magisk, etc.).
- **Gestionnaire de Sécurité Dédié** : Architecture propre utilisant une classe `NativeSecurityManager` pour centraliser les appels natifs.
- **Désactivation Dynamique** : Les fonctions sensibles (calcul de factorielle, message secret) sont bloquées si un environnement suspect est détecté.
- **Journalisation Native** : Logs détaillés dans Logcat avec le tag `ANTI_DEBUG`.

## 🏗️ Architecture du Projet
- **Java** : 
    - `MainActivity.java` : Gère l'interface utilisateur et l'affichage des résultats.
    - `NativeSecurityManager.java` : Interface JNI pour les contrôles de sécurité avec codes d'état.
- **C++ (Native)** : 
    - `native-lib.cpp` : Implémentation bas-niveau des contrôles de sécurité et des fonctions métier.
- **Build** : 
    - `CMakeLists.txt` : Configuration de la compilation native.


## 📊 Scénarios de Test
1. **Exécution Normale** : L'interface affiche "Etat sécurité : OK" en vert.
2. **Exécution sur Émulateur** : Détection automatique comme environnement suspect (Alerte Rouge).
3. **Mode Debug** : Le débogueur Android Studio déclenche les barrières de sécurité natives.

## 🎓 Objectifs Pédagogiques
- Comprendre les transitions Java <-> Native.
- Manipuler les appels système Linux sous Android.
- Implémenter une stratégie de défense en profondeur.
- Apprendre les limites et les faux positifs des protections logicielles.

---
*Projet réalisé dans le cadre d'un laboratoire sur la sécurité Android NDK.*
