# ADA 5 - GestorInventario

En esta actividad le hice pruebas unitarias a la clase `GestorInventario`, corregí los errores que encontré y la documenté con Javadoc.

## Cambios en esta versión

Errores corregidos:

1. `calcularPrecioFinal` no validaba el descuento. Ahora lanza `IllegalArgumentException` si no está entre 0 y 100.
2. `hayStockSuficiente` usaba `>` en vez de `>=`, entonces no aceptaba pedir exactamente lo que había en stock.
3. `generarCodigoLote` aceptaba números de lote en 0 o negativos. Ahora lanza `IllegalArgumentException`.

También agregué:

- `GestorInventarioTest` con 3 pruebas en JUnit 5, una por método, con la estructura AAA.
- Javadoc en la clase y sus métodos. El HTML está en `docs/` (se abre con `docs/index.html`).

## Cómo correr las pruebas

```bash
mvn test
```
