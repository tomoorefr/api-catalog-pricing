# API Catalog Pricing

Une API Spring Boot (suivant une architecture DDD) pour récupérer le catalogue de produits et calculer les prix des paniers, incluant les taxes et frais d'importation.

## Caractéristiques techniques

### Version Java
- **Java 21**

### Sécurité
**IMPORTANT** : L'API n'est actuellement **pas protégée**. Toutes les ressources sont accessibles sans authentification.

Il est nécessaire d'y brancher son système d'authentification et d'autorisation, par exemple des tokens JWT. 

### Gestion des erreurs globale
L'application dispose d'un gestionnaire d'exceptions global via la classe `GlobalExceptionHandler`. Cette classe intercepte les exceptions et retourne des réponses HTTP standardisées avec les codes d'erreur appropriés.

### Logging des appels API
Un intercepteur `ApiRequestResponseLoggingInterceptor` enregistre tous les appels à l'API. Cet intercepteur capture :
- Les informations de la requête (méthode, URI, paramètres)
- Les détails de la réponse (code HTTP, durée d'exécution)

### Système de cache
Le système de cache optimise la recherche de produits par ID avec les caractéristiques suivantes :

- **Implémentation** : `ConcurrentMapCacheManager` avec `@Cacheable`
- **Durée de rétention** : Les entrées en cache sont conservées jusqu'à leur éviction
- **Éviction automatique** : Tous les jours à **1h du matin**

### API des produits mockée
L'API des produits est actuellement **mockée** et ne fait pas de vrais appels externes.

- **Données** : Les produits sont stockés dans `/src/main/resources/mock/products.json`
- **Implémentation** : Les classes responsables de l'exposition de cette API se trouvent dans le package `/src/main/java/com/github/tomoorefr/api_catalog_pricing/mock/`

## Configuration

### Personnaliser l'heure d'éviction du cache

Vous pouvez modifier l'expression cron d'éviction dans `application.yml` :

```yaml
app:
  cache:
    products:
      eviction-cron: "0 0 */3 * * *"  # Exemple : toutes les 3 heures
```

### URLs des API externes

Les URLs des API externes sont définies dans `application.yml` :

```yaml
app:
  apis:
    mock-api-products:
      url: http://localhost:8080  # URL de l'API des produits
```

## Testing

### Collection Postman

Une collection Postman est disponible pour tester les endpoints de l'API : `/postman/api-catalog-pricing.postman_collection.json`
