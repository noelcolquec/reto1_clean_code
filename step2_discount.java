/**
 * se corrije la clase para realizar los tests
 * se añade los enums en vez de switch
 * se añade los Map
 */

import java.util.Map;
import java.util.function.DoubleUnaryOperator;

/**
 * Se refactortiza el codigo 
 * como ejemplo puede usarse Map y enum como constantes para los tipos de cliente.
 */
public class DiscountCalculator {

    //
    public enum TipoCliente {
        NORMAL,
        PREFERENTE,
        VIP
    }

    private static final Map<TipoCliente, DoubleUnaryOperator> reglasDescuento = Map.of(
        TipoCliente.NORMAL, precio -> precio,
        TipoCliente.PREFERENTE, precio -> precio * 0.9,
        TipoCliente.VIP, precio -> precio * 0.8
    );

    /**
     * Aplica el descuento según el tipo de cliente.
     * @param precio Precio original
     * @param tipoCliente Tipo de cliente
     * @return el precio con descuento aplicado
     */
    public static double aplicarDescuento(double precio, TipoCliente tipoCliente) {
        if (tipoCliente == null) {
            return precio;
        }
        return reglasDescuento.getOrDefault(tipoCliente, p -> p).applyAsDouble(precio);
    }
}


/**
 * las pruebas para realizar
 * con los distintos casos para cada tipo
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DiscountCalculatorTest {

    @Test
    public void testNormal() {
        assertEquals(100.0, DiscountCalculator.aplicarDescuento(100, DiscountCalculator.TipoCliente.NORMAL), 0.0001);
    }

    @Test
    public void testPreferente() {
        assertEquals(90.0, DiscountCalculator.aplicarDescuento(100, DiscountCalculator.TipoCliente.PREFERENTE), 0.0001);
    }

    @Test
    public void testVip() {
        assertEquals(80.0, DiscountCalculator.aplicarDescuento(100, DiscountCalculator.TipoCliente.VIP), 0.0001);
    }

    @Test
    public void testPrecioCero() {
        assertEquals(0.0, DiscountCalculator.aplicarDescuento(0, DiscountCalculator.TipoCliente.VIP), 0.0001);
    }

    @Test
    public void testClienteNullDevuelvePrecioOriginal() {
        assertEquals(150.0, DiscountCalculator.aplicarDescuento(150, null), 0.0001);
    }

    @Test
    public void testPrecioNegativo() {
        assertEquals(-80.0, DiscountCalculator.aplicarDescuento(-100, DiscountCalculator.TipoCliente.VIP), 0.0001);
    }
}

/**
 * 3.         Reflexiona sobre YAGNI: En un párrafo explica cómo el principio “You Aren’t Gonna Need It” ayuda a evitar agregar tipos de clientes que aún no han sido solicitados.
 */

//RESPUESTA
El principio YAGNInos enseña a no crear cosas que todavía no se piden. 
En este caso, significa no agregar tipos de clientes que el sistema aún no necesita. 
Así evitamos perder tiempo y complicar el código con funciones que tal vez nunca se usen. 
De esta forma, el programa se mantiene más simple, claro y fácil de mejorar cuando realmente sea necesario.

/**
 * CODIGO ORIGINAL
 */

// /**
//  * Clase utilitaria para calcular descuentos según el tipo de cliente.
//  */
// public class DiscountCalculator {
//     public static double calcularDescuento(double precio, String tipoCliente) {
//         switch (tipoCliente) {
//             case "preferente":
//                 return precio * 0.9;
//             case "vip":
//                 return precio * 0.8;
//             default:
//                 return precio;
//         }
//     }
// }