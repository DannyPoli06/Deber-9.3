public class PagoTarjeta implements MetodoPago, Reembolsable, Verificable {

    private String numeroTarjeta;
    private String cvv;
    private String fechaExpiracion;
    private String titular;

    public PagoTarjeta(String numeroTarjeta, String cvv, String fechaExpiracion, String titular) {
        this.numeroTarjeta = numeroTarjeta;
        this.cvv = cvv;
        this.fechaExpiracion = fechaExpiracion;
        this.titular = titular;
    }


    @Override
    public boolean validar() {
        return cvv.length() == 3;
    }


    @Override
    public boolean procesarPago(double monto, String referencia) {

        System.out.println(" Pago procesado: $" + monto + " - Referencia: " + referencia);
        return true;
    }


    @Override
    public String generarComprobante() {
        return "Comprobante Tarjeta - Titular: " + titular + " - N°: " + numeroTarjeta;
    }


    @Override
    public boolean procesarDevolucion(double monto, String motivo) {
        System.out.println(" Devolución procesada por $" + monto);
        System.out.println("Motivo: " + motivo);
        return true;
    }


    @Override
    public int diasParaDevolucion() {
        return 30;
    }


    @Override
    public boolean verificarIdentidad(String documento) {

        if (documento.length() == 10) {
            System.out.println("Identidad verificada");
            return true;
        } else {
            System.out.println("Documento inválido");
            return false;
        }
    }


    @Override
    public boolean esSeguro() {
        return true;
    }
}


