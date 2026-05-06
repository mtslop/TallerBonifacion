package co.edu.uniquindio.poo.Model;

import java.util.ArrayList;
import java.util.List;

public class Empresa {

    private String nombreEmpresa;
    private List<Departamento> listaDepartamentos;
    private CentroImpresion centroImpresion;

    public Empresa(String nombreEmpresa, CentroImpresion centroImpresion) {
        this.nombreEmpresa = nombreEmpresa;
        this.centroImpresion = centroImpresion;
        this.listaDepartamentos = new ArrayList<>();
    }

    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public List<Departamento> getListaDepartamentos() {
        return listaDepartamentos;
    }

    public void setListaDepartamentos(List<Departamento> listaDepartamentos) {
        this.listaDepartamentos = listaDepartamentos;
    }

    public CentroImpresion getCentroImpresion() {
        return centroImpresion;
    }

    public void setCentroImpresion(CentroImpresion centroImpresion) {
        this.centroImpresion = centroImpresion;
    }

    public void agregarDepartamento(Departamento departamento) {
        listaDepartamentos.add(departamento);
    }

    public void eliminarDepartamento(Departamento departamento) {
        listaDepartamentos.remove(departamento);
    }

    @Override
    public String toString() {
        return "Empresa{" +
                "nombreEmpresa='" + nombreEmpresa + '\'' +
                ", listaDepartamentos=" + listaDepartamentos +
                '}';
    }
}