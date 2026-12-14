package ma.glsid.designpatterns.strategy;

/** Charge la classe demandee et cree une instance de strategie. */
public final class StrategyRegistry {

    public OperationStrategy get(String className) throws ReflectiveOperationException {
        Class<?> loadedClass = Class.forName(className);
        if (!OperationStrategy.class.isAssignableFrom(loadedClass)) {
            throw new IllegalArgumentException(
                    "La classe doit implementer " + OperationStrategy.class.getSimpleName());
        }
        return (OperationStrategy) loadedClass.getDeclaredConstructor().newInstance();
    }
}
