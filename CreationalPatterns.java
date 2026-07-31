//Factory Pattern

interface Shape {
    void draw();
}

class Circle implements Shape {
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

class Rectangle implements Shape {
    public void draw() {
        System.out.println("Drawing Rectangle");
    }
}

class ShapeFactory {
    public Shape getShape(String type) {
        if (type.equalsIgnoreCase("circle"))
            return new Circle();

        if (type.equalsIgnoreCase("rectangle"))
            return new Rectangle();

        return null;
    }
}
// You can have only one factory and create all the products here according to the "type" parameter
// Or you can create different factories for creating different products, such as CircleFactory, RectangleFactory
// The choice is up to you! I used Anindya sir's technique here to demonstrate Factory Pattern

public class FactoryDemo {

    public static void main(String[] args) {

        ShapeFactory factory = new ShapeFactory();

        Shape s1 = factory.getShape("circle");
        s1.draw();

        Shape s2 = factory.getShape("rectangle");
        s2.draw();
    }
}

//Abstract Factory Pattern

interface Button {
    void paint();
}

interface Checkbox {
    void check();
}


class WindowsButton implements Button {
    public void paint() {
        System.out.println("Windows Button");
    }
}

class MacButton implements Button {
    public void paint() {
        System.out.println("Mac Button");
    }
}

class WindowsCheckbox implements Checkbox {
    public void check() {
        System.out.println("Windows Checkbox");
    }
}

class MacCheckbox implements Checkbox {
    public void check() {
        System.out.println("Mac Checkbox");
    }
}

// Abstract Factory
interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
}

// Concrete Factories
class WindowsFactory implements GUIFactory {

    public Button createButton() {
        return new WindowsButton();
    }

    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
}

class MacFactory implements GUIFactory {

    public Button createButton() {
        return new MacButton();
    }

    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}

public class AbstractFactoryDemo {

    public static void main(String[] args) {

        GUIFactory factory = new WindowsFactory();

        Button b = factory.createButton();
        Checkbox c = factory.createCheckbox();

        b.paint();
        c.check();
    }
}

//Singleton Pattern

class Singleton {

    private static Singleton instance;

    private Singleton() {
    }

    public static Singleton getInstance() {

        if (instance == null) {
            instance = new Singleton();
        }

        return instance;
    }

    public void show() {
        System.out.println("Singleton Object");
    }
}

public class SingletonDemo {

    public static void main(String[] args) {

        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        s1.show();

        if (s1 == s2)
            System.out.println("Same Object");
    }
}

//Builder Pattern - Complex object creation step by step.
//Object may have optional parameters (like roof of house)

class House {
    private String foundation;
    private String walls;
    private String roof;

    public void setFoundation(String foundation) {
        this.foundation = foundation;
    }

    public void setWalls(String walls) {
        this.walls = walls;
    }

    public void setRoof(String roof) {
        this.roof = roof;
    }

    public void show() {
        System.out.println("Foundation: " + foundation);
        System.out.println("Walls: " + walls);
        System.out.println("Roof: " + roof);
    }
}

interface HouseBuilder {

    void buildFoundation();

    void buildWalls();

    void buildRoof();

    House getHouse();
}

class ConcreteHouseBuilder implements HouseBuilder {

    private House house = new House();

    public void buildFoundation() {
        house.setFoundation("Concrete Foundation");
    }

    public void buildWalls() {
        house.setWalls("Brick Walls");
    }

    public void buildRoof() {
        house.setRoof("Concrete Roof");
    }

    public House getHouse() {
        return house;
    }
}

class Director {

    private HouseBuilder builder;

    public Director(HouseBuilder builder) {
        this.builder = builder;
    }

    public House constructHouse() {

        builder.buildFoundation();
        builder.buildWalls();
        builder.buildRoof();

        return builder.getHouse();
    }
}

public class BuilderDemo {

    public static void main(String[] args) {

        HouseBuilder builder = new ConcreteHouseBuilder();
        
        Director director = new Director(builder);

        House house = director.constructHouse();

        house.show();
    }
}
