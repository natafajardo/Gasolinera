import java.math.BigDecimal;

public class DemoProductos {

    public static void main(String[] args) {
        ProductoGestor gestor = new ProductoGestor();

        ProductoEnvasado cafe = new ProductoEnvasado(
                "CAF-250", "Café molido", new BigDecimal("3.25"),
                EstadoProducto.ACTIVO, "250 g");
        ProductoGranel frutosSecos = new ProductoGranel(
                "FSE-GR", "Frutos secos", new BigDecimal("12.50"),
                EstadoProducto.ACTIVO, 3);

        gestor.registrar(cafe);
        gestor.registrar(frutosSecos);

        LineaTicket lineaCafe = new LineaTicket(cafe, new BigDecimal("2"));
        LineaTicket lineaFrutos = new LineaTicket(
                frutosSecos, new BigDecimal("0.375"));

        System.out.println("Producto envasado: "
                + lineaCafe.getProducto().getDescripcion()
                + " - importe: " + lineaCafe.getImporte() + " €");
        System.out.println("Producto a granel: "
                + lineaFrutos.getProducto().getDescripcion()
                + " - importe: " + lineaFrutos.getImporte() + " €");

        try {
            new LineaTicket(cafe, new BigDecimal("1.5"));
        } catch (IllegalArgumentException e) {
            System.out.println("Validación esperada: " + e.getMessage());
        }
    }
}
