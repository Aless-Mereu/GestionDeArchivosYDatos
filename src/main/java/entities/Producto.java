package entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Producto {

    private int id;
    @JsonProperty("title")
    private String descripcion;
    @JsonProperty("price")
    private double precio;
    @JsonProperty("stock")
    private int cantidad;
}
