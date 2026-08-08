# Projet Java – Bank Program

Petit programme Java réalisé dans le cadre de mon apprentissage de Java. Il simule un espace bancaire simple permettant de consulter son solde, d'ajouter de l'argent ou d'en retirer, via un menu interactif en console.

## 🎯 Objectif

Ce TP m'a permis de pratiquer :
- Les boucles `while` pour créer un menu interactif persistant
- Le `switch` avec expressions `->` et blocs multi-instructions
- La création et l'appel de méthodes statiques (`static`)
- Le passage de paramètres et le retour de valeurs entre méthodes
- La validation des entrées utilisateur (montants invalides, solde insuffisant)
- Les types `double`, `boolean` et `String`

## ⚙️ Fonctionnement

Au lancement, un menu s'affiche en boucle avec 4 options :
1. **Voir Solde** – affiche le solde actuel
2. **Ajouter du solde** – dépose un montant (doit être positif)
3. **Retirer** – retire un montant (doit être positif et ne pas dépasser le solde)
4. **Quitter** – met fin au programme

Toute saisie en dehors de 1-4 affiche un message d'erreur et relance le menu.

## ▶️ Exécution

### Exemple de résultat
<img width="632" height="287" alt="image" src="https://github.com/user-attachments/assets/cbb6ab10-e76d-4338-ba6d-10855a508019" />




## 🚀 Améliorations possibles

 - Ajouter un historique des transactions
- Permettre la gestion de plusieurs comptes
- Ajouter une interface graphique

---
*Projet réalisé dans le cadre de mon auto-apprentissage de Java.*
