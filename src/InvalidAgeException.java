public class InvalidAgeException extends Exception {
    public InvalidAgeException() {
        super("L'âge de l'animal ne peut pas être négatif!");
    }

    public InvalidAgeException(String message) {
        super(message);
    }

    public InvalidAgeException(String message, Throwable cause) {
        super(message, cause);
    }
}