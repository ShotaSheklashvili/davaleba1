import java.util.ArrayList;
import java.util.List;

public class Blog {
    String article;
    List<Subscriber> subscribers = new ArrayList<>();

    public void addSubscriber(Subscriber s) {
        subscribers.add(s);
    }

    public void setArticle(String article) {
        this.article = article;
        notifySubscribers();
    }

    void notifySubscribers() {
        for (Subscriber s : subscribers) {
            s.update(article);
        }
    }
}
