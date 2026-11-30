import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Pruebas unitarias para la clase GestorInventario.
 * Hay una prueba por cada método y todas siguen la estructura AAA (Arrange,
 * Act, Assert). Antes de cada prueba se crea un gestor nuevo para que no
 * dependan unas de otras.
 * Con el código original fallaban las 3 porque cada método tenía un error.
 *
 * @author Victor Saul Ek May
 */
@DisplayName("GestorInventario")
class GestorInventarioTest {

    // margen de error para comparar los doubles
    private static final double TOLERANCIA = 0.0001;

    private GestorInventario gestor;

    @BeforeEach
    void crearGestor() {
        gestor = new GestorInventario();
    }

    @Test
    @DisplayName("calcularPrecioFinal: aplica los descuentos y rechaza datos inválidos")
    void testCalcularPrecioFinal() {
        // Arrange
        double precioBase = 100.0;

        // Act
        double sinDescuento = gestor.calcularPrecioFinal(precioBase, 0, false);
        double descuentoCompleto = gestor.calcularPrecioFinal(precioBase, 100, false);
        double clienteFrecuente = gestor.calcularPrecioFinal(precioBase, 20, true);

        // Assert
        assertEquals(100.0, sinDescuento, TOLERANCIA);
        assertEquals(0.0, descuentoCompleto, TOLERANCIA);
        assertEquals(76.0, clienteFrecuente, TOLERANCIA); // 100 - 20% = 80 y luego 80 - 5% = 76
        assertThrows(IllegalArgumentException.class, () -> gestor.calcularPrecioFinal(precioBase, -10, false));
        assertThrows(IllegalArgumentException.class, () -> gestor.calcularPrecioFinal(precioBase, 150, false));
        assertThrows(IllegalArgumentException.class, () -> gestor.calcularPrecioFinal(-50, 10, false));
    }

    @Test
    @DisplayName("hayStockSuficiente: acepta el stock exacto y rechaza datos inválidos")
    void testHayStockSuficiente() {
        // Arrange
        int stock = 10;

        // Act
        boolean pideExacto = gestor.hayStockSuficiente(stock, 10);
        boolean pideMenos = gestor.hayStockSuficiente(stock, 5);
        boolean pideMas = gestor.hayStockSuficiente(stock, 15);
        boolean pideCero = gestor.hayStockSuficiente(stock, 0);
        boolean stockNegativo = gestor.hayStockSuficiente(-1, 5);

        // Assert
        assertTrue(pideExacto);
        assertTrue(pideMenos);
        assertFalse(pideMas);
        assertFalse(pideCero);
        assertFalse(stockNegativo);
    }

    @Test
    @DisplayName("generarCodigoLote: genera el código y valida la categoría y el número")
    void testGenerarCodigoLote() {
        // Arrange
        String categoria = "  electronica ";

        // Act
        String codigo = gestor.generarCodigoLote(categoria, 15);
        String categoriaNula = gestor.generarCodigoLote(null, 3);
        String categoriaVacia = gestor.generarCodigoLote("   ", 3);

        // Assert
        assertEquals("ELECTRONICA-15", codigo);
        assertNull(categoriaNula);
        assertNull(categoriaVacia);
        assertThrows(IllegalArgumentException.class, () -> gestor.generarCodigoLote("ropa", 0));
        assertThrows(IllegalArgumentException.class, () -> gestor.generarCodigoLote("ropa", -1));
    }
}
