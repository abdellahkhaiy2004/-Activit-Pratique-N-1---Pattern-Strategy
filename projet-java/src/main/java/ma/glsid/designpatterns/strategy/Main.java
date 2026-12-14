package ma.glsid.designpatterns.strategy;

import java.util.Scanner;

/** Demonstration interactive de l'injection et du remplacement a l'execution. */
public final class Main {
    private Main() { }

    public static void main(String[] args) throws ReflectiveOperationException {
        OperationContext context = new OperationContext();
        StrategyRegistry registry = new StrategyRegistry();
        String packageName = OperationStrategy.class.getPackageName();

        System.out.println("Demonstration du pattern Strategy");
        System.out.println("Saisissez un nom de classe complet, Entree pour la strategie par defaut,");
        System.out.println("ou q pour quitter. Exemple :");
        System.out.println("  " + packageName + ".OperationStrategyOne");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("\nStrategie > ");
                String className = scanner.nextLine().trim();
                if (className.equalsIgnoreCase("q")) {
                    System.out.println("Fin de la demonstration.");
                    return;
                }
                if (className.isEmpty()) {
                    className = DefaultOperationStrategy.class.getName();
                }
                context.setStrategy(registry.get(className));
                context.executeOperation();
            }
        }
    }
}
