import java.util.Scanner;

class Circulo {
    int radio;

    Circulo(int radio) {
        this.radio = radio;
    }

    double calcularArea() {
        return Math.PI * radio * radio;
    }

    double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
}

class Rectangulo {
    int base, altura;

    Rectangulo(int base, int altura) {
        this.base = base;
        this.altura = altura;
    }

    double calcularArea() {
        return base * altura;
    }

    double calcularPerimetro() {
        return 2 * base + 2 * altura;
    }
}

class Cuadrado {
    int lado;

    Cuadrado(int lado) {
        this.lado = lado;
    }

    double calcularArea() {
        return lado * lado;
    }

    double calcularPerimetro() {
        return 4 * lado;
    }
}

class TrianguloRectangulo {
    int base, altura;

    TrianguloRectangulo(int base, int altura) {
        this.base = base;
        this.altura = altura;
    }

    double calcularArea() {
        return (base * altura) / 2.0;
    }

    double calcularHipotenusa() {
        return Math.sqrt(base * base + altura * altura);
    }

    double calcularPerimetro() {
        return base + altura + calcularHipotenusa();
    }

    void determinarTipoTriangulo() {
        double hip = calcularHipotenusa();
        if (base == altura && base == hip)
            System.out.println("Tipo: triangulo equilatero");
        else if (base != altura && base != hip && altura != hip)
            System.out.println("Tipo: triangulo escaleno");
        else
            System.out.println("Tipo: triangulo isosceles");
    }
}

public class PruebaFiguras {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // circulo
        System.out.println("=== CIRCULO ===");
        System.out.print("Ingrese el radio: ");
        int radio = entrada.nextInt();
        Circulo c = new Circulo(radio);
        System.out.println("Area      = " + c.calcularArea());
        System.out.println("Perimetro = " + c.calcularPerimetro());

        // rectangulo
        System.out.println("\n=== RECTANGULO ===");
        System.out.print("Ingrese la base: ");
        int base = entrada.nextInt();
        System.out.print("Ingrese la altura: ");
        int altura = entrada.nextInt();
        Rectangulo r = new Rectangulo(base, altura);
        System.out.println("Area      = " + r.calcularArea());
        System.out.println("Perimetro = " + r.calcularPerimetro());

        // cuadrado
        System.out.println("\n=== CUADRADO ===");
        System.out.print("Ingrese el lado: ");
        int lado = entrada.nextInt();
        Cuadrado cu = new Cuadrado(lado);
        System.out.println("Area      = " + cu.calcularArea());
        System.out.println("Perimetro = " + cu.calcularPerimetro());

        // triang rec
        System.out.println("\n=== TRIANGULO RECTANGULO ===");
        System.out.print("Ingrese la base: ");
        int baseT = entrada.nextInt();
        System.out.print("Ingrese la altura: ");
        int alturaT = entrada.nextInt();
        TrianguloRectangulo t = new TrianguloRectangulo(baseT, alturaT);
        System.out.println("Area       = " + t.calcularArea());
        System.out.println("Hipotenusa = " + t.calcularHipotenusa());
        System.out.println("Perimetro  = " + t.calcularPerimetro());
        t.determinarTipoTriangulo();

        entrada.close();
    }
}
