/**
 * Clase que maneja las reglas del inventario: calcula el precio final con
 * descuentos, revisa si hay stock suficiente y genera los códigos de lote.
 * No guarda datos, cada método trabaja solo con lo que recibe.
 *
 * Cuando un número no es válido (precio, descuento o número de lote) se lanza
 * IllegalArgumentException, porque si se deja pasar salen precios o códigos
 * incorrectos. Lo único que no lanza excepción es la categoría vacía, que
 * regresa null porque así funcionaba el código original.
 *
 * @author Victor Saul Ek May
 * @version 1.1.0
 */
public class GestorInventario {

    /**
     * Constructor vacío, la clase no necesita inicializar nada.
     */
    public GestorInventario() {
    }

    /**
     * Calcula el precio final que paga el cliente con los descuentos aplicados.
     * Primero se le quita al precio base el porcentaje de descuento y, si es
     * cliente frecuente, se le quita otro 5% pero sobre el precio que ya tiene
     * el descuento, no sobre el precio base. Por ejemplo, $100 con 20% de
     * descuento queda en $80 y si es cliente frecuente queda en $76 (no en $75).
     *
     * @param precioBase precio original del producto, no puede ser negativo
     * @param porcentajeDescuento porcentaje de descuento, tiene que estar entre
     *        0 y 100
     * @param esClienteFrecuente true si el cliente es frecuente y le toca el 5%
     *        extra
     * @return el precio final con los descuentos aplicados
     * @throws IllegalArgumentException si el precio es negativo o si el
     *         descuento es menor a 0 o mayor a 100, porque con un descuento
     *         negativo el precio subiría y con uno mayor a 100 saldría negativo
     */
    public double calcularPrecioFinal(double precioBase, double porcentajeDescuento, boolean esClienteFrecuente) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (porcentajeDescuento < 0 || porcentajeDescuento > 100) {
            throw new IllegalArgumentException("El porcentaje de descuento debe estar entre 0 y 100");
        }
        double descuento = precioBase * (porcentajeDescuento / 100);
        double total = precioBase - descuento;

        if (esClienteFrecuente) {
            total = total - (total * 0.05);
        }
        return total;
    }

    /**
     * Revisa si hay suficiente stock para surtir un pedido completo. Si se pide
     * exactamente lo que hay en stock sí alcanza. Si el stock es negativo o se
     * piden 0 unidades o menos regresa false, porque son datos que no tienen
     * sentido y no se debería aprobar el pedido.
     *
     * @param stockActual unidades que hay en el almacén
     * @param cantidadSolicitada unidades que se piden, debe ser mayor a 0
     * @return true si el stock es mayor o igual a lo que se pide, false si no
     *         alcanza o si los datos no son válidos
     */
    public boolean hayStockSuficiente(int stockActual, int cantidadSolicitada) {
        if (stockActual < 0 || cantidadSolicitada <= 0) {
            return false;
        }
        return stockActual >= cantidadSolicitada;
    }

    /**
     * Genera el código de un lote con el formato CATEGORIA-NUMERO, por ejemplo
     * ELECTRONICA-15. A la categoría se le quitan los espacios de los lados y
     * se pasa a mayúsculas para que la misma categoría siempre dé el mismo
     * código aunque la escriban diferente.
     *
     * @param categoria categoría del producto
     * @param numero número del lote, empieza en 1
     * @return el código del lote, o null si la categoría es null o está vacía,
     *         porque sin categoría no se puede identificar el lote
     * @throws IllegalArgumentException si el número de lote es 0 o negativo
     */
    public String generarCodigoLote(String categoria, int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de lote debe ser mayor que cero");
        }
        if (categoria == null || categoria.isBlank()) {
            return null;
        }
        return categoria.trim().toUpperCase() + "-" + numero;
    }
}
