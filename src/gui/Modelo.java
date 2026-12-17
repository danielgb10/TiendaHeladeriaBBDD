package gui;

import java.sql.Connection;

public class Modelo {
    public String ip;
    public String user;
    public String password;
    public String adminPassword;
    public Connection conexion;

    public Modelo(String ip, String user, String password, String adminPassword, Connection conexion) {
        this.ip = ip;
        this.user = user;
        this.password = password;
        this.adminPassword = adminPassword;
        this.conexion = conexion;
    }
}
