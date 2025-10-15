public class Car extends Vehicle {
    private String model;

    public Car() {
        super();
        this.model = "";
    }

    public Car(int x, int y) {
        super(x, y);
        this.name = "";
        this.model = "";
        this.x = x;
        this.y = y;
    }

    public Car(String name, String model) {
        super(name);
        this.model = model;
    }

    public String getModel() {
        return this.model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
