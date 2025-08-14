public class CuentaBancaria {
    String titular;
    String numeroCuenta;
    double saldo;

    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public void mostrarInfo() {
        System.out.println("Titular: " + titular);
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo: $" + saldo);
    }

    public void depositar(double cantidad) {
        saldo += cantidad;
        System.out.println(titular + " depositó $" + cantidad + ". Nuevo saldo: $" + saldo);
    }

    public void retirar(double cantidad) {
        saldo -= cantidad;
        System.out.println(titular + " retiró $" + cantidad + ". Nuevo saldo: $" + saldo);
    }

    public void transferir(CuentaBancaria destino, double cantidad) {
        saldo -= cantidad;
        destino.saldo += cantidad;
        System.out.println(titular + " transfirió $" + cantidad + " a " + destino.titular);
        System.out.println(titular + " ahora tiene $" + saldo + " y " + destino.titular + " tiene $" + destino.saldo);
    }

    public static void main(String[] args) {
        CuentaBancaria cuenta1 = new CuentaBancaria("Diego Valencia", "12345", 5000);
        CuentaBancaria cuenta2 = new CuentaBancaria("Laura Pérez", "67890", 3000);

        cuenta1.depositar(1000);
        cuenta1.retirar(500);
        cuenta1.transferir(cuenta2, 1500);

        System.out.println();
        cuenta1.mostrarInfo();
        System.out.println();
        cuenta2.mostrarInfo();
    }
}

