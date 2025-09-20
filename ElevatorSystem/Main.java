public class Main {
    public static void main(String[] args) {
        Building b = new Building(3);
        b.handleRequest(new Request(5));
        b.handleRequest(new Request(2));
        b.handleRequest(new Request(8));
        b.handleRequest(new Request(1));
    }
}
