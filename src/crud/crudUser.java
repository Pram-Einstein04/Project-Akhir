/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package crud;

import java.sql.DriverManager;
import java.sql.Driver;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JRDesignViewer;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author LENOVO
 */
public class crudUser {

    private String database = "perikanan"; 
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/" + database;
    private Connection koneksiDB;
    
    public int var_id_user;
    public String var_username, var_password, var_level = null;
    public boolean validasi = false;
    
    public crudUser (){
        try {
            Driver driverkoneksi = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(driverkoneksi);
            koneksiDB = DriverManager.getConnection(url, username, password);
            System.out.println("Berhasil koneksi ke database " + database);
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, "Terjadi error:\n" + e.getMessage());
        }
    }
    
    public void loadData(JTable tabel, String sql){
        try {
            Statement perintah = koneksiDB.createStatement();
            ResultSet ds = perintah.executeQuery(sql);
            ResultSetMetaData data = ds.getMetaData();
            int kolom = data.getColumnCount();
            DefaultTableModel model = new DefaultTableModel();
            
//                for(int i = 1; i < kolom; i++){
//                    model.addColumn(data.getColumnName(i));
//                }

            model.addColumn("ID User"); 
            model.addColumn("Username");
            model.addColumn("Password");
            model.addColumn("Level");
            
            model.getDataVector().clear();
            model.fireTableDataChanged();
            while (ds.next()){
                Object[] baris = new Object[kolom];
                for (int j = 1; j <= kolom; j++){
                    baris[j-1] = ds.getObject(j);
                }
                model.addRow(baris);
                tabel.setModel(model);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void simpanUserPST(int id, String usr, String pass, String lvl){ 
        try {
           String sql = "INSERT INTO users (id_user, username, password, level) VALUES (?, ?, ?, ?)";
           String cekPrimary = "SELECT * FROM users WHERE id_user='" + id + "'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               String isi = "\nUsername : " + data.getString("username") +
                            "\nPassword : " + data.getString("password") +
                            "\nLevel : " + data.getString("level");
               JOptionPane.showMessageDialog(null, "ID User sudah terdaftar" + isi);
               
               this.validasi = true;
               this.var_id_user = data.getInt("id_user");
               this.var_username = data.getString("username");
               this.var_password = data.getString("password");
               this.var_level = data.getString("level");
           } else {
               PreparedStatement perintah = koneksiDB.prepareStatement(sql);
               perintah.setInt(1, id); 
               perintah.setString(2, usr);
               perintah.setString(3, pass);
               perintah.setString(4, lvl);
               perintah.executeUpdate();
               JOptionPane.showMessageDialog(null, "Berhasil disimpan");
               
               this.validasi = true;
               this.var_id_user = id;
               this.var_username = usr;
               this.var_password = pass;
               this.var_level = lvl;
           }
        } catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.print(e.getMessage());
        }
    }
    
    public void ubahUserPST(int id, String usr, String pass, String lvl){ 
        try {
            String sqlUbah = "UPDATE users SET username=?, password=?, level=? WHERE id_user=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, usr);
            ubah.setString(2, pass);
            ubah.setString(3, lvl);
            ubah.setInt(4, id); 
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusUserPST(int id) { 
        try {
            String sqlHapus = "DELETE FROM users WHERE id_user=?";
            PreparedStatement hapus = koneksiDB.prepareStatement(sqlHapus);
            hapus.setInt(1, id); 
            hapus.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void cetakLaporan(String fileLaporan, String SQL){
        try {
            File laporan = new File(fileLaporan);
            JasperDesign designLaporan = JRXmlLoader.load(laporan);
            JRDesignQuery queryLaporan = new JRDesignQuery();
            queryLaporan.setText(SQL);
            designLaporan.setQuery(queryLaporan);
            JasperReport objekLaporan = JasperCompileManager.compileReport(designLaporan);
            JasperPrint objJasperPrint = JasperFillManager.fillReport(objekLaporan, null, this.koneksiDB);
            JasperViewer.viewReport(objJasperPrint, false);
        } catch (Exception e) {
        }
    }
    
    public int getTotalUser() {
        int total = 0;
        try {
            String sql = "SELECT COUNT(*) FROM users";
            Statement st = koneksiDB.createStatement();
            ResultSet rs = st.executeQuery(sql);
            if (rs.next()) {
                total = rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return total;
    }
    
    public boolean login(String usr, String pass) {
    try {
        String sql = "SELECT * FROM users WHERE username=? AND password=?";
        PreparedStatement ps = koneksiDB.prepareStatement(sql);
        ps.setString(1, usr);
        ps.setString(2, pass);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            this.var_id_user = rs.getInt("id_user");
            this.var_username = rs.getString("username");
            this.var_password = rs.getString("password");
            this.var_level = rs.getString("level");
            return true; 
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
    return false; 
}

}
