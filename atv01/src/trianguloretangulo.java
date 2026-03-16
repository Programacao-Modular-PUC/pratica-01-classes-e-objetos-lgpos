public class trianguloretangulo {
    double c1;
    double c2;
    double hipotenusa;

    public trianguloretangulo(double c1, double c2) {
        this.c1 = c1;
        this.c2 = c2;
        this.hipotenusa = calculahipotenusa();
    }

    public double calculahipotenusa() {
        hipotenusa = Math.sqrt((c1 * c1) + (c2 * c2));
        return hipotenusa;
    }

    public double CalculaArea() {
        double area = (c1 * c2) / 2;
        return area;
    }
    




}
