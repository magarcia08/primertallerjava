public class Main {

    public static void main(String[] args) {

        String cedula = "1.023.456.789";
        String nombre = "Carlos";
        String apellidos = "Ramírez";

        Cliente cliente = new Cliente(cedula, nombre, apellidos);

        String numeroCuentaAhorros   = "204-123456-78";
        String numeroCuentaCorriente = "0055-9876543-2";

        Cuenta cuentaAhorros   = new Cuenta(numeroCuentaAhorros, cliente);
        Cuenta cuentaCorriente = new Cuenta(numeroCuentaCorriente, cliente);

        double valorNomina   =  2800000.00;
        double valorArriendo = -950000.00;

        Movimiento movNomina   = new Movimiento("Nomina marzo", valorNomina);
        Movimiento movArriendo = new Movimiento("Arriendo apartamento", valorArriendo);

        cuentaAhorros.setMovimiento(movNomina);
        cuentaCorriente.setMovimiento(movArriendo);

        String nombreCompleto = cliente.getNombre() + " " + cliente.getApellidos();

        String numAhorros    = cuentaAhorros.getNumero();
        double saldoAhorros  = cuentaAhorros.getSaldo();

        String numCorriente   = cuentaCorriente.getNumero();
        double saldoCorriente = cuentaCorriente.getSaldo();

        System.out.println("============================");
        System.out.println("  RESUMEN DE CUENTAS");
        System.out.println("============================");

        System.out.println("Titular: " + nombreCompleto);
        System.out.println("Cedula:  " + cliente.getDni());

        System.out.println("----------------------------");
        System.out.println("Cuenta Ahorros Bancolombia");
        System.out.println("Numero: " + numAhorros);
        System.out.println("Saldo:  $" + saldoAhorros);

        System.out.println("----------------------------");
        System.out.println("Cuenta Corriente Davivienda");
        System.out.println("Numero: " + numCorriente);
        System.out.println("Saldo:  $" + saldoCorriente);

        System.out.println("============================");
    }
}
