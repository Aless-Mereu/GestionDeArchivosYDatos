package dao;

import database.DBConnection;
import database.SchemeDBUser;
import entities.Usuario;

import java.sql.*;
import java.util.ArrayList;

public class UsuarioDAOImp implements InterfazDAO<Usuario>, UsuarioDAO {
    //ir contra la base de datos
    private Connection connection;
    //statement -> statement.executeUpdate("Insert INTO ksdalksjd")
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;

    public UsuarioDAOImp() {
        connection = DBConnection.getConnection();
    }
    @Override
    public boolean insertarDato(Usuario data) throws SQLException {
        String query = String.format("INSERT INTO %s (%s, %s, %s, %s) VALUES (?, ?, ?, ?)",
                SchemeDBUser.TAB_NAME,
                SchemeDBUser.COL_NAME, SchemeDBUser.COL_MAIL, SchemeDBUser.COL_PHONE, SchemeDBUser.COL_PROFILE);
        preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, data.getNombre());
        preparedStatement.setString(2, data.getMail());
        preparedStatement.setInt(3, data.getTelefono());
        preparedStatement.setInt(4, data.getIdPerfil());
        return preparedStatement.execute();
    }

    @Override
    public ArrayList<Usuario> listarDatos() {
       ArrayList<Usuario> listaUsuarios = new ArrayList<>();
        try {
            preparedStatement = connection.prepareStatement(String.format("SELECT * FROM %s", SchemeDBUser.TAB_NAME));
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                String nombre = resultSet.getString(SchemeDBUser.COL_NAME);
                String mail = resultSet.getString(SchemeDBUser.COL_MAIL);
                int telefono = resultSet.getInt(SchemeDBUser.COL_PHONE);
                int idPerfil = resultSet.getInt(SchemeDBUser.COL_PROFILE);
                listaUsuarios.add(new Usuario(nombre, mail, telefono, idPerfil));
            }
            return listaUsuarios;
        } catch (SQLException e) {
            System.out.println("Error al obtener datos de usuario " + e.getMessage());
        }
        return listaUsuarios;
    }

    @Override
    public void actualizarDato(Usuario datoNuevo) {

    }

    @Override
    public int eliminarDato(int id) {
        String query = String.format("DELETE FROM %s WHERE %s=?", SchemeDBUser.TAB_NAME, SchemeDBUser.COL_ID);
        try {
            preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,id);
            return preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error en la ejecucion de la query");
        }
        return -1;
    }

    @Override
    public ArrayList<String> obtenerCorreos() {
        return null;
    }

    @Override
    public ArrayList<String> obtenerPerfil(int idPerfil) {
        return null;
    }
}
