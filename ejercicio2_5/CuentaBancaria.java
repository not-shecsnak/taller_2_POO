import java.util.Scanner;

public class CuentaBancaria {

    String nombresTitular;
    String apellidosTitular;
    int numeroCuenta;

    enum tipo {
        AHORROS, CORRIENTE
    }

    tipo tipoCuenta;
    float saldo = 0;

    CuentaBancaria(String nombres, String apellidos, int numCuenta, tipo tipo) {
        this.nombresTitular = nombres;
        this.apellidosTitular = apellidos;
        this.numeroCuenta = numCuenta;
        this.tipoCuenta = tipo;
    }

    void imprimir() {
        System.out.println("Titular  : " + nombresTitular + " " + apellidosTitular);
        System.out.println("N.Cuenta : " + numeroCuenta);
        System.out.println("Tipo     : " + tipoCuenta);
        System.out.println("Saldo    : " + saldo);
    }

    void consultarSaldo() {
        System.out.println("Saldo actual: " + saldo);
    }

    boolean consignar(int valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Consignados $" + valor + " -> Saldo: $" + saldo);
            return true;
        }
        System.out.println("El valor a consignar debe ser mayor que cero.");
        return false;
    }

    boolean retirar(int valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Retirados $" + valor + " -> Saldo: $" + saldo);
            return true;
        }
        System.out.println("Retiro invalido: fondos insuficientes.");
        return false;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese nombres del titular: ");
        String nombres = entrada.nextLine();
        System.out.print("Ingrese apellidos del titular: ");
        String apellidos = entrada.nextLine();
        System.out.print("Ingrese numero de cuenta: ");
        int numCuenta = entrada.nextInt();
        entrada.nextLine();
        System.out.print("Ingrese tipo de cuenta (AHORROS o CORRIENTE): ");
        String tipoTexto = entrada.nextLine();
        tipo tipoCuenta = tipo.valueOf(tipoTexto);

        CuentaBancaria cuenta = new CuentaBancaria(nombres, apellidos, numCuenta, tipoCuenta);
        System.out.println("\n--- Datos de la cuenta ---");
        cuenta.imprimir();

        System.out.print("\nIngrese monto a consignar: ");
        int consigna1 = entrada.nextInt();
        cuenta.consignar(consigna1);

        System.out.print("Ingrese otro monto a consignar: ");
        int consigna2 = entrada.nextInt();
        cuenta.consignar(consigna2);

        System.out.print("Ingrese monto a retirar: ");
        int retiro1 = entrada.nextInt();
        cuenta.retirar(retiro1);

        System.out.print("Ingrese otro monto a retirar: ");
        int retiro2 = entrada.nextInt();
        cuenta.retirar(retiro2);

        entrada.close();
    }
}
