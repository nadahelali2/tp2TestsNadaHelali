# Utilisation de l'intelligence artificielle – TP2

## 1. Problème rencontré

Lors de la réactivation de la dépendance du modèle BGE pour le Test 4, une erreur est apparue lors de l'exécution du Test 5 :

`Conflict: multiple embedding models have been found in the classpath. Please explicitly specify the one you wish to use.`

Cette erreur est due à la présence simultanée de deux modèles d'embeddings dans les dépendances Maven.

## 2. Raison de l'utilisation de l'IA

L'énoncé du TP propose de commenter la dépendance BGE pour éviter le conflit avec Easy RAG. Cependant, cette solution empêche l'exécution du Test 4 sans modifier à nouveau le fichier `pom.xml`.

L'objectif était donc de trouver une solution permettant de conserver toutes les dépendances actives et d'exécuter les Tests 4, 5 et 6 indépendamment, sans modifier la configuration Maven à chaque exécution.

## 3. Prompt utilisé

Transmission à ChatGPT du message d'erreur obtenu lors de l'exécution du Test 5 après la réactivation de la dépendance BGE.

## 4. Réponse de l'IA

ChatGPT a proposé de sélectionner explicitement le modèle d'embeddings :

```java
EmbeddingModel embeddingModel =
        new BgeSmallEnV15EmbeddingModel();
```

Puis de spécifier ce modèle dans les builders de `EmbeddingStoreIngestor` et `EmbeddingStoreContentRetriever` :

```java
.embeddingModel(embeddingModel)
```

Cette correction a été appliquée aux Tests 5 et 6. Les deux tests ont ensuite été exécutés avec succès, tout en conservant les dépendances nécessaires au Test 4.

## 5. Ce que j'ai appris

J'ai compris que la présence de plusieurs modèles d'embeddings peut empêcher LangChain4j de sélectionner automatiquement le modèle à utiliser. Il est possible de résoudre ce conflit en précisant explicitement le modèle lors de la configuration de l'indexation et de la recherche documentaire.