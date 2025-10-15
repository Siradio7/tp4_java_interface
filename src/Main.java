public class Main {
    public static void main(String[] args) {
        Movable myCar = new Car("Toyota", "Corolla");
        Movable myBicycle = new Bicycle("Giant", 21);

        myCar.move(10, 10);
        myBicycle.move(3, -3);

        myCar.stop();
        myBicycle.stop();
    }
}
