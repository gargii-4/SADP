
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

interface AbstractFactory {
    Shape getShape(String shape);
}

class ShapeFactory implements AbstractFactory {
    public Shape getShape(String shape) {
        if (shape.equalsIgnoreCase("CIRCLE"))
            return new Circle();

        if (shape.equalsIgnoreCase("RECTANGLE"))
            return new Rectangle();

        return null;
    }
}

class FactoryProducer {
    public static AbstractFactory getFactory() {
        return new ShapeFactory();
    }
}

public class Abstract {
    public static void main(String[] args) {
        AbstractFactory factory = FactoryProducer.getFactory();

        Shape s1 = factory.getShape("CIRCLE");
        s1.draw();

        Shape s2 = factory.getShape("RECTANGLE");
        s2.draw();
    }
}
