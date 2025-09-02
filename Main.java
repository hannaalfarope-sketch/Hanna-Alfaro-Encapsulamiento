public class Main {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria(150000);

        System.out.println("Saldo inicial: " + cuenta.getSaldo());

        cuenta.depositar(50000);
        System.out.println("Después de depositar 50000: " + cuenta.getSaldo());

        boolean exito = cuenta.retirar(60000);
        if (exito) {
            System.out.println("Retiro de 60000 exitoso.");
        } else {
            System.out.println("Retiro de 60000 fallido.");
        }

        exito = cuenta.retirar(25000);
        if (exito) {
            System.out.println("Retiro de 25000 exitoso.");
        } else {
            System.out.println("Retiro de 25000 fallido: fondos insuficientes.");
        }

        System.out.println("Saldo final: " + cuenta.getSaldo());
    }
}
