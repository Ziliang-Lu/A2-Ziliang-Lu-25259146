/*
 * Part 1: the details that every person in the park has in common.
 *
 * A member of staff and a visitor are both people, so the identifier, the
 * name and the age live here, together with the getters, equals(), hashCode()
 * and the part of toString() that both kinds of person share.
 *
 * The class is abstract because the park never holds a person who is neither
 * staff nor a visitor: every real object must be one of the two subclasses.
 */
public abstract class Person {

    // The youngest age the park accepts.
    public static final int MINIMUM_AGE = 1;

    // The oldest age the park accepts.
    public static final int MAXIMUM_AGE = 120;

    // The identifier of this person: digits only, for example "1001".
    private final String identifier;

    // The name of this person: trimmed, never empty.
    private final String name;

    // The age of this person: between MINIMUM_AGE and MAXIMUM_AGE.
    private final int age;

    // The gender of this person, for example "Female" or "Male".
    private final String gender;

    // Creates a person whose gender is not recorded.
    protected Person(String identifier, String name, int age) {
        this(identifier, name, age, "Not specified");
    }

    // Creates a person after checking the identifier, the name, the age and
    // the gender.
    // Throws InvalidPersonException when one of the values cannot be used.
    protected Person(String identifier, String name, int age, String gender) {
        this.identifier = requireIdentifier(identifier);
        this.name = requireName(name);
        this.age = requireAge(age);
        this.gender = requireGender(gender);
    }

    // Tells whether a piece of text can be used as an identifier.
    // The rule is "digits only": null, empty text and any letter are rejected.
    // This is a class method because the answer does not depend on an object.
    public static boolean isValidIdentifier(String text) {
        if (text == null || text.length() == 0) {
            return false;
        }

        for (int index = 0; index < text.length(); index++) {
            char character = text.charAt(index);
            if (character < '0' || character > '9') {
                return false;
            }
        }
        return true;
    }

    // Returns the identifier after checking that it is made of digits only.
    // Throws InvalidPersonException when the text is not a number.
    private static String requireIdentifier(String identifier) {
        if (!isValidIdentifier(identifier)) {
            throw new InvalidPersonException("identifier",
                "An identifier must contain digits only, but was: " + identifier);
        }
        return identifier;
    }

    // Trims the name and rejects an empty one.
    // Throws InvalidPersonException when the name is null or blank.
    private static String requireName(String name) {
        if (name == null || name.trim().length() == 0) {
            throw new InvalidPersonException("name", "A name must not be empty.");
        }
        return name.trim();
    }

    // Checks that the age is inside the range the park accepts.
    // Throws InvalidPersonException when the age is out of range.
    private static int requireAge(int age) {
        if (age < MINIMUM_AGE || age > MAXIMUM_AGE) {
            throw new InvalidPersonException("age",
                "Age must be between " + MINIMUM_AGE + " and " + MAXIMUM_AGE
                + ", but was: " + age);
        }
        return age;
    }

    // Checks that the gender is recorded and not blank.
    private static String requireGender(String gender) {
        if (gender == null || gender.trim().length() == 0) {
            throw new InvalidPersonException("gender",
                "A gender must not be empty.");
        }
        return gender.trim();
    }

    // Returns the identifier of this person.
    public String getIdentifier() {
        return identifier;
    }

    // Returns the name of this person.
    public String getName() {
        return name;
    }

    // Returns the age of this person.
    public int getAge() {
        return age;
    }

    // Returns the gender of this person.
    public String getGender() {
        return gender;
    }

    // Returns the kind of person this object is: "Staff" or "Visitor".
    // Every subclass must answer this question in its own way.
    public abstract String getRole();

    // Builds the part of the description that every person shares.
    // Subclasses call this method from their own toString() so the shared
    // fields are formatted in one place only.
    protected String buildSharedDetails() {
        return "Identifier " + identifier + " | " + name + " | age " + age
            + " | " + gender;
    }

    // Compares two people by their identifier.
    // Only objects of the same class can be equal: a staff member and a
    // visitor who happen to share an identifier are still different people.
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Person otherPerson = (Person) other;
        return identifier.equals(otherPerson.identifier);
    }

    // Returns a hash code that agrees with equals().
    @Override
    public int hashCode() {
        return identifier.hashCode();
    }

    // Returns the shared details of this person.
    @Override
    public String toString() {
        return buildSharedDetails();
    }

    // Tests the identifier rule, the rejected values and upcasting.
    // The test lives in Person because Person is the first class checked.
    public static void test() {
        TestSupport.check("Person.isValidIdentifier(\"1001\") is true",
            isValidIdentifier("1001"));
        TestSupport.check("Person.isValidIdentifier(\"\") is false",
            !isValidIdentifier(""));
        TestSupport.check("Person.isValidIdentifier(\"10A1\") is false",
            !isValidIdentifier("10A1"));
        TestSupport.check("Person.isValidIdentifier(null) is false",
            !isValidIdentifier(null));

        String ageFieldName = null;
        try {
            new Visitor("9001", "Too Old", 130);
        } catch (InvalidPersonException exception) {
            ageFieldName = exception.getFieldName();
        }
        TestSupport.check("age 130 is rejected with field \"age\"",
            "age".equals(ageFieldName));

        String nameFieldName = null;
        try {
            new Staff("9002", "   ", 30);
        } catch (InvalidPersonException exception) {
            nameFieldName = exception.getFieldName();
        }
        TestSupport.check("a blank name is rejected with field \"name\"",
            "name".equals(nameFieldName));

        Person visitorPerson =
            new Visitor("1005", "Grace Hall", 28, "Day Pass", 170);
        TestSupport.check("a Person variable holds a Visitor",
            visitorPerson instanceof Visitor);
        TestSupport.check("getRole() returns \"Visitor\"",
            "Visitor".equals(visitorPerson.getRole()));
        TestSupport.check("toString() uses the Visitor version",
            visitorPerson.toString().contains("Day Pass"));

        Person staffPerson =
            new Staff("2003", "Liam Stone", 45, "Show Operator", 29.0);
        TestSupport.check("getRole() returns \"Staff\"",
            "Staff".equals(staffPerson.getRole()));
        TestSupport.check("the same variable type holds a Staff",
            staffPerson instanceof Staff);

        Visitor gendered =
            new Visitor("1006", "Gendered Guest", 30, "Female");
        TestSupport.check("gender is recorded",
            "Female".equals(gendered.getGender()));
    }
}
