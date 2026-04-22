import java.time.LocalTime;
public class banco {

    private String id;
    private String nombre;
    private String tipo_servicio;
    private LocalTime llegada;
    private boolean atendido;

    public banco() {
    }

    public banco(String id, String nombre, String tipo_servicio, LocalTime llegada, boolean atendido) {
        this.id = id;
        this.nombre = nombre;
        this.tipo_servicio = tipo_servicio;
        this.llegada = llegada;
        this.atendido = atendido;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getTipo_servicio() {
        return tipo_servicio;
    }
    public void setTipo_servicio(String tipo_servicio) {
        this.tipo_servicio = tipo_servicio;
    }
    public LocalTime getLlegada() {
        return llegada;
    }
    public void setLlegada(LocalTime llegada) {
        this.llegada = llegada;
    }
    public boolean isAtendido() {
        return atendido;
    }
    public void setAtendido(boolean atendido) {
        this.atendido = atendido;
    }
    
}
