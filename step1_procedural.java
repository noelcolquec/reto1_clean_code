/**
 * se añade encapsulacion
 * Separacion de resaponsabilidad
 * hay mas escalabilidad y mantenibilidad
 * evita que otras partes del programa modifiquen directamente a los atributos
 * se pueden probar de manera independiente
 */
// Clase refactorizada
class CuentaBancaria {
    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public boolean retirar(double monto) {
        if (monto <= saldo) {
            saldo -= monto;
            return true;
        }
        return false;
    }

    public void depositar(double monto) {
        saldo += monto;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }
}

class Transferencia {
    public void realizar(CuentaBancaria origen, CuentaBancaria destino, double monto) {
        if (origen.retirar(monto)) {
            destino.depositar(monto);
            System.out.println("Transferencia de " + monto + " de " + origen.getTitular() + " a " + destino.getTitular() + " realizada.");
        } else {
            System.out.println("Saldo insuficiente en la cuenta de " + origen.getTitular());
        }
    }
}

public class Step1ProceduralRefactor {
    public static void main(String[] args) {
        // crenado cuenta
        CuentaBancaria cuentaA = new CuentaBancaria("A", 1000);
        CuentaBancaria cuentaB = new CuentaBancaria("B", 500);

        // se realiza la transferencia
        Transferencia transferencia = new Transferencia();
        transferencia.realizar(cuentaA, cuentaB, 200);

        // se muestra los datos finales
        System.out.println("Saldo final de " + cuentaA.getTitular() + ": " + cuentaA.getSaldo());
        System.out.println("Saldo final de " + cuentaB.getTitular() + ": " + cuentaB.getSaldo());
    }
}

/**
 * 
 */
//DESCRIPCION
//Señala que la versión OOP facilita añadir logs, auditoría, límites, etc., sin modificar otras clases


/**
 * CODIGO ORIGINAL
 */

// public class Step1Procedural {
//     static double saldoCuentaA = 1000;
//     static double saldoCuentaB = 500;

//     /**
//      * Función procedural para transferir fondos entre dos cuentas.  No utiliza
//      * encapsulación ni orientación a objetos, por lo que manipula variables
//      * globales directamente y mezcla la lógica de negocio con mensajes al
//      * usuario.
//      */
//     public static void transferir(String origen, String destino, double monto) {
//         if ("A".equals(origen)) {
//             if (saldoCuentaA >= monto) {
//                 saldoCuentaA -= monto;
//                 saldoCuentaB += monto;
//                 System.out.println("Transferencia exitosa.");
//             } else {
//                 System.out.println("Saldo insuficiente.");
//             }
//         } else if ("B".equals(origen)) {
//             if (saldoCuentaB >= monto) {
//                 saldoCuentaB -= monto;
//                 saldoCuentaA += monto;
//                 System.out.println("Transferencia exitosa.");
//             } else {
//                 System.out.println("Saldo insuficiente.");
//             }
//         }
//     }

//     public static void main(String[] args) {
//         transferir("A", "B", 200);
//         System.out.println("Saldo A: " + saldoCuentaA + ", Saldo B: " + saldoCuentaB);
//     }
// }
