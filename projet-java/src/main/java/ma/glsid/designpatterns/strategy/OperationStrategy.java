package ma.glsid.designpatterns.strategy;

/**
 * Contrat commun de la famille de stratégies.
 * Le cours insiste sur une seule opération, que chaque algorithme encapsule
 * dans sa propre classe.
 */
@FunctionalInterface
public interface OperationStrategy {
    void perform();
}
