package dao;

import java.util.ArrayList;

public interface UsuarioDAO {
    ArrayList<String>obtenerCorreos();
    ArrayList<String>obtenerPerfil(int idPerfil);

}
