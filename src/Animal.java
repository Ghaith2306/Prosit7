public class Animal {
    String family;
    String name;
    int age;
    boolean isMammal;

    public Animal() {
    }

    // Constructeur avec vérification d'âge
    public Animal(String family, String name, int age, boolean isMammal) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Âge négatif interdit: " + age);
        }

        this.family = family;
        this.name = name;
        this.age = age;
        this.isMammal = isMammal;
    }

    // Setter avec validation
    public void setAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Âge ne peut pas être négatif: " + age);
        }
        this.age = age;
    }

    @Override
    public String toString() {
        String mammal = isMammal ? "Oui" : "Non";
        return "Animal [Nom: " + name + ", Famille: " + family +
                ", Âge: " + age + " ans, Mammifère: " + mammal + "]";
    }
}