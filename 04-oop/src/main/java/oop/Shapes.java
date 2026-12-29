package oop;

public class Shapes {

    public abstract static class Shape {

        public abstract double area();
    }

    public static class Circle extends Shape {

        private final double radius;

        public Circle(double radius) {
            this.radius = radius;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;
        }
    }

    public static class Rectangle extends Shape {

        private final double width;
        private final double height;

        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        @Override
        public double area() {
            return width * height;
        }
    }

    public static double totalArea(Shape[] shapes) {
        double total = 0;
        
        for (Shape shape : shapes) {
            total += shape.area();
        }

        return total;
    }
}
