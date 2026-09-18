package com.mycompany.pruebaprocesadorproductos;

public class ProcesadorProductos {

    public double preciobase;
    public int diascaducidad, categoria, respuesta;
    public boolean organico;
    public boolean importado;
    public boolean television;

    public double getPreciobase() {
        return preciobase;
    }

    public void setPreciobase(double preciobase) {
        this.preciobase = preciobase;
    }

    public int getDiascaducidad() {
        return diascaducidad;
    }

    public void setDiascaducidad(int diascaducidad) {
        this.diascaducidad = diascaducidad;
    }

    public boolean isOrganico() {
        return organico;
    }

    public void setOrganico(boolean organico) {
        this.organico = organico;
    }

    public boolean isImportado() {
        return importado;
    }

    public void setImportado(boolean importado) {
        this.importado = importado;
    }

    public boolean isTelevision() {
        return television;
    }

    public void setTelevision(boolean television) {
        this.television = television;
    }

    public int getCategoria() {
        return categoria;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }

    public void categorizaProducto() {

        if (organico == true || (importado == true && organico == false && television == true)) {

            System.out.println("#Delicatessen");

        }

        if (preciobase > 20 && organico == false && (importado == true || television == true)) {

            System.out.println("#Premium");

        }

        if (organico == false && importado == false && television && false && diascaducidad < 7) {

            System.out.println("#Basico");

        }

        if (organico == false && importado == false && television == false) {

            System.out.println("#Residuo-cero");

        }

    }

}
