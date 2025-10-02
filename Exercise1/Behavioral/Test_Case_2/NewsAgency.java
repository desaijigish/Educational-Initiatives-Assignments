package Exercise1.Behavioral.Test_Case_2;

public interface NewsAgency {
    void subscribe(Subscriber subscriber);

    void unsubscribe(Subscriber subscriber);

    void notifySubscribers();
}
