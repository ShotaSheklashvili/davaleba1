public class Subscriber {
    String name;

    public Subscriber(String name) {
        this.name = name;
    }

    public void update(String article) {
        System.out.println(name + " notified about new article: " + article);
    }
}
