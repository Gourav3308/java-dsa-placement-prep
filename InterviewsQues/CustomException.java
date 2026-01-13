class MyException extends Exception {
    MyException(String msg) {
        super(msg);
    }
}  

class CustomException {
    public static void main(String[] args) throws Exception {
        int age = 15;
        if (age < 18)
            throw new MyException("Age must be 18+");
    }
}
