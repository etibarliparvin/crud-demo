package guru.springframework.cruddemo.test;

public final class Person {

    public static Person personInstance;

    private String name;

    private Person() {
    }

//    public static synchronized Person getInstance() {
//        if (personInstance == null)
//            personInstance = new Person();
//        return personInstance;
//    }

    public static Person getInstance() {
        // 10
        if (personInstance == null) {                    // First check (no locking)
            synchronized (Person.class) {
                if (personInstance == null) {            // Second check (with locking)
                    personInstance = new Person();
                }
            }
        }
        return personInstance;
    }

}
