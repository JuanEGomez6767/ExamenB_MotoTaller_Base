package modelo;

import java.util.ArrayList;

/**
 * Clase contenedora del sistema: implemente aqui la logica.
 * Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class Taller {
    
    private ArrayList<Mecanico> mecanicos;
    
    
     public Taller() {
        this.mecanicos = new ArrayList<>();
    }
    private Mecanico buscarMecanico(String codigo)
    {
        for (Mecanico m: mecanicos)
        {
            if(m.getCodigo().equals(codigo))
            {
                return m;
            }
        }
        return null;
    }
    // RF1. Mecanicos - boton "Registrar mecanico"
    public String registrarMecanico(String codigo, String nombre, String especialidad, String nivel, int maxOrdenes) {
        
        if(codigo.trim().isEmpty())
        {
            return "ERROR, digite el codigo";
        }
        if(nombre.trim().isEmpty())
        {
            return "ERROR, digite el nombre";
        }
        if (maxOrdenes<1 || maxOrdenes>8)
        {
            return "ERROR, las ordenes son de 1 a 8";
        }
        if (buscarMecanico(codigo) != null)
        {
            return "ERROR, el codigo ya es usado por otro mecanico";
        }
        
        Mecanico nuevo = new Mecanico(codigo, nombre, especialidad, nivel, maxOrdenes, null);
        mecanicos.add(nuevo);
        return "Se registro el mecanico con exito";
    }
    // RF1. Mecanicos - boton "Ver estado"
    public String verEstado() {
        return "verEstado: sin implementar";
    }
    // RF2. Registrar orden - boton "Registrar orden"
    public String registrarOrden(String placa, String cliente, int cilindraje, String especialidad) {
        return "registrarOrden: sin implementar";
    }
    // RF3. Incapacidad de mecanico - boton "Registrar incapacidad"
    public String incapacitarMecanico(String codigo) {
        return "incapacitarMecanico: sin implementar";
    }
}
