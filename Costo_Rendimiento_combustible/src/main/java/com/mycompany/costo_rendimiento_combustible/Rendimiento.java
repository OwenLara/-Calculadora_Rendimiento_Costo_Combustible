
package com.mycompany.costo_rendimiento_combustible;

/**
 *
 * @author Owen Lara
 */
public class Rendimiento {
    
    private double distancia;
    private double rendimiento;
    private double precioLitro;
    private double porcentajeGanancia;

    
    public void setDistancia(double distancia) {
        if (distancia > 0) {
            this.distancia = distancia;
        } else {
            throw new IllegalArgumentException(
                    "La distancia debe ser mayor que cero");
        }
    }

    
    public void setRendimiento(double rendimiento) {
        if (rendimiento > 0) {
            this.rendimiento = rendimiento;
        } else {
            throw new IllegalArgumentException(
                    "El rendimiento debe ser mayor que cero");
        }
    }

    
    public void setPrecioLitro(double precioLitro) {
        if (precioLitro > 0) {
            this.precioLitro = precioLitro;
        } else {
            throw new IllegalArgumentException(
                    "El precio por litro debe ser mayor que cero");
        }
    }

    
    public void setPorcentajeGanancia(double porcentajeGanancia) {
        if (porcentajeGanancia >= 0) {
            this.porcentajeGanancia = porcentajeGanancia;
        } else {
            throw new IllegalArgumentException(
                    "La ganancia no puede ser negativa");
        }
    }

    
    public double getDistancia() {
        return distancia;
    }

    public double getRendimiento() {
        return rendimiento;
    }

    public double getPrecioLitro() {
        return precioLitro;
    }

    public double getPorcentajeGanancia() {
        return porcentajeGanancia;
    }

   
    public double calcularLitros() {
        return distancia / rendimiento;
    }

    
    public double calcularCostoViaje() {
        return calcularLitros() * precioLitro;
    }

    
    public double calcularGanancia() {
        return calcularCostoViaje() * (porcentajeGanancia / 100);
    }

    
    public double calcularTotalEnvio() {
        return calcularCostoViaje() + calcularGanancia();
    }
}
