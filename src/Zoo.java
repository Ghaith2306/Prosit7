public class Zoo {
    Animal[] animals;
    String name;
    String city;
    int nbrCages;
    private int animalCount;

    public Zoo() {
        this.animals = new Animal[3]; // Capacité réduite à 3
        this.animalCount = 0;
    }

    public Zoo(String name, String city, int nbrCages) {
        this.name = name;
        this.city = city;
        this.nbrCages = nbrCages;
        this.animals = new Animal[3]; // Capacité réduite à 3
        this.animalCount = 0;
    }

    // Méthode avec gestion d'exception
    public void addAnimal(Animal animal) throws ZooFullException {
        // Vérification capacité
        if (animalCount >= animals.length) {
            throw new ZooFullException();
        }

        // Vérification unicité
        if (isAnimalInZoo(animal)) {
            System.out.println("Erreur : L'animal " + animal.name + " existe déjà dans le zoo!");
            return;
        }

        // Ajouter l'animal
        animals[animalCount] = animal;
        animalCount++;
        System.out.println("✓ Animal " + animal.name + " ajouté avec succès!");
    }

    private boolean isAnimalInZoo(Animal animal) {
        return searchAnimal(animal) != -1;
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].name.equals(animal.name) &&
                    animals[i].family.equals(animal.family)) {
                return i;
            }
        }
        return -1;
    }

    public void displayAnimals() {
        System.out.println("\n=== Animaux du zoo " + name + " ===");
        if (animalCount == 0) {
            System.out.println("Aucun animal dans le zoo.");
            return;
        }

        for (int i = 0; i < animalCount; i++) {
            System.out.println((i + 1) + ". " + animals[i]);
        }
        System.out.println("Total: " + animalCount + "/" + animals.length + " animaux");
    }

    public int getAnimalCount() {
        return animalCount;
    }

    public int getMaxCapacity() {
        return animals.length;
    }
}