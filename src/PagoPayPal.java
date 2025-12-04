public class PagoPayPal implements MetodoPago, Reembolsable {

    private String email;
    private String token;

    public PagoPayPal(String email, String token) {
        this.email = email;
        this.token = token;
    }


    @Override
    public boolean validar() {

        if (email.contains("@")) {
            System.out.println("Email válido");
            return true;
        } else {
            System.out.println("Email inválido");
            return false;
        }
    }


    @Override
    public boolean procesarPago(double monto, String referencia) {

        System.out.println("Pago procesado: $" + monto + " - Ref: " + referencia);
        return true;

    }


    @Override
    public String generarComprobante() {
        return "Comprobante PayPal - Email: " + email ;
    }


    @Override
    public boolean procesarDevolucion(double monto, String motivo) {
        System.out.println("Devolución PayPal procesada por $" + monto);
        System.out.println("Motivo: " + motivo);
        return true;
    }


    @Override
    public int diasParaDevolucion() {
        return 180;
    }
}
