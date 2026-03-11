package com.dgp.turismomvc.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

/**
 * DTO de formulario para crear/editar distritos.
 * Listas en textarea: 1 elemento por línea.
 */
public class DistritoForm {

    @NotNull(message = "El número de distrito es obligatorio.")
    @Min(value = 1, message = "El número de distrito debe ser >= 1.")
    private Integer distritoN;

    @NotBlank(message = "El nombre es obligatorio.")
    private String nombre;

    @NotBlank(message = "La provincia es obligatoria.")
    private String provincia;

    @Pattern(regexp = "\\d{5}", message = "El código postal debe tener 5 dígitos.")
    private String codigoPostal;

    @NotNull(message = "La población es obligatoria.")
    @Min(value = 0, message = "La población debe ser >= 0.")
    private Integer poblacion;

    @NotBlank(message = "La descripción es obligatoria.")
    private String descripcion;

    private String busParadasClaveText;
    private String colegiosText;
    private String centrosComercialesText;
    private String monumentosText;
    private String playasText;
    private String restaurantesDestacadosText;
    private String hotelesText;

    public Integer getDistritoN() { return distritoN; }
    public void setDistritoN(Integer distritoN) { this.distritoN = distritoN; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }

    public String getCodigoPostal() { return codigoPostal; }
    public void setCodigoPostal(String codigoPostal) { this.codigoPostal = codigoPostal; }

    public Integer getPoblacion() { return poblacion; }
    public void setPoblacion(Integer poblacion) { this.poblacion = poblacion; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getBusParadasClaveText() { return busParadasClaveText; }
    public void setBusParadasClaveText(String busParadasClaveText) { this.busParadasClaveText = busParadasClaveText; }

    public String getColegiosText() { return colegiosText; }
    public void setColegiosText(String colegiosText) { this.colegiosText = colegiosText; }

    public String getCentrosComercialesText() { return centrosComercialesText; }
    public void setCentrosComercialesText(String centrosComercialesText) { this.centrosComercialesText = centrosComercialesText; }

    public String getMonumentosText() { return monumentosText; }
    public void setMonumentosText(String monumentosText) { this.monumentosText = monumentosText; }

    public String getPlayasText() { return playasText; }
    public void setPlayasText(String playasText) { this.playasText = playasText; }

    public String getRestaurantesDestacadosText() { return restaurantesDestacadosText; }
    public void setRestaurantesDestacadosText(String restaurantesDestacadosText) { this.restaurantesDestacadosText = restaurantesDestacadosText; }

    public String getHotelesText() { return hotelesText; }
    public void setHotelesText(String hotelesText) { this.hotelesText = hotelesText; }
}
