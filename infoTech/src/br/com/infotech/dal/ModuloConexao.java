/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.infotech.dal;

import java.sql.*;

/**
 *
 * @author GabrielNatPr0
 */
public class ModuloConexao {
    public static Connection connection = null;
    
    String driver = "com.mysql.jdbc.Driver";
    String url = "jdbc:mysql://endereço";
    String user = "root";
    String password = "";
}
