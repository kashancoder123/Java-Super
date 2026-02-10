// Superclass
class Superclass {
    int number = 56;
}

// Subclass
class Subclass extends Superclass {
    int number = 96; // shadows superclass variable

    void printNumber() {
        System.out.println(number); // prints 96
        System.out.println(super.number); // prints 56
    }
}

// Main class
class Main {
    public static void main(String[] args) {
        Subclass sub = new Subclass();
        sub.printNumber();
    }
}
