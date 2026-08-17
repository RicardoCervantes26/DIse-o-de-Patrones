
public class Triangulo extends Forma {
    private double Base;
    private double alto;

    public Triangulo(double base, double alto) {
        Base = base;
        this.alto = alto;
    }

    @Override
    public double calcularArea() {
        return (this.Base * this.alto)/2;
    }
}