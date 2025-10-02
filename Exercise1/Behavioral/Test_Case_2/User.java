package Exercise1.Behavioral.Test_Case_2;

public class User implements Subscriber {
    private String name;

    public User(String name) {
        this.name = name;
    }

    public void update(String news) {
        System.out.println(name + " received news: " + news);
    }
}
