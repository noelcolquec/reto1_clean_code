import java.util.Date;
import java.util.List;

/**
 * Refactorización del reporte de empleados.  Se separan las responsabilidades
 * en clases distintas, reduciendo la longitud de métodos y favoreciendo la
 * reutilización.  Además, se aplican los principios KISS y DRY.
 */
public class ReporteEmpleadosRefactor {
    private final FormateadorReporte formateador;
    private final NotificadorReporte notificador;
    private final PersistenciaReporte persistencia;
    private final Auditor auditor;

// se inyecta las dependencias (se facilita el testeo y mantenimiento)
    public ReporteEmpleadosRefactor(FormateadorReporte formateador,
                                    NotificadorReporte notificador,
                                    PersistenciaReporte persistencia,
                                    Auditor auditor) {
        this.formateador = formateador;
        this.notificador = notificador;
        this.persistencia = persistencia;
        this.auditor = auditor;
    }

//se genera un reporte limpio, donde se separa las responsbilidades
    public String generarReporte(List<Empleado> empleados) {
        // se mantiene cada paso claro y atomico
        String contenido = formateador.formatear(empleados);

        //estas acciones despues de la generacion se define solo una vez
        notificador.enviar(contenido);
        persistencia.guardar(contenido);
        auditor.registrar("REPORTE", contenido.length(), new Date());

        return contenido;
    }
}

//interface que definira como se va formatear un reporte
interface FormateadorReporte {
    String formatear(List<Empleado> empleados);
}

// se añade una implementacion concreta y se formatea como CVS
class FormateadorCSV implements FormateadorReporte {
    @Override
    public String formatear(List<Empleado> empleados) {
        StringBuilder sb = new StringBuilder();
        for (Empleado e : empleados) {
            sb.append(e.getId()).append(";")
              .append(e.getNombre()).append(";")
              .append(e.getSalario()).append("\n");
        }
        return sb.toString();
    }
}

//se define la interfaz de notificacion 
interface NotificadorReporte {
    void enviar(String contenido);
}

class EmailNotificadorReporte implements NotificadorReporte {
    @Override
    public void enviar(String contenido) {
        // Implementar envío de correo
    }
}

//se define como se va guardar el reporte
interface PersistenciaReporte {
    void guardar(String contenido);
}

class ArchivoPersistenciaReporte implements PersistenciaReporte {
    @Override
    public void guardar(String contenido) {
        //se puede implementar el guardado en archivo o base de datos
        // Implementar guardado en archivo o base de datos
    }
}

//interfaz para realizar la auditoria de las operaciones
interface Auditor {
    void registrar(String tipo, int longitud, Date fecha);
}

class AuditorSimple implements Auditor {
    @Override
    public void registrar(String tipo, int longitud, Date fecha) {
        // Implementar registro de auditoría
    }
}

//se tiene la clase para los empleados, que es usado por el reporte

class Empleado {
    private String id;
    private String nombre;
    private double salario;

    public Empleado(String id, String nombre, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.salario = salario;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public double getSalario() { return salario; }
}

