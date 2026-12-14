package ma.glsid.designpatterns.strategy;

import java.util.Objects;

/** Conserve les étapes fixes et délègue la partie variable à une stratégie. */
public final class OperationContext {
    private OperationStrategy strategy;

    public OperationContext() {
        this.strategy = new DefaultOperationStrategy();
    }

    public void setStrategy(OperationStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy, "La stratégie ne peut pas être null");
    }

    public void executeOperation() {
        System.out.println("Début de l'opération (étape commune).");
        strategy.perform();
        System.out.println("Fin de l'opération (étape commune).\n");
    }
}
