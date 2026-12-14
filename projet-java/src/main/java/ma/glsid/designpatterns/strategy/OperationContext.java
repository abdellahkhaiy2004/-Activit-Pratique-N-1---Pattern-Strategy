package ma.glsid.designpatterns.strategy;

/** Conserve les etapes fixes et delegue la partie variable a une strategie. */
public final class OperationContext {
    private final OperationStrategy strategy = new DefaultOperationStrategy();

    public void executeOperation() {
        System.out.println("Debut de l'operation (etape commune).");
        strategy.perform();
        System.out.println("Fin de l'operation (etape commune).\n");
    }
}
