package Exercise1.Behavioral.Test_Case_2;

import java.util.ArrayList;
import java.util.List;

public class NewsPublisher implements NewsAgency {
    private List<Subscriber> subscribers = new ArrayList<>();
    private String latestNews;

    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    public void notifySubscribers() {
        for (Subscriber s : subscribers) {
            s.update(latestNews);
        }
    }

    public void publishNews(String news) {
        this.latestNews = news;
        System.out.println("News Published: " + news);
        notifySubscribers();
    }
}
