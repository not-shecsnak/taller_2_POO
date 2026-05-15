import java.util.Scanner;

class Planeta {

    enum TipoPlaneta { GASEOSO, TERRESTRE, ENANO }

    private String nombre;
    private int cantidadSatelites;
    private double masa;
    private double volumen;
    private int diametro;
    private int distanciaMediaSol;
    private TipoPlaneta tipo;
    private boolean observableSimpleVista;

    public Planeta(String nombre, int cantidadSatelites, double masa, double volumen, 
                   int diametro, int distanciaMediaSol, TipoPlaneta tipo, boolean observable) {
        this.nombre = nombre;
        this.cantidadSatelites = cantidadSatelites;
        this.masa = masa;
        this.volumen = volumen;
        this.diametro = diametro;
        this.distanciaMediaSol = distanciaMediaSol;
        this.tipo = tipo;
        this.observableSimpleVista = observable;
    }

    public void imprimir() {
        System.out.println("\n--- FICHA DEL PLANETA ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Cantidad de Satélites: " + cantidadSatelites);
        System.out.println("Masa: " + masa + " kg");
        System.out.println("Volumen: " + volumen + " km³");
        System.out.println("Diámetro: " + diametro + " km");
        System.out.println("Distancia Media al Sol: " + distanciaMediaSol + " millones de km");
        System.out.println("Tipo de Planeta: " + tipo);
        System.out.println("Observable a simple vista: " + (observableSimpleVista ? "Sí" : "No"));
        System.out.println("Densidad: " + calcularDensidad() + " kg/km³");
        System.out.println("¿Es planeta exterior?: " + (esPlanetaExterior() ? "Sí" : "No"));
    }

    public double calcularDensidad() {
        if (volumen == 0) return 0;
        return masa / volumen;
    }

    public boolean esPlanetaExterior() {
        double limiteCinturonKM = 3.4 * 149597870.0;
        double distanciaEnKm = distanciaMediaSol * 1_000_000.0;
        return distanciaEnKm > limiteCinturonKM;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- REGISTRO DE NUEVO PLANETA ---");

        System.out.print("Nombre del planeta: ");
        String nombre = sc.nextLine();

        System.out.print("Cantidad de satélites: ");
        int satelites = sc.nextInt();

        System.out.print("Masa (kg): ");
        double masa = sc.nextDouble();

        System.out.print("Volumen (km³): ");
        double volumen = sc.nextDouble();

        System.out.print("Diámetro (km): ");
        int diametro = sc.nextInt();

        System.out.print("Distancia media al sol (millones de km): ");
        int distancia = sc.nextInt();

        // Manejo del Enum
        System.out.print("Tipo (1-GASEOSO, 2-TERRESTRE, 3-ENANO): ");
        int opcionTipo = sc.nextInt();
        TipoPlaneta tipo = TipoPlaneta.TERRESTRE; // Valor por defecto
        switch (opcionTipo) {
            case 1 -> tipo = TipoPlaneta.GASEOSO;
            case 2 -> tipo = TipoPlaneta.TERRESTRE;
            case 3 -> tipo = TipoPlaneta.ENANO;
        }

        System.out.print("¿Es observable a simple vista? (true/false): ");
        boolean observable = sc.nextBoolean();

        // Creación del objeto con los datos capturados
        Planeta pUsuario = new Planeta(nombre, satelites, masa, volumen, 
                                       diametro, distancia, tipo, observable);

        // Mostrar resultados
        pUsuario.imprimir();

        sc.close();
    }
}