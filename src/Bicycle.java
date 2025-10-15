public class Bicycle extends Vehicle {
    private int unknownAttribute;

    public Bicycle() {
        super();
    }

    public Bicycle(String name, int unknownAttribute) {
        super(name);
        this.unknownAttribute = unknownAttribute;
    }

    public int getUnknownAttribute() {
        return unknownAttribute;
    }

    public void setUnknownAttribute(int unknownAttribute) {
        this.unknownAttribute = unknownAttribute;
    }
}
