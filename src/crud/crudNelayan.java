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
public class crudNelayan {
    
    private String database = "perikanan";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/"+database;
    private Connection koneksiDB;
    
    public int var_id_nelayan;
    public String var_nama, var_umur = null;
    public boolean validasi = false;
    
    public crudNelayan (){
        try {
            Driver driverkoneksi = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(driverkoneksi);
            koneksiDB = DriverManager.getConnection(url,username,password);
            System.out.println("Berhasil koneksi (nelayan)");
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

                model.addColumn("ID Nelayan"); 
                model.addColumn("Nama Nelayan");
                model.addColumn("Umur");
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
    
    public void simpanNelayanPST(int id, String nm, String umur){
        try {
           String sql = "INSERT INTO nelayan (id_nelayan, nama_nelayan, umur) value(?, ?, ?)";
           String cekPrimary = "SELECT * FROM nelayan WHERE id_nelayan='"+id+"'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nNama Nelayan : "+data.getString("nama_nelayan")+
                       "\nUmur :"+data.getString("umur");
               JOptionPane.showMessageDialog(null, "ID Nelayan sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_id_nelayan = data.getInt("id_nelayan");
               this.var_nama = data.getString("nama_nelayan");
               this.var_umur = data.getString("umur");
           }
           else {
           PreparedStatement perintah = koneksiDB.prepareStatement(sql);
           perintah.setInt(1, id);
           perintah.setString(2, nm);
           perintah.setString(3, umur);
           perintah.executeUpdate();
           JOptionPane.showMessageDialog(null, "Berhasil disimpan");
           
                this.validasi = true;
                this.var_id_nelayan = 0;
                this.var_nama = nm;
                this.var_umur = umur;
           }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.print(e.getMessage());
        }
        
    }
    
    public void ubahNelayanPST(int id, String nm, String umur){
        try {
            String sqlUbah = "UPDATE nelayan SET nama_nelayan=?, umur=? WHERE id_nelayan=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, nm);
            ubah.setString(2, umur);
            ubah.setInt(3, id);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusNelayanPST(int id) {
        try {
            String sqlHapus = "DELETE FROM nelayan WHERE id_nelayan=?";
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
    
        public int getTotalNelayan() {
        int total = 0;
        try {
            String sql = "SELECT COUNT(*) FROM nelayan";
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
}
