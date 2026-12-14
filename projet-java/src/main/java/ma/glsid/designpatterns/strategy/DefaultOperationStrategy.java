package ma.glsid.designpatterns.strategy;

/** Stratégie utilisée tant que le client n'en a pas choisi une autre. */
public final class DefaultOperationStrategy implements OperationStrategy {
    @Override
    public void perform() {
        System.out.println("   [stratégie par défaut] opération standard exécutée.");
    }
}
