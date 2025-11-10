# FormScan ESI

## Auteurs

**Ilias**  

---

## Description du Projet

FormScan est une application Java permettant de gérer automatiquement des inscriptions à partir de formulaires papier (remplis à la main ou imprimés), grâce à la technologie OCR (Tesseract via Tess4J).  
Elle remplace la saisie manuelle par une extraction automatisée des données, avec stockage dans une base de données SQLite, et une interface JavaFX pour gérer les inscriptions.

---

## Diagramme de Classe

Le diagramme de classe ci-dessous illustre la structure du modèle de l'application :

![Diagramme de classe](img/diag.png)

---

## Choix de l'Architecture

L'architecture retenue pour ce projet est **Model-View-Controller (MVC)**, complétée par le **Repository Pattern** et une couche **Service** pour encapsuler la logique métier.

- **Modèle** : `Inscrit`, `Formulaire`, `InscriptionResult`
- **Vue (FXML)** : `Accueil.fxml`, `ListeInscrits.fxml`, `FormulaireInscrit.fxml`, `ImportOCR.fxml`
- **Contrôleurs** : associés à chaque vue
- **Services** : `InscriptionService`, `OCRService`
- **Repository** : `InscritRepository`

---

## Plan de Tests Fonctionnels

| Fonction       | Entrée testée                    | Résultat attendu                              |
|----------------|----------------------------------|-----------------------------------------------|
| OCR            | Image de formulaire scanné       | Extraction correcte des champs texte          |
| Ajouter        | Formulaire complet               | Inscrit ajouté dans la base                   |
| Modifier       | Modification du prénom           | Donnée mise à jour dans la base               |
| Supprimer      | Supprimer un inscrit             | Suppression de l’entrée dans la base          |
| Lister / Rechercher | Recherche par email         | Résultat filtré correctement dans la TableView |

---

## Calendrier Hebdomadaire des Tâches

### Semaine 1 – 6H
| Qui   | Description                              |
|-------|------------------------------------------|
| Tous  | Analyse du projet                        |
| Ilias | Initialisation de Git                    |
| Ilias   | Configuration de l'environnement         |

### Semaine 2 – 6H
| Qui   | Description                              |
|-------|------------------------------------------|
| Ilias | Implémentation de la partie OCR          |
| Ilias   | Implémentation de la base de données     |

### Semaine 3 – 6H
| Qui   | Description                              |
|-------|------------------------------------------|
| Tous  | Création des vues FXML                   |
| Ilias | Contrôleur pour ajouter un inscrit       |
| Ilias   | Contrôleur pour modifier et supprimer    |

### Semaine 4 – 6H
| Qui   | Description                              |
|-------|------------------------------------------|
| Ilias | Liaison OCR → Formulaire → Base SQL      |
| Ilias   | Test unitaire des services et DAO        |

### Semaine 5 – 6H
| Qui   | Description                              |
|-------|------------------------------------------|
| Tous  | Finalisation, test global, nettoyage     |

---

## Installation et Utilisation

1. Clonez ce repository :
```bash
git clone https://github.com/iliasbenbaiad/FormScan.git
```

2. Démarrez le projet en exécutant :
```bash
mvn javafx:run
```

3. Assurez-vous que Tesseract est installé sur votre machine.

---

## Problèmes connus de l'application

- Certains formulaires manuscrits très mal écrits donnent des résultats OCR peu fiables.
- Nécessité de vérifier manuellement certaines données extraites.
- L'export PDF n'est pas encore disponible.

---

## Rétrospective

Nous avons constaté les différences suivantes entre le diagramme de classes imaginé au départ et l'implémentation réalisée :

- Le service `OCRService` a dû être enrichi pour gérer les erreurs de reconnaissance.
- Une classe `InscriptionResult` a été ajoutée pour représenter les résultats OCR intermédiaires avant validation.

