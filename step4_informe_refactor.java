/**
 * 
 */

public interface GeneradorInforme {
    String generar(String datos);
}

public class InformeTexto implements GeneradorInforme {
    @Override
    public String generar(String datos) {
        return "Informe en texto:\n" + datos;
    }
}

public class InformeHTML implements GeneradorInforme {
    @Override
    public String generar(String datos) {
        return "<html><body><h1>Informe</h1><p>" + datos + "</p></body></html>";
    }
}

public interface AlmacenamientoInforme {
    void guardar(String nombre, String contenido);
}

import java.io.FileWriter;
import java.io.IOException;

public class AlmacenamientoArchivo implements AlmacenamientoInforme {
    @Override
    public void guardar(String nombre, String contenido) {
        try (FileWriter writer = new FileWriter(nombre + ".txt")) {
            writer.write(contenido);
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar el informe", e);
        }
    }
}

public interface Notificador {
    void notificar(String mensaje);
}

public class NotificadorConsola implements Notificador {
    @Override
    public void notificar(String mensaje) {
        System.out.println("Notificación: " + mensaje);
    }
}

public class InformeServiceRefactor {

    private final GeneradorInforme generador;
    private final AlmacenamientoInforme almacenamiento;
    private final Notificador notificador;

    // Inyección de dependencias
    public InformeServiceRefactor(GeneradorInforme generador, 
                                  AlmacenamientoInforme almacenamiento,
                                  Notificador notificador) {
        this.generador = generador;
        this.almacenamiento = almacenamiento;
        this.notificador = notificador;
    }

    public void procesarInforme(String nombre, String datos) {
        String contenido = generador.generar(datos);
        almacenamiento.guardar(nombre, contenido);
        notificador.notificar("Informe " + nombre + " generado exitosamente.");
    }
}



/**
 * CODIGO ORIGINAL
 */

// /**
//  * Refactorización de la clase Informe para cumplir con los principios SOLID.  Se
//  * separan las responsabilidades en varias interfaces e implementaciones y se
//  * inyectan como dependencias en un servicio que coordina el proceso.
//  */

// interface GeneradorInforme {
//     void generar(InformeData data);
// }

// class InformePDF implements GeneradorInforme {
//     @Override
//     public void generar(InformeData data) {
//         // Implementar generación de PDF
//     }
// }

// interface Notificador {
//     void notificar(InformeData data);
// }

// class EmailNotificador implements Notificador {
//     @Override
//     public void notificar(InformeData data) {
//         // Implementar notificación por correo electrónico
//     }
// }

// interface Repositorio {
//     void guardar(InformeData data);
// }

// class InformeRepositorio implements Repositorio {
//     @Override
//     public void guardar(InformeData data) {
//         // Implementar persistencia del informe en una base de datos
//     }
// }

// class InformeService {
//     private GeneradorInforme generador;
//     private Notificador notificador;
//     private Repositorio repositorio;

//     public InformeService(GeneradorInforme generador, Notificador notificador, Repositorio repositorio) {
//         this.generador = generador;
//         this.notificador = notificador;
//         this.repositorio = repositorio;
//     }

//     public void procesar(InformeData data) {
//         generador.generar(data);
//         notificador.notificar(data);
//         repositorio.guardar(data);
//     }
// }

// class InformeData {
//     // Campos del informe (placeholder)
// }