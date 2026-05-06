package co.edu.uniquindio.poo.Model;

import java.util.ArrayList;
import java.util.List;

public class GestorImpresora {

    private List<Impresora> listaImpresoras;

    public GestorImpresora() {
        this.listaImpresoras = new ArrayList<>();
    }

    public List<Impresora> getListaImpresoras() {
        return listaImpresoras;
    }

    public void setListaImpresoras(List<Impresora> listaImpresoras) {
        this.listaImpresoras = listaImpresoras;
    }

    public void instalarImpresora(Impresora impresora) {
        listaImpresoras.add(impresora);
    }

    public void desinstalarImpresora(String nombre) {
        for (int i = 0; i < listaImpresoras.size(); i++) {
            if (listaImpresoras.get(i).getNombreImpresora().equals(nombre)) {
                listaImpresoras.remove(i);
                break;
            }
        }
    }

    public void conectarImpresora(String nombre) {
        for (Impresora imp : listaImpresoras) {
            if (imp.getNombreImpresora().equals(nombre)) {
                imp.conectar();
            }
        }
    }

    public void desconectarImpresora(String nombre) {
        for (Impresora imp : listaImpresoras) {
            if (imp.getNombreImpresora().equals(nombre)) {
                imp.desconectar();
            }
        }
    }

    public Impresora buscarImpresora(String nombre) {
        for (Impresora imp : listaImpresoras) {
            if (imp.getNombreImpresora().equals(nombre)) {
                return imp;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        if (listaImpresoras.isEmpty()) {
            return "No hay impresoras instaladas.";
        }
        StringBuilder sb = new StringBuilder("Impresoras instaladas:\n");
        for (Impresora imp : listaImpresoras) {
            sb.append("- ").append(imp.getNombreImpresora())
                    .append(" [").append(imp.getEstado()).append("]\n");
        }
        return sb.toString();
    }

    public String verCantidadImpresoras() {
        int cantidadLaser = 0;
        int cantidadCartucho = 0;
        int cantidad3D = 0;

        for (Impresora imp : listaImpresoras) {
            if (imp instanceof ImpresoraLaser) {
                cantidadLaser++;
            } else if (imp instanceof ImpresoraCartucho) {
                cantidadCartucho++;
            } else if (imp instanceof Impresora3D) {
                cantidad3D++;
            }
        }

        return "Impresoras laser: " + cantidadLaser + "\n"
                + "Impresoras cartucho: " + cantidadCartucho + "\n"
                + "Impresoras 3D: " + cantidad3D;
    }
}