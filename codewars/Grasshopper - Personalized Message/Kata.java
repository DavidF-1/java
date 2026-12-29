class Kata {
    static String greet(String name, String owner) {
        return owner.equals(name) ? "Hello boss" : "Hello guest";
    }
}
