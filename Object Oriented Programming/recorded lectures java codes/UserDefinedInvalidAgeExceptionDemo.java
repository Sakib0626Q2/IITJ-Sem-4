class UserDefinedInvalidAgeException extends Exception {

    UserDefinedInvalidAgeException(String message) {
        super(message);
    }
}

class Voting {

    static void checkAge(int age) throws UserDefinedInvalidAgeException {

        if (age < 18)
            throw new UserDefinedInvalidAgeException("Not eligible for voting");
        else
            System.out.println("Eligible for voting");
    }

    public static void main(String args[]) {

        try {
            checkAge(16);
        }
        catch (UserDefinedInvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}