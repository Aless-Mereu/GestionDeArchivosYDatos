package dao;

import java.sql.SQLException;
import java.util.ArrayList;

public interface InterfazDAO <T>{

    //Usuarios

    //Todos los metodos que el usuario puede hacer contra DB
    //Todos los metodos de la interfaz son abs sin cuerpo
    //CRUD generico

    boolean insertarDato(T data) throws SQLException;
    ArrayList<T> listarDatos();
    void actualizarDato(T datoNuevo);
    int eliminarDato(int id);
}
