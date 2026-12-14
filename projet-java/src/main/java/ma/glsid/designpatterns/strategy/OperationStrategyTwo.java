package ma.glsid.designpatterns.strategy;

/** Deuxième variante de l'opération, autonome et remplaçable. */
public final class OperationStrategyTwo implements OperationStrategy {
    @Override
    public void perform() {
        System.out.println("   [stratégie 2] exécution de son traitement particulier.");
    }
}
