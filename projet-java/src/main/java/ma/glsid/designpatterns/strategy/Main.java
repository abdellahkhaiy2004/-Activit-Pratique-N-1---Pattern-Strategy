package ma.glsid.designpatterns.strategy;

import java.util.Scanner;

/** Démonstration interactive de l'injection et du remplacement à l'exécution. */
public final class Main {
    private Main() { }

    public static void main(String[] args) {
        OperationContext context = new OperationContext();
        StrategyRegistry registry = new StrategyRegistry();
        String packageName = OperationStrategy.class.getPackageName();

        System.out.println("Démonstration du pattern Strategy");
        System.out.println("Saisissez un nom de classe complet, Entrée pour la stratégie par défaut,");
        System.out.println("ou q pour quitter. Exemples :");
        System.out.println("  " + packageName + ".OperationStrategyOne");
        System.out.println("  " + packageName + ".OperationStrategyTwo");
        System.out.println("  " + packageName + ".OperationStrategyThree");

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("\nStratégie > ");
                String className = scanner.nextLine().trim();
                if (className.equalsIgnoreCase("q")) {
                    System.out.println("Fin de la démonstration.");
                    return;
                }
                if (className.isEmpty()) {
                    className = DefaultOperationStrategy.class.getName();
                }

                try {
                    context.setStrategy(registry.get(className));
                    context.executeOperation();
                } catch (ClassNotFoundException exception) {
                    System.out.println("Classe introuvable : " + className);
                } catch (IllegalArgumentException exception) {
                    System.out.println("Choix invalide : " + exception.getMessage());
                } catch (ReflectiveOperationException exception) {
                    System.out.println("Impossible de créer la stratégie : " + exception.getMessage());
                }
            }
        }
    }
}
