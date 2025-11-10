package dao;

import database.DBConnection;
import database.SchemeDBProd;
import entities.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductoDaoImp implements InterfazDAO<Producto>{
    //ir contra la base de datos
    private Connection connection;
    //statement -> statement.executeUpdate("Insert INTO ksdalksjd")
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;

    public ProductoDaoImp() {
        connection = DBConnection.getConnection();
    }


    @Override
    public boolean insertarDato(Producto data) throws SQLException {
        String query = String.format("INSERT INTO %s (%s, %s, %s) VALUES (?, ?, ?)",
                SchemeDBProd.TAB_NAME,
                SchemeDBProd.COL_DESCRIPCION, SchemeDBProd.COL_PRECIO, SchemeDBProd.COL_CANTIDAD);
        preparedStatement = connection.prepareStatement(query);
        preparedStatement.setString(1, data.getDescripcion());
        preparedStatement.setDouble(2, data.getPrecio());
        preparedStatement.setInt(3, data.getCantidad());
        return preparedStatement.execute();    }

    @Override
    public ArrayList<Producto> listarDatos() {
        return null;
    }

    @Override
    public void actualizarDato(Producto datoNuevo) {

    }

    @Override
    public int eliminarDato(int id) {
        return 0;
    }
}
