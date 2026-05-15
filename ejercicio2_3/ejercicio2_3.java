import java.util.Scanner;

class Automovil {

    enum TipoCombustible {
        GASOLINA, BIOETANOL, DIESEL, BIODIESEL, GAS_NATURAL
    }

    enum TipoAuto {
        CIUDAD, SUBCOMPACTO, COMPACTO, FAMILIAR, EJECUTIVO, SUV
    }

    enum TipoColor {
        BLANCO, NEGRO, ROJO, NARANJA, AMARILLO, VERDE, AZUL, VIOLETA
    }

    private String marca;
    private int modelo;
    private double motor;
    private TipoCombustible combustible;
    private TipoAuto tipo;
    private int numeroPuertas;
    private int cantidadAsientos;
    private int velocidadMaxima;
    private TipoColor color;
    private int velocidadActual = 0;

    public Automovil(String marca, int modelo, double motor, TipoCombustible combustible,
            TipoAuto tipo, int numeroPuertas, int cantidadAsientos,
            int velocidadMaxima, TipoColor color) {
        this.marca = marca;
        this.modelo = modelo;
        this.motor = motor;
        this.combustible = combustible;
        this.tipo = tipo;
        this.numeroPuertas = numeroPuertas;
        this.cantidadAsientos = cantidadAsientos;
        this.velocidadMaxima = velocidadMaxima;
        this.color = color;
    }

    public void setVelocidadActual(int velocidadActual) {
        this.velocidadActual = velocidadActual;
    }

    public void acelerar(int incremento) {
        if (velocidadActual + incremento > velocidadMaxima) {
            System.out.println("No se puede acelerar mas allá de la velocidad maxima (" + velocidadMaxima + " km/h).");
        } else {
            velocidadActual += incremento;
        }
        System.out.println("Velocidad actual: " + velocidadActual + " km/h");
    }

    public void desacelerar(int decremento) {
        if (velocidadActual - decremento < 0) {
            System.out.println("No es posible desacelerar a una velocidad negativa.");
        } else {
            velocidadActual -= decremento;
        }
        System.out.println("Velocidad actual: " + velocidadActual + " km/h");
    }

    public void frenar() {
        velocidadActual = 0;
        System.out.println("Velocidad actual (frenado): " + velocidadActual + " km/h");
    }

    public void mostrarAtributos() {
        System.out.println("\n--- Datos del Automovil Registrado ---");
        System.out.println("Marca: " + marca + " | Modelo: " + modelo);
        System.out.println("Motor: " + motor + " L | Combustible: " + combustible);
        System.out.println("Tipo: " + tipo + " | Puertas: " + numeroPuertas);
        System.out.println("Asientos: " + cantidadAsientos + " | Color: " + color);
        System.out.println("Velocidad Maxima: " + velocidadMaxima + " km/h");
        System.out.println("--------------------------------------");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== REGISTRO DE VEHICULO ===");

        System.out.print("Marca: ");
        String marca = sc.nextLine();

        System.out.print("Modelo (año): ");
        int modelo = sc.nextInt();

        System.out.print("Cilindrada del motor (litros, ej: 2.0): ");
        double motor = sc.nextDouble();

        System.out.println("Seleccione combustible: 1-GASOLINA, 2-BIOETANOL, 3-DIESEL, 4-BIODIESEL, 5-GAS NATURAL");
        int opComb = sc.nextInt();
        TipoCombustible comb = TipoCombustible.values()[Math.max(0, Math.min(opComb - 1, 4))];

        System.out.println("Seleccione tipo: 1-CIUDAD, 2-SUBCOMPACTO, 3-COMPACTO, 4-FAMILIAR, 5-EJECUTIVO, 6-SUV");
        int opTipo = sc.nextInt();
        TipoAuto tAuto = TipoAuto.values()[Math.max(0, Math.min(opTipo - 1, 5))];

        System.out.print("Numero de puertas: ");
        int puertas = sc.nextInt();

        System.out.print("Cantidad de asientos: ");
        int asientos = sc.nextInt();

        System.out.print("Velocidad maxima (km/h): ");
        int vMax = sc.nextInt();

        System.out.println(
                "Seleccione color: 1-BLANCO, 2-NEGRO, 3-ROJO, 4-NARANJA, 5-AMARILLO, 6-VERDE, 7-AZUL, 8-VIOLETA");
        int opCol = sc.nextInt();
        TipoColor tColor = TipoColor.values()[Math.max(0, Math.min(opCol - 1, 7))];

        Automovil miAuto = new Automovil(marca, modelo, motor, comb, tAuto, puertas, asientos, vMax, tColor);

        miAuto.mostrarAtributos();

        System.out.print("\nIngrese velocidad inicial para la prueba: ");
        miAuto.setVelocidadActual(sc.nextInt());

        System.out.print("¿Cuanto desea acelerar?: ");
        miAuto.acelerar(sc.nextInt());

        System.out.print("¿Cuanto desea desacelerar?: ");
        miAuto.desacelerar(sc.nextInt());

        miAuto.frenar();

        sc.close();
    }
}