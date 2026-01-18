//Memanggil package java.sql*;
import java.sql.*;

public class Koneksi_MySQL {
    //Membuat Konstruktor
    public Koneksi_MySQL(){
    }
    public Connection bukaKoneksi() throws SQLException {
        String url, user, pwd, dbn;
        dbn="db_jkt48";
        url="jdbc:mysql://localhost/"+ dbn + "?serverTimezone=UTC";
        user="root";
        pwd="";
        Connection con = null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver"); //mysql-connector-j-9.5.0
            con=DriverManager.getConnection(url,user,pwd);
            System.out.println("Connection Open");
            return con;
        } catch (ClassNotFoundException e) {
            System.out.println("Cound not open connection");
            return null;
        } catch (SQLException e) {
            System.out.println("No Connection Open");
            return null;
        }
    }
}
