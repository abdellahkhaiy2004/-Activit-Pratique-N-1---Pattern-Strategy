package ma.glsid.designpatterns.strategy;

/** Troisième variante de l'opération, autonome et remplaçable. */
public final class OperationStrategyThree implements OperationStrategy {
    @Override
    public void perform() {
        System.out.println("   [stratégie 3] étape spécifique A.");
        System.out.println("   [stratégie 3] étape spécifique B.");
    }
}
