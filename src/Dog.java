public class Dog extends Animal {

    private String earShape;
    private String taiShape;

    public Dog() {
        super("Mutt", "Big", 50);
    }


    public Dog(String type, double weight) {
        this(type, weight, "Perky", "Curled");
    }

    public Dog(String type, double weight, String earShape, String taiShape) {
        super(type, weight < 15 ? "small" : (weight < 35 ? "medium" : "large"), weight);
        this.earShape = earShape;
        this.taiShape = taiShape;
    }

    @Override
    public String toString() {
        return "Dog{" +
                "earShape='" + earShape + '\'' +
                ", taiShape='" + taiShape + '\'' +
                "} " + super.toString();
    }

    @Override
    public void makesNoise() {
        if (type == "Wolf"){
            System.out.print( "Ow Woooooo! ");
        }
        bark();
        System.out.println();
    }

    @Override
    public void move(String speed) {
        super.move(speed);
        if (speed == "slow"){
            walk();
            wagTail();
        } else {
            run();
            bark();
        }
        System.out.println();

        //System.out.println("Dogs walk, run and wag their tail");
    }

    private void bark(){
        System.out.print("Woof!");
    }
    private void run(){
        System.out.print("Dog running ");
    }
    private void walk(){
        System.out.print("Dog Walking ");
    }
    private void wagTail(){
        System.out.print("Tail Wagging ");
    }
}