public class Main {

    public static void main(String[] args) {

        CuentaBancaria cuenta = new CuentaBancaria("Camilo", 1000);

        cuenta.depositar(500);
        cuenta.retirar(200);
        cuenta.retirar(2000);

        System.out.println("Titular: " + cuenta.getTitular());
        System.out.println("Saldo final: $" + cuenta.getSaldo());
    }
}