package Test;

public class movie {
    private String name;
    private int id  ;
    private String actor;
    private double price;

    public movie() {
    }
    public movie(String name, int id, String actor, double price) {
        this.name = name;
        this.id = id;
        this.actor = actor;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getActor() {
        return actor;
    }

    public void setActor(String actor) {
        this.actor = actor;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
