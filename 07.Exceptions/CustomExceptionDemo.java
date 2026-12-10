// A user-defined (custom) checked exception
class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

class VoterRegistration {
    // throws declares that this method may raise InvalidAgeException
    static void register(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age " + age + " is not eligible. Minimum age is 18.");
        }
        System.out.println("Registered successfully (age " + age + ").");
    }
}

public class CustomExceptionDemo {
    public static void main(String[] args) {
        try {
            VoterRegistration.register(16);
        } catch (InvalidAgeException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        try {
            VoterRegistration.register(20);
        } catch (InvalidAgeException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
