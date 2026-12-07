
package modelo;

import java.util.ArrayList;

/**
 *
 * @author auxiliar
 */
public class Mecanico {
    private String codigo;
    private String nombre;
    private String especialidad;
    private String nivel;
    private int maxOrdenes;
    private String estado;
    private ArrayList<Orden> ordenes;

    public Mecanico(String codigo, String nombre, String especialidad, String nivel, int maxOrdenes, ArrayList<Orden> ordenes) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.nivel = nivel;
        this.maxOrdenes = maxOrdenes;
        this.ordenes = new ArrayList<>();
        this.estado= "DISPONIBLE";
    }
    

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getNivel() {
        return nivel;
    }

    public int getMaxOrdenes() {
        return maxOrdenes;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    
}