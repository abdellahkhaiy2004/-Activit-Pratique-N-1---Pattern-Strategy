package ma.glsid.designpatterns.strategy;

/** Première variante de l'opération, autonome et remplaçable. */
public final class OperationStrategyOne implements OperationStrategy {
    @Override
    public void perform() {
        System.out.println("   [stratégie 1] préparation spécifique.");
        System.out.println("   [stratégie 1] traitement selon la première méthode.");
    }
}
