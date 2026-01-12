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
public class crudKapal {
    
    private String database = "perikanan";
    private String username = "root";
    private String password = "";
    private String url = "jdbc:mysql://localhost/"+database;
    private Connection koneksiDB;
    
    public int var_id_kapal; 
    public String var_type, var_sub, var_ukuran = null;
    public boolean validasi = false;
    
    public crudKapal (){
        try {
            Driver driverkoneksi = new com.mysql.cj.jdbc.Driver();
            DriverManager.registerDriver(driverkoneksi);
            koneksiDB = DriverManager.getConnection(url,username,password);
            System.out.println("Berhasil koneksi (kapal)");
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

                model.addColumn("ID Kapal"); 
                model.addColumn("Type Kapal");
                model.addColumn("Sub Kapal");
                model.addColumn("Ukuran Kapal");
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
    
    public void simpanKapalPST(int id, String type, String sub, String ukuran){
        try {
           String sql = "INSERT INTO kapal (id_kapal, type_kapal, sub_kapal, ukuran_kapal) VALUES (?, ?, ?, ?)";
           String cekPrimary = "SELECT * FROM kapal WHERE id_kapal='"+id+"'";
           Statement cekData = koneksiDB.createStatement(); 
           ResultSet data = cekData.executeQuery(cekPrimary);
           if (data.next()){
               
               String isi = "\nType : "+data.getString("type_kapal")+
                       "\nSub :"+data.getString("sub_kapal")+
                       "\nUkuran :"+data.getString("ukuran_kapal");
               JOptionPane.showMessageDialog(null, "ID Kapal sudah terdaftar"+isi);
               
               this.validasi = true;
               this.var_id_kapal = data.getInt("id_kapal");
               this.var_type = data.getString("type_kapal");
               this.var_sub = data.getString("sub_kapal");
               this.var_ukuran = data.getString("ukuran_kapal");
           }
           else {
           PreparedStatement perintah = koneksiDB.prepareStatement(sql);
           perintah.setInt(1, id);
           perintah.setString(2, type);
           perintah.setString(3, sub);
           perintah.setString(4, ukuran);
           perintah.executeUpdate();
           JOptionPane.showMessageDialog(null, "Berhasil disimpan");
           
                this.validasi = true;
                this.var_id_kapal = id;
                this.var_type = type;
                this.var_sub = sub;
                this.var_ukuran = ukuran;
           }
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.out.print(e.getMessage());
        }
        
    }
    
    public void ubahKapalPST(int id, String type, String sub, String ukuran){
        try {
            String sqlUbah = "UPDATE kapal SET type_kapal=?, sub_kapal=?, ukuran_kapal=? WHERE id_kapal=?";
            PreparedStatement ubah = koneksiDB.prepareStatement(sqlUbah);
            ubah.setString(1, type);
            ubah.setString(2, sub);
            ubah.setString(3, ukuran);
            ubah.setInt(4, id);
            ubah.executeUpdate();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void hapusKapalPST(int id) {
        try {
            String sqlHapus = "DELETE FROM kapal WHERE id_kapal=?";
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
    
    public int getTotalKapal() {
        int total = 0;
        try {
            String sql = "SELECT COUNT(*) FROM kapal";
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
