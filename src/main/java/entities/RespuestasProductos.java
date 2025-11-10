package entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class RespuestasProductos {
    @JsonProperty("products")
    private List<Producto> productos;
    private int total;
    private int skip;
    private int limit;
}
