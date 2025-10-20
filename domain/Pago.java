
/**
 * Representa un pago asociado a un pedido.
 */
package domain.payment;

import domain.ordering.Pedido;

public class Pago {
    private String idPedido;
    private double monto;
    private String medioPago;
    private String estado;

    public Pago(Pedido pedido, String medioPago) {
        this.idPedido = pedido.getId();
        this.monto = pedido.getTotal();
        this.medioPago = medioPago;
        this.estado = "PENDIENTE";
    }

    public void procesar() {
        this.estado = "APROBADO"; 
    }

    public String getEstado() { return estado; }
}



// package domain;

// /**
//  * Representa un pago asociado a un pedido.  Este objeto puede procesar un
//  * cobro utilizando el medio de pago seleccionado.
//  */
// public class Pago {
//     private String idPedido;
//     private double monto;
//     private String medioPago;

//     public Pago(String idPedido, double monto, String medioPago) {
//         this.idPedido = idPedido;
//         this.monto = monto;
//         this.medioPago = medioPago;
//     }

//     public void procesar() {
//         // Lógica de procesamiento de pago (placeholder)
//     }
// }