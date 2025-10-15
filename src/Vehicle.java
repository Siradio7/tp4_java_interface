public abstract class Vehicle implements Movable {
    protected String name;
    protected int vx;
    protected int vy;
    protected int x;
    protected int y;

    public Vehicle() {
        this.vx = 0;
        this.vy = 0;
        this.x = 0;
        this.y = 0;
        this.name = "";
    }

    public Vehicle(int x, int y) {
        this();
        this.x = x;
        this.y = y;
    }

    public Vehicle(String name) {
        this();
        this.name = name;
    }

    @Override
    public void move(int deltaX, int deltaY) {
        System.out.println("Move de " + this.name + " vers --> " + deltaX + ", " + deltaY);
    }

    @Override
    public void stop() {
        System.out.println("Stop de " + this.name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getVx() {
        return vx;
    }

    public void setVx(int vx) {
        this.vx = vx;
    }

    public int getVy() {
        return vy;
    }

    public void setVy(int vy) {
        this.vy = vy;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
