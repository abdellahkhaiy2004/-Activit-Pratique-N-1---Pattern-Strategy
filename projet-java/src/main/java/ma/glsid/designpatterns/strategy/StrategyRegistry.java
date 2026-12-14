package ma.glsid.designpatterns.strategy;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/** Charge les classes demandées et réutilise une instance par nom de classe. */
public final class StrategyRegistry {
    private final Map<String, OperationStrategy> cache = new HashMap<>();

    public OperationStrategy get(String className)
            throws ReflectiveOperationException {
        OperationStrategy cached = cache.get(className);
        if (cached != null) {
            System.out.println("Instance réutilisée depuis le cache : " + className);
            return cached;
        }

        Class<?> loadedClass = Class.forName(className);
        if (!OperationStrategy.class.isAssignableFrom(loadedClass)) {
            throw new IllegalArgumentException(
                    "La classe doit implémenter " + OperationStrategy.class.getSimpleName());
        }

        try {
            OperationStrategy strategy = (OperationStrategy) loadedClass
                    .getDeclaredConstructor()
                    .newInstance();
            cache.put(className, strategy);
            System.out.println("Nouvelle instance créée et mise en cache : " + className);
            return strategy;
        } catch (InvocationTargetException exception) {
            Throwable cause = exception.getCause();
            if (cause instanceof RuntimeException runtimeException) {
                throw runtimeException;
            }
            throw exception;
        }
    }
}
