package co.edu.uniquindio.poo.App;

import co.edu.uniquindio.poo.Model.*;
import javax.swing.*;

public class Aplicacion {

    public static void main(String[] args) {

        CentroImpresion centroImpresion = new CentroImpresion();
        Empresa empresa = new Empresa("Forza", centroImpresion);

        Departamento deptoVentas = new Departamento("ventas", empresa.getCentroImpresion());
        Departamento deptoRecursos = new Departamento("recursos", empresa.getCentroImpresion());

        int opcionElegida = 0;

        while (opcionElegida != 9) {

            String menuPrincipal = "----MENU PRINCIPAL----\n"
                    + "1. Instalar impresora\n"
                    + "2. Desinstalar impresora\n"
                    + "3. Conectar impresora\n"
                    + "4. Desconectar impresora\n"
                    + "5. Enviar documento\n"
                    + "6. Ver impresoras\n"
                    + "7. Ver cantidad por categoria\n"
                    + "8. Imprimir documentos en orden\n"
                    + "9. Salir";

            String entrada = JOptionPane.showInputDialog(null, menuPrincipal, "Menu", JOptionPane.QUESTION_MESSAGE);

            if (entrada == null) {
                break;
            }

            try {
                opcionElegida = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un numero valido.");
                continue;
            }

            switch (opcionElegida) {

                case 1:
                    instalarImpresora(empresa);
                    break;

                case 2:
                    desinstalarImpresora(empresa);
                    break;

                case 3:
                    conectarImpresora(empresa);
                    break;

                case 4:
                    desconectarImpresora(empresa);
                    break;

                case 5:
                    enviarDocumento(deptoVentas, deptoRecursos);
                    break;

                case 6:
                    verImpresoras(empresa);
                    break;

                case 7:
                    verCantidadImpresoras(empresa);
                    break;

                case 8:
                    imprimirDocumentosEnOrden(empresa);
                    break;

                case 9:
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opcion invalida. Intente de nuevo.");
            }
        }
    }

    public static void instalarImpresora(Empresa empresa) {

        String tipoImpresora = JOptionPane.showInputDialog(null,
                "Ingrese el tipo de impresora:\n(laser / cartucho / 3d)",
                "Instalar Impresora", JOptionPane.QUESTION_MESSAGE);

        if (tipoImpresora == null) return;

        String nombreImpresora = JOptionPane.showInputDialog(null,
                "Ingrese el nombre de la impresora:",
                "Instalar Impresora", JOptionPane.QUESTION_MESSAGE);

        if (nombreImpresora == null) return;

        Impresora nuevaImpresora = null;

        if (tipoImpresora.equalsIgnoreCase("laser")) {
            nuevaImpresora = new ImpresoraLaser(nombreImpresora, EstadoImpresora.DESCONECTADA);
        } else if (tipoImpresora.equalsIgnoreCase("cartucho")) {
            nuevaImpresora = new ImpresoraCartucho(nombreImpresora, EstadoImpresora.DESCONECTADA);
        } else if (tipoImpresora.equalsIgnoreCase("3d")) {
            nuevaImpresora = new Impresora3D(nombreImpresora, EstadoImpresora.DESCONECTADA);
        }

        if (nuevaImpresora != null) {
            empresa.getCentroImpresion().getGestorImpresoras().instalarImpresora(nuevaImpresora);
            JOptionPane.showMessageDialog(null, "Impresora '" + nombreImpresora + "' instalada correctamente.");
        } else {
            JOptionPane.showMessageDialog(null, "Tipo de impresora no reconocido. Use: laser, cartucho o 3d");
        }
    }

    public static void desinstalarImpresora(Empresa empresa) {

        String nombreImpresora = JOptionPane.showInputDialog(null,
                "Ingrese el nombre de la impresora a desinstalar:",
                "Desinstalar Impresora", JOptionPane.QUESTION_MESSAGE);

        if (nombreImpresora == null) return;

        empresa.getCentroImpresion().getGestorImpresoras().desinstalarImpresora(nombreImpresora);
        JOptionPane.showMessageDialog(null, "Impresora '" + nombreImpresora + "' desinstalada.");
    }

    public static void conectarImpresora(Empresa empresa) {

        String nombreImpresora = JOptionPane.showInputDialog(null,
                "Ingrese el nombre de la impresora a conectar:",
                "Conectar Impresora", JOptionPane.QUESTION_MESSAGE);

        if (nombreImpresora == null) return;

        empresa.getCentroImpresion().getGestorImpresoras().conectarImpresora(nombreImpresora);
        JOptionPane.showMessageDialog(null, "Impresora '" + nombreImpresora + "' conectada.");
    }

    public static void desconectarImpresora(Empresa empresa) {

        String nombreImpresora = JOptionPane.showInputDialog(null,
                "Ingrese el nombre de la impresora a desconectar:",
                "Desconectar Impresora", JOptionPane.QUESTION_MESSAGE);

        if (nombreImpresora == null) return;

        empresa.getCentroImpresion().getGestorImpresoras().desconectarImpresora(nombreImpresora);
        JOptionPane.showMessageDialog(null, "Impresora '" + nombreImpresora + "' desconectada.");
    }

    public static void enviarDocumento(Departamento deptoVentas, Departamento deptoRecursos) {

        String nombreDepartamento = JOptionPane.showInputDialog(null,
                "Ingrese el departamento que envia el documento:\n(ventas / recursos)",
                "Enviar Documento", JOptionPane.QUESTION_MESSAGE);

        if (nombreDepartamento == null) return;

        String tituloDocumento = JOptionPane.showInputDialog(null,
                "Ingrese el nombre del documento:",
                "Enviar Documento", JOptionPane.QUESTION_MESSAGE);

        if (tituloDocumento == null) return;

        if (nombreDepartamento.equalsIgnoreCase("ventas")) {
            deptoVentas.enviarDocumento(tituloDocumento);
            JOptionPane.showMessageDialog(null, "Documento '" + tituloDocumento + "' enviado desde Ventas.");
        } else if (nombreDepartamento.equalsIgnoreCase("recursos")) {
            deptoRecursos.enviarDocumento(tituloDocumento);
            JOptionPane.showMessageDialog(null, "Documento '" + tituloDocumento + "' enviado desde Recursos.");
        } else {
            JOptionPane.showMessageDialog(null, "Departamento invalido. Use: ventas o recursos");
        }
    }

    public static void verImpresoras(Empresa empresa) {
        String informacion = empresa.getCentroImpresion().getGestorImpresoras().toString();
        JOptionPane.showMessageDialog(null, informacion, "Impresoras Instaladas", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void verCantidadImpresoras(Empresa empresa) {
        String informacion = empresa.getCentroImpresion().getGestorImpresoras().verCantidadImpresoras();
        JOptionPane.showMessageDialog(null, informacion, "Cantidad por categoria", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void imprimirDocumentosEnOrden(Empresa empresa) {
        String resultado = empresa.getCentroImpresion().imprimirDocumentosEnOrden();
        JOptionPane.showMessageDialog(null, resultado, "Impresion en orden", JOptionPane.INFORMATION_MESSAGE);
    }
}