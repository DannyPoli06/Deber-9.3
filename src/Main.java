public class Main {
    public static void main(String[] args) {

        double totalProcesado = 0;
        double totalDevuelto = 0;

        System.out.println("=== PROCESAMIENTO DE PAGOS ===\n");



        // -------- PAGO TARJETA --------
        System.out.println("--- Pago con Tarjeta de Crédito ---");

        PagoTarjeta tarjeta = new PagoTarjeta("1234567812345678", "123", "12/26", "Juan");

        if (tarjeta.validar()) System.out.println("✓ Validación exitosa");
        if (tarjeta.verificarIdentidad("1234567890"))
            System.out.println("✓ Identidad verificada");
        if (tarjeta.esSeguro()) System.out.println("✓ Método de pago seguro");

        tarjeta.procesarPago(250, "TXN-001");
        System.out.println("Comprobante: " + tarjeta.generarComprobante());
        totalProcesado += 250;




        // -------- PAGO PAYPAL --------
        System.out.println("\n--- Pago con PayPal ---");

        PagoPayPal paypal = new PagoPayPal("usuario@email.com", "abc123");

        if (paypal.validar())
            System.out.println("✓ Validación exitosa");

        paypal.procesarPago(180, "TXN-002");
        System.out.println("Comprobante: " + paypal.generarComprobante());
        totalProcesado += 180;




        // -------- PAGO TRANSFERENCIA --------
        System.out.println("\n--- Pago con Transferencia ---");

        PagoTransferencia transferencia = new PagoTransferencia("1234567890", "Pichincha", "Luis");

        if (transferencia.validar()) System.out.println("✓ Validación exitosa");
        if (transferencia.verificarIdentidad("0987654321"))
            System.out.println("✓ Identidad verificada: CI 0987654321");
        if (transferencia.esSeguro()) System.out.println("✓ Método de pago seguro");

        transferencia.procesarPago(500, "TXN-003");
        System.out.println("Comprobante: " + transferencia.generarComprobante());
        totalProcesado += 500;



        // -------- DEVOLUCIONES --------
        System.out.println("\n=== PROCESAMIENTO DE DEVOLUCIONES ===");

        System.out.println("\n--- Devolución Tarjeta ---");
        tarjeta.procesarDevolucion(50, "Producto defectuoso");
        System.out.println("Días permitidos: " + tarjeta.diasParaDevolucion() + " días");
        totalDevuelto += 50;

        System.out.println("\n--- Devolución Transferencia ---");
        System.out.println("✗ Este método de pago no permite devoluciones");



        // -------- TOTALES --------
        System.out.println("\nTOTAL PROCESADO: $" + totalProcesado);
        System.out.println("TOTAL DEVUELTO: $" + totalDevuelto);
        System.out.println("NETO: $" + (totalProcesado - totalDevuelto));
    }
}
