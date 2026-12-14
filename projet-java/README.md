# Démonstration du pattern Strategy

Petit projet Java en ligne de commande qui reprend la démonstration du cours : plusieurs variantes d'une opération sont encapsulées derrière une interface commune, puis le contexte peut changer de variante pendant l'exécution.

## Prérequis

- JDK 21
- Maven 3.9 ou une version compatible

## Compilation et lancement

Depuis la racine du projet :

```powershell
mvn clean package
java -cp target/classes ma.glsid.designpatterns.strategy.Main
```

Saisir un nom de classe complet, par exemple `ma.glsid.designpatterns.strategy.OperationStrategyOne`. Une ligne vide sélectionne la stratégie par défaut et `q` termine le programme. En répétant le même nom, le programme réutilise l'instance mémorisée.

## Organisation

- `OperationStrategy` : interface à une seule méthode.
- `OperationStrategyOne`, `OperationStrategyTwo`, `OperationStrategyThree` : stratégies concrètes.
- `DefaultOperationStrategy` : comportement par défaut du contexte.
- `OperationContext` : conserve les étapes communes et délègue l'étape variable.
- `StrategyRegistry` : charge une classe par réflexion et met en cache une instance par nom.
- `Main` : permet de choisir une stratégie au clavier et de la remplacer à l'exécution.

Le cache est une optimisation de la démonstration, ajoutée à la fin du cours; il ne constitue pas le pattern Strategy lui-même.
