# Documentation de Tests API - Blog REST API

## Configuration Postman

### Variables d'environnement
Créer un environnement **"Blog API Local"** avec :

| Variable   | Valeur                    |
|-----------|---------------------------|
| `base_url` | `http://localhost:8080`   |

### Headers par défaut (pour POST et PUT)
| Clé            | Valeur             |
|----------------|--------------------|
| Content-Type   | application/json   |

---

## Prérequis avant les tests

1. XAMPP lancé (Apache + MySQL)
2. Base de données `blog_db` créée dans phpMyAdmin
3. Projet démarré via `mvn spring-boot:run`
4. Vérifier que `http://localhost:8080/swagger-ui.html` est accessible

---

## SCÉNARIO 1 : CRÉATION D'ARTICLES (POST)

### Test 1.1 - Créer un premier article

- **Méthode :** `POST`
- **URL :** `{{base_url}}/api/articles`
- **Headers :** `Content-Type: application/json`
- **Body (raw JSON) :**

```json
{
  "titre": "Introduction à Spring Boot",
  "contenu": "Spring Boot simplifie le développement d'applications Java en fournissant une configuration automatique et un serveur embarqué.",
  "auteur": "Dradone",
  "categorie": "Tech",
  "tags": "java,spring,backend"
}
```

- **Réponse attendue :**
  - **Status :** `201 Created`
  - **Body :** L'article créé avec un `id` généré et une `date` automatique

```json
{
  "id": 1,
  "titre": "Introduction à Spring Boot",
  "contenu": "Spring Boot simplifie le développement d'applications Java...",
  "auteur": "Dradone",
  "categorie": "Tech",
  "tags": "java,spring,backend",
  "date": "2026-03-24"
}
```

---

### Test 1.2 - Créer un deuxième article

- **Méthode :** `POST`
- **URL :** `{{base_url}}/api/articles`
- **Body :**

```json
{
  "titre": "Les bases de MySQL",
  "contenu": "MySQL est un système de gestion de base de données relationnelle open source très utilisé dans le développement web.",
  "auteur": "Amine",
  "categorie": "Base de données",
  "tags": "mysql,sql,database"
}
```

- **Réponse attendue :** `201 Created`

---

### Test 1.3 - Créer un troisième article

- **Méthode :** `POST`
- **URL :** `{{base_url}}/api/articles`
- **Body :**

```json
{
  "titre": "Créer une API REST professionnelle",
  "contenu": "Une API REST bien conçue respecte les conventions HTTP, utilise les bons codes de statut et documente ses endpoints avec Swagger.",
  "auteur": "Dradone",
  "categorie": "Tech",
  "tags": "api,rest,swagger"
}
```

- **Réponse attendue :** `201 Created`

---

### Test 1.4 - Créer un quatrième article

- **Méthode :** `POST`
- **URL :** `{{base_url}}/api/articles`
- **Body :**

```json
{
  "titre": "Guide du développeur débutant",
  "contenu": "Pour débuter en développement, il faut maîtriser les bases : HTML, CSS, JavaScript, puis choisir un framework backend.",
  "auteur": "Sara",
  "categorie": "Formation",
  "tags": "debutant,guide,formation"
}
```

- **Réponse attendue :** `201 Created`

---

### Test 1.5 - Créer un cinquième article

- **Méthode :** `POST`
- **URL :** `{{base_url}}/api/articles`
- **Body :**

```json
{
  "titre": "Sécurité des applications web",
  "contenu": "Les failles les plus courantes sont l'injection SQL, le XSS et le CSRF. Spring Security permet de protéger vos applications.",
  "auteur": "Amine",
  "categorie": "Tech",
  "tags": "securite,web,spring-security"
}
```

- **Réponse attendue :** `201 Created`

---

## SCÉNARIO 2 : LECTURE DES ARTICLES (GET)

### Test 2.1 - Lister tous les articles

- **Méthode :** `GET`
- **URL :** `{{base_url}}/api/articles`
- **Headers :** Aucun requis
- **Body :** Aucun

- **Réponse attendue :**
  - **Status :** `200 OK`
  - **Body :** Tableau JSON contenant les 5 articles créés

```json
[
  {
    "id": 1,
    "titre": "Introduction à Spring Boot",
    "contenu": "...",
    "auteur": "Dradone",
    "categorie": "Tech",
    "tags": "java,spring,backend",
    "date": "2026-03-24"
  },
  {
    "id": 2,
    "titre": "Les bases de MySQL",
    "...": "..."
  }
]
```

- **Vérification :** Le tableau contient exactement 5 éléments

---

### Test 2.2 - Obtenir un article par ID (existant)

- **Méthode :** `GET`
- **URL :** `{{base_url}}/api/articles/1`
- **Body :** Aucun

- **Réponse attendue :**
  - **Status :** `200 OK`
  - **Body :** L'article avec `id: 1`

```json
{
  "id": 1,
  "titre": "Introduction à Spring Boot",
  "contenu": "Spring Boot simplifie le développement d'applications Java...",
  "auteur": "Dradone",
  "categorie": "Tech",
  "tags": "java,spring,backend",
  "date": "2026-03-24"
}
```

---

### Test 2.3 - Obtenir un article par ID (inexistant) - Test erreur 404

- **Méthode :** `GET`
- **URL :** `{{base_url}}/api/articles/999`
- **Body :** Aucun

- **Réponse attendue :**
  - **Status :** `404 Not Found`
  - **Body :**

```json
{
  "erreur": "Article non trouvé avec l'id : 999"
}
```

---

## SCÉNARIO 3 : MODIFICATION D'UN ARTICLE (PUT)

### Test 3.1 - Modifier un article existant

- **Méthode :** `PUT`
- **URL :** `{{base_url}}/api/articles/1`
- **Headers :** `Content-Type: application/json`
- **Body :**

```json
{
  "titre": "Introduction à Spring Boot 3.2",
  "contenu": "Spring Boot 3.2 apporte le support natif de Java 21, les virtual threads et des améliorations de performance significatives.",
  "auteur": "Dradone",
  "categorie": "Tech",
  "tags": "java,spring,backend,java21"
}
```

- **Réponse attendue :**
  - **Status :** `200 OK`
  - **Body :** L'article modifié avec les nouvelles valeurs

```json
{
  "id": 1,
  "titre": "Introduction à Spring Boot 3.2",
  "contenu": "Spring Boot 3.2 apporte le support natif de Java 21...",
  "auteur": "Dradone",
  "categorie": "Tech",
  "tags": "java,spring,backend,java21",
  "date": "2026-03-24"
}
```

- **Vérification :** Faire un `GET /api/articles/1` pour confirmer la modification

---

### Test 3.2 - Modifier un article inexistant - Test erreur 404

- **Méthode :** `PUT`
- **URL :** `{{base_url}}/api/articles/999`
- **Headers :** `Content-Type: application/json`
- **Body :**

```json
{
  "titre": "Test",
  "contenu": "Test contenu",
  "auteur": "Test auteur"
}
```

- **Réponse attendue :**
  - **Status :** `404 Not Found`
  - **Body :**

```json
{
  "erreur": "Article non trouvé avec l'id : 999"
}
```

---

## SCÉNARIO 4 : RECHERCHE (GET)

### Test 4.1 - Recherche par catégorie

- **Méthode :** `GET`
- **URL :** `{{base_url}}/api/articles/categorie/Tech`
- **Body :** Aucun

- **Réponse attendue :**
  - **Status :** `200 OK`
  - **Body :** Tableau contenant 3 articles (ceux de catégorie "Tech")

- **Vérification :** Tous les articles retournés ont `"categorie": "Tech"`

---

### Test 4.2 - Recherche par catégorie sans résultat

- **Méthode :** `GET`
- **URL :** `{{base_url}}/api/articles/categorie/Sport`
- **Body :** Aucun

- **Réponse attendue :**
  - **Status :** `200 OK`
  - **Body :** Tableau vide `[]`

---

### Test 4.3 - Recherche globale par mot-clé (dans le contenu)

- **Méthode :** `GET`
- **URL :** `{{base_url}}/api/articles/search?query=spring`
- **Body :** Aucun

- **Réponse attendue :**
  - **Status :** `200 OK`
  - **Body :** Articles contenant "spring" dans le titre, contenu, auteur ou tags

- **Vérification :** Les articles 1, 3 et 5 doivent apparaître

---

### Test 4.4 - Recherche globale par auteur

- **Méthode :** `GET`
- **URL :** `{{base_url}}/api/articles/search?query=Dradone`
- **Body :** Aucun

- **Réponse attendue :**
  - **Status :** `200 OK`
  - **Body :** 2 articles écrits par Dradone (id 1 et 3)

---

### Test 4.5 - Recherche globale par tag

- **Méthode :** `GET`
- **URL :** `{{base_url}}/api/articles/search?query=database`
- **Body :** Aucun

- **Réponse attendue :**
  - **Status :** `200 OK`
  - **Body :** 1 article (id 2, tag "database")

---

### Test 4.6 - Recherche globale sans résultat

- **Méthode :** `GET`
- **URL :** `{{base_url}}/api/articles/search?query=python`
- **Body :** Aucun

- **Réponse attendue :**
  - **Status :** `200 OK`
  - **Body :** `[]`

---

## SCÉNARIO 5 : SUPPRESSION D'UN ARTICLE (DELETE)

### Test 5.1 - Supprimer un article existant

- **Méthode :** `DELETE`
- **URL :** `{{base_url}}/api/articles/4`
- **Body :** Aucun

- **Réponse attendue :**
  - **Status :** `204 No Content`
  - **Body :** Vide

- **Vérification :** Faire un `GET /api/articles` et confirmer qu'il ne reste que 4 articles

---

### Test 5.2 - Supprimer un article inexistant - Test erreur 404

- **Méthode :** `DELETE`
- **URL :** `{{base_url}}/api/articles/999`
- **Body :** Aucun

- **Réponse attendue :**
  - **Status :** `404 Not Found`
  - **Body :**

```json
{
  "erreur": "Article non trouvé avec l'id : 999"
}
```

---

## SCÉNARIO 6 : VALIDATION DES DONNÉES (POST) - Tests erreur 400

### Test 6.1 - Titre vide

- **Méthode :** `POST`
- **URL :** `{{base_url}}/api/articles`
- **Body :**

```json
{
  "titre": "",
  "contenu": "Un contenu valide",
  "auteur": "Auteur valide"
}
```

- **Réponse attendue :**
  - **Status :** `400 Bad Request`
  - **Body :**

```json
{
  "titre": "Le titre est obligatoire"
}
```

---

### Test 6.2 - Tous les champs obligatoires vides

- **Méthode :** `POST`
- **URL :** `{{base_url}}/api/articles`
- **Body :**

```json
{
  "titre": "",
  "contenu": "",
  "auteur": ""
}
```

- **Réponse attendue :**
  - **Status :** `400 Bad Request`
  - **Body :**

```json
{
  "titre": "Le titre est obligatoire",
  "contenu": "Le contenu est obligatoire",
  "auteur": "L'auteur est obligatoire"
}
```

---

### Test 6.3 - Champs obligatoires manquants

- **Méthode :** `POST`
- **URL :** `{{base_url}}/api/articles`
- **Body :**

```json
{
  "categorie": "Tech"
}
```

- **Réponse attendue :**
  - **Status :** `400 Bad Request`
  - **Body :** Messages d'erreur pour titre, contenu et auteur

---

### Test 6.4 - Validation sur PUT (modification)

- **Méthode :** `PUT`
- **URL :** `{{base_url}}/api/articles/1`
- **Body :**

```json
{
  "titre": "",
  "contenu": "",
  "auteur": ""
}
```

- **Réponse attendue :**
  - **Status :** `400 Bad Request`
  - **Body :** Messages de validation identiques au POST

---

## RÉCAPITULATIF DES ENDPOINTS

| #  | Méthode  | URL                                    | Description                  | Status OK | Status Erreur |
|----|----------|----------------------------------------|------------------------------|-----------|---------------|
| 1  | POST     | `/api/articles`                        | Créer un article             | 201       | 400           |
| 2  | GET      | `/api/articles`                        | Lister tous les articles     | 200       | -             |
| 3  | GET      | `/api/articles/{id}`                   | Obtenir un article par ID    | 200       | 404           |
| 4  | PUT      | `/api/articles/{id}`                   | Modifier un article          | 200       | 400, 404      |
| 5  | DELETE   | `/api/articles/{id}`                   | Supprimer un article         | 204       | 404           |
| 6  | GET      | `/api/articles/categorie/{categorie}`  | Filtrer par catégorie        | 200       | -             |
| 7  | GET      | `/api/articles/search?query={mot}`     | Recherche globale            | 200       | -             |

## ORDRE D'EXÉCUTION RECOMMANDÉ

1. Tests 1.1 a 1.5 (Créer les 5 articles)
2. Test 2.1 (Vérifier que tous les articles existent)
3. Test 2.2 (Lire un article par ID)
4. Test 2.3 (Tester l'erreur 404)
5. Test 3.1 (Modifier un article)
6. Test 3.2 (Modifier un article inexistant)
7. Tests 4.1 a 4.6 (Toutes les recherches)
8. Test 5.1 (Supprimer un article)
9. Test 5.2 (Supprimer un article inexistant)
10. Tests 6.1 a 6.4 (Validation des données)
