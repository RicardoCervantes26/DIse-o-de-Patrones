
public class Main {
    public static void main(String[] args) {
        CalculadorArea calculador = new CalculadorArea();

        Forma miRectangulo = new Rectangulo(5.0, 4.0);
        Forma miCirculo = new Circulo(3.0);
        Forma miTriangulo = new Triangulo(4 , 5) ;

        System.out.println("Área del rectángulo: " + calculador.calcular(miRectangulo));
        System.out.println("Área del círculo: " + calculador.calcular(miCirculo));
        System.out.println("Area del triangulo: " + calculador.calcular(miTriangulo));
    }
}