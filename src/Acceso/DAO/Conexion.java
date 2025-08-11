package Acceso.DAO;

import Acceso.DTO.DatosDTO;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.PreparedStatement;


public class Conexion {
    
    private final String DB = "tabla";
    private final String usr = "root";
    private final String pwd = "122406";
    private final String puerto = "3306";
    private final String host = "localhost";

    private final String url = "jdbc:mysql://" + host + ":" + puerto + "/" + DB + "?useSSL=false&serverTimezone=UTC";

    Connection conexion = null;
     private List<DatosDTO> lista = new ArrayList<>();
    
    public void abrirconexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(url, usr, pwd);
        } catch (ClassNotFoundException ex) {

        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void cerrarconexion() {
        try {
            {
                conexion.close();
            }
        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

 public boolean LeerDatos() {
        boolean exito = false;
        try {
            String sql = "SELECT ID, nombre, edad, correo FROM Datos";
            Statement stmt = conexion.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            lista.clear();

            while (rs.next()) {
                DatosDTO dato = new DatosDTO(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getInt("edad"),
                    rs.getString("correo"));
                lista.add(dato);
            }

            rs.close();
            stmt.close();
            exito = true;

        } catch (SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
        return exito;
    }

public boolean GuardarDatos(DatosDTO datosDTO) {
    String sql = "INSERT INTO Datos (nombre, correo, edad) VALUES (?, ?, ?)";

    try {
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setString(1, datosDTO.getNombre());
        stmt.setString(2, datosDTO.getCorreo());
        stmt.setInt(3, datosDTO.getEdad());

        int filasInsertadas = stmt.executeUpdate();
        stmt.close();

        return filasInsertadas > 0;

    } catch (SQLException ex) {
        Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        return false; 
    }
}    
    public boolean ActualizarDatos(DatosDTO datosDTO) {
    String sql = "UPDATE Datos SET nombre = ?, edad = ?, correo = ? WHERE id = ?";
    try {
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setString(1, datosDTO.getNombre());
        stmt.setInt(2, datosDTO.getEdad());
        stmt.setString(3, datosDTO.getCorreo());
        stmt.setInt(4, datosDTO.getId());
        stmt.execute();
    } catch (SQLException ex) {
        Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        return false; 
    }
    return true;
}
    
    public boolean borrarDato(int id) {
    String sql = "DELETE FROM Datos WHERE id = ?";
    try {
        PreparedStatement stmt = conexion.prepareStatement(sql);
        stmt.setInt(1, id);
        stmt.execute();
    } catch (SQLException ex) {
        Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        return false;
    }
    return true;
}

    public List<DatosDTO> Listado() {
        return lista;
    }
}

