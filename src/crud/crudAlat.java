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
public class crudAlat {
    
    private String database = "perikanan"; 
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/"+database;
    private Connection koneksiDB;
    
    public int var_id_alat; 
    public String var_type_alat, var_nama_alat = null;
    public boolean validasi = false;
    
    public crudAlat (){
        try {
            Driver driverkoneksi = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(driverkoneksi);
            koneksiDB = DriverManager.getConnection(url,username,password);
            System.out.println("Berhasil koneksi");
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, " Terjadi error:\n"+e.getMessage());
        }
    }
    
    public void loadData(JTable tabel, String sql){
        try {
                Statement perintah=koneksiDB.createStatement();
                ResultSet ds=perintah.executeQuery(sql);
                ResultSetMetaData data = ds.getMetaData();
                int kolom = data.getColumnCount();
                DefaultTableModel model=new DefaultTableModel();
                
//                for(int i = 1; i < kolom; i++){
//                    model.addColumn(data.getColumnName(i));
//                }

                model.addColumn("id_alat"); 
                model.addColumn("type_alat");
                model.addColumn("nama_alat");
                model.getDataVector().clear();
                model.fireTableDataChanged();
                while (ds.next()){
                    Object[] baris = new Object[kolom];
                    for(int j = 1; j<= kolom; j++){
                        baris[j-1] = ds.getObject(j);
                    
                    }
                    model.addRow(baris);
                    tabel.setModel(model);
                }
            } catch (Exception e) {
            }
    }
    
    public void simpanAlatPST(int id, String type_alat, String nama_alat){ 
        try {
           String sql = "INSERT INTO alat (id_alat, type_alat, nama_alat) value(?, ?, ?)";
           String cekPrimary = "SELECT * FROM  alat WHERE id_alat='"+id+"'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nType Alat : "+data.getString("type_alat")+
                       "\nNama Alat :"+data.getString("nama_alat");
               JOptionPane.showMessageDialog(null, "ID Alat sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_id_alat = data.getInt("id_alat");
               this.var_type_alat = data.getString("type_alat");
               this.var_nama_alat = data.getString("nama_alat");
           }
           else {
           PreparedStatement perintah = koneksiDB.prepareStatement(sql);
           perintah.setInt(1, id); 
           perintah.setString(2, type_alat);
           perintah.setString(3, nama_alat);
           perintah.executeUpdate();
           JOptionPane.showMessageDialog(null, "Berhasil disimpan");
           
                this.validasi = true;
                this.var_id_alat = id;
                this.var_type_alat = type_alat;
                this.var_nama_alat = nama_alat;
           }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.print(e.getMessage());
        }
        
    }
    
    public void ubahAlatPST(int id, String type_alat, String nama_alat){ 
        try {
            String sqlUbah = "UPDATE alat SET type_alat=?, nama_alat=? WHERE id_alat=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, type_alat);
            ubah.setString(2, nama_alat);
            ubah.setInt(3, id); 
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusAlatPST(int id) { 
        try {
            String sqlHapus = "DELETE FROM alat WHERE id_alat=?";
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
}
