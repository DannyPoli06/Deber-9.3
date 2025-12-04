public class PagoTransferencia implements MetodoPago, Verificable {

        private String numeroCuenta;
        private String banco;
        private String titular;

        public PagoTransferencia(String numeroCuenta, String banco, String titular) {
            this.numeroCuenta = numeroCuenta;
            this.banco = banco;
            this.titular = titular;
        }


        @Override
        public boolean validar() {
            return numeroCuenta.length() == 10;
        }


        @Override
        public boolean procesarPago(double monto, String referencia) {

            System.out.println("Pago procesado: $" + monto + " - Ref: " + referencia);
            return true;
        }


        @Override
        public String generarComprobante() {
            return "Comprobante Transferencia - Banco: " + banco + " - Titular: " + titular;
        }


        @Override
        public boolean verificarIdentidad(String documento) {

            return documento.length() == 10;
        }


        @Override
        public boolean esSeguro() {
            return true;
        }
    }


