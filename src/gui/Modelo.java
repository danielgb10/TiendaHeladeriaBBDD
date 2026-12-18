package gui;

import java.io.*;
import java.sql.Connection;
import java.util.Properties;

public class Modelo {
    public String ip;
    public String user;
    public String password;
    public String adminPassword;
    public Connection conexion;

    public Modelo() {
        getPropValues();
    }

    public String getIp() {
        return ip;
    }

    public String getUser() {
        return user;
    }

    public String getPassword() {
        return password;
    }

    public String getAdminPassword() {
        return adminPassword;
    }

    public Connection getConexion() {
        return conexion;
    }

    void getPropValues() {
        //coger datos de las variables que almacenan los datos del cuadro del option dialog
        InputStream inputStream = null;
        try {
        Properties prop = new Properties();
        String propFileName = "config.properties";
        inputStream = new FileInputStream(propFileName);

        prop.load(inputStream);
        ip = prop.getProperty("ip");
        user = prop.getProperty("user");
        password = prop.getProperty("pass");
        adminPassword = prop.getProperty("admin");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("Exception " + e);
        } finally {
            if(inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void setPropValues(String ip, String user, String pass, String adminPass) {
        Properties prop = new Properties();
        prop.setProperty("ip", ip);
        prop.setProperty("user", user);
        prop.setProperty("pass", pass);
        prop.setProperty("admin", adminPass);

        OutputStream out = null;
        try {
            out = new FileOutputStream("config.properties");
            prop.store(out, null);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        this.ip = ip;
        this.user = user;
        this.password = pass;
        this.adminPassword = adminPass;
    }
}
