/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ntxm.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author admin
 */
public class MyConnSingleton {
    private static MyConnSingleton instance;
    private int id;
    private String name;
    private Connection conn;
    
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(MyConnSingleton.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    private MyConnSingleton(){
        try{
            this.conn = DriverManager.getConnection("jdbc:mysql://localhost/quizdb", "root", "root");
        }catch (SQLException ex) {
            Logger.getLogger(MyConnSingleton.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static MyConnSingleton getInstance(){
        if(instance == null)
            instance = new MyConnSingleton();
        return instance;
    }
    
    public Connection connect(){
        return this.conn;
    }
    
    public void close(){
        if (this.conn != null)
            this.close();
    }

    /**
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the conn
     */
    public Connection getConn() {
        return conn;
    }

    /**
     * @param conn the conn to set
     */
    public void setConn(Connection conn) {
        this.conn = conn;
    }
    
}
