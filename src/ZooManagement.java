public class ZooManagement {
    public static void main(String[] args) {
        Zoo myZoo = new Zoo("Zoo National", "Tunis", 3);

        System.out.println("=== Test complet avec toutes les exceptions ===");
        System.out.println("Capacité maximale: " + myZoo.getMaxCapacity() + " animaux");

        try {
            // Test 1: Animaux valides
            Animal lion = new Animal("Félins", "Lion", 5, true);
            Animal tiger = new Animal("Félins", "Tigre", 4, true);
            Animal elephant = new Animal("Éléphantidés", "Éléphant", 10, true);

            myZoo.addAnimal(lion);
            System.out.println("Nombre d'animaux: " + myZoo.getAnimalCount());

            myZoo.addAnimal(tiger);
            System.out.println("Nombre d'animaux: " + myZoo.getAnimalCount());

            myZoo.addAnimal(elephant);
            System.out.println("Nombre d'animaux: " + myZoo.getAnimalCount());

            // Test 2: Animal avec âge négatif
            System.out.println("\n--- Test âge négatif ---");
            Animal invalidAnimal = new Animal("Test", "AnimalInvalide", -3, true);
            myZoo.addAnimal(invalidAnimal);

        } catch (ZooFullException e) {
            System.out.println("❌ Exception ZooFull: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("❌ Exception InvalidAge: " + e.getMessage());
        } finally {
            System.out.println("Bloc finally exécuté");
        }

        // Test séparé pour mieux gérer les exceptions
        try {
            System.out.println("\n--- Test supplémentaire ---");
            Animal giraffe = new Animal("Giraffidés", "Girafe", 7, true);
            myZoo.addAnimal(giraffe);
        } catch (Exception e) {
            System.out.println("Exception attrapée: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        }

        // Test modification d'âge
        try {
            System.out.println("\n--- Test modification d'âge ---");
            Animal testAnimal = new Animal("Test", "TestAnimal", 2, true);
            testAnimal.setAge(-5); // Va lancer une exception
        } catch (InvalidAgeException e) {
            System.out.println("❌ Exception modification âge: " + e.getMessage());
        }

        // Affichage final
        System.out.println("\n=== Situation finale ===");
        myZoo.displayAnimals();
        System.out.println("Programme terminé avec gestion d'exceptions.");
    }
}