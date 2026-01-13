class Example {
    static {
        System.out.println("Static block runs before main()");
    }

    Example() {
        System.out.println("Constructor runs when object is created");
    }
}

class staticRunBeforeMain{

    public static void main(String[] args) {
        System.out.println("Inside main()");
        Example e1 = new Example();
        Example e2 = new Example();
    }
}
