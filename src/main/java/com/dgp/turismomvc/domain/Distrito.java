package com.dgp.turismomvc.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.ArrayList;
import java.util.List;

/**
 * Distrito (zona) almacenado en la colección MongoDB "Provincias".
 */
@Document(collection = "Provincias")
public class Distrito {

    @Id
    private String id;

    @Field("distrito_n")
    @Indexed(unique = true)
    private Integer distritoN;

    private String nombre;

    private String provincia;

    @Field("codigo_postal")
    private String codigoPostal;

    private Integer poblacion;

    @Field("bus_paradas_clave")
    private List<String> busParadasClave = new ArrayList<>();

    private List<String> colegios = new ArrayList<>();

    @Field("centros_comerciales")
    private List<String> centrosComerciales = new ArrayList<>();

    private List<String> monumentos = new ArrayList<>();

    private List<String> playas = new ArrayList<>();

    @Field("restaurantes_destacados")
    private List<String> restaurantesDestacados = new ArrayList<>();

    private List<String> hoteles = new ArrayList<>();

    private String descripcion;

    public Distrito() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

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

    public List<String> getBusParadasClave() { return busParadasClave; }
    public void setBusParadasClave(List<String> busParadasClave) { this.busParadasClave = busParadasClave; }

    public List<String> getColegios() { return colegios; }
    public void setColegios(List<String> colegios) { this.colegios = colegios; }

    public List<String> getCentrosComerciales() { return centrosComerciales; }
    public void setCentrosComerciales(List<String> centrosComerciales) { this.centrosComerciales = centrosComerciales; }

    public List<String> getMonumentos() { return monumentos; }
    public void setMonumentos(List<String> monumentos) { this.monumentos = monumentos; }

    public List<String> getPlayas() { return playas; }
    public void setPlayas(List<String> playas) { this.playas = playas; }

    public List<String> getRestaurantesDestacados() { return restaurantesDestacados; }
    public void setRestaurantesDestacados(List<String> restaurantesDestacados) { this.restaurantesDestacados = restaurantesDestacados; }

    public List<String> getHoteles() { return hoteles; }
    public void setHoteles(List<String> hoteles) { this.hoteles = hoteles; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
