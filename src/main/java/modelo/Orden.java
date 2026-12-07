package modelo;

/**
 *
 * @author auxiliar
 */
public class Orden {
  private int consecutivo;
  private String placa;
  private String cliente;
  private String cilindraje;
  private String especialidadAs;
  private Mecanico mecanico;
  private String estado;

    public Orden(int consecutivo, String placa, String cliente, String cilindraje, String especialidadAs, Mecanico mecanico) {
        this.consecutivo = consecutivo;
        this.placa = placa;
        this.cliente = cliente;
        this.cilindraje = cilindraje;
        this.especialidadAs = especialidadAs;
        this.mecanico = mecanico;
        this.estado= "EN ESPERA";
    }
    public boolean esVigente(String estado)
    {
        if (estado.equals("ASIGNADA"))
        {
            return true;
        }
        if (estado.equals("REASIGNADA"))
        {
            return true;
        }
        return false;
    }
    public int getConsecutivo() {
        return consecutivo;
    }

    public String getPlaca() {
        return placa;
    }

    public String getCliente() {
        return cliente;
    }

    public String getCilindraje() {
        return cilindraje;
    }

    public String getEspecialidadAs() {
        return especialidadAs;
    }

    public Mecanico getMecanico() {
        return mecanico;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
  
}
