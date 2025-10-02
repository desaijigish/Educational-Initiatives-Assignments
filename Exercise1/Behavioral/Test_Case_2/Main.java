package Exercise1.Behavioral.Test_Case_2;

public class Main {
    public static void main(String[] args) {
        NewsPublisher publisher = new NewsPublisher();

        User user1 = new User("Alice");
        User user2 = new User("Bob");

        publisher.subscribe(user1);
        publisher.subscribe(user2);

        publisher.publishNews("Java 21 Released!");
        publisher.unsubscribe(user2);
        publisher.publishNews("New Design Patterns Book Available!");
    }
}
