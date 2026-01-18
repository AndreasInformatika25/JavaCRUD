//Package untuk koneksi ke databse mysql
import java.sql.*;
//Packgae untuk objek form dan isinya
import javax.swing.*;
//Package untuk memanggil class ActionListener dan method
import java.awt.*;
import java.awt.event.*;
//Package untuk merepresentasikan dan memanipulasi warna
import java.awt.Color;

public class form_anggotaJKT48 extends JFrame implements ActionListener {
    //Deklarasi objek
    
    //Label
    JLabel LblkdAngg    = new JLabel("Kode Anggota :");
    JLabel LblNama      = new JLabel("Nama Lengkap :");
    JLabel LblOshi      = new JLabel("Oshimen :");
    JLabel LblJK        = new JLabel("Jenis Kelamin :");
    JLabel LblTglLahir  = new JLabel("Tanggal Lahir :");
    JLabel LblAlamat    = new JLabel("Alamat:");
    JLabel LblTelp      = new JLabel("Nomor Telepon:");
    
    //Text Field & Area
    JTextField txtKdAngg    = new JTextField();
    JTextField txtNama      = new JTextField();
    JTextArea txtAlamat     = new JTextArea();
    JTextField txtTelp      = new JTextField();
    
    //Text Field & Combo Box - TglLahir
    JTextField txtDate  = new JTextField();
    String Mths[] = {
        "Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus", "September", "Oktober", "November", "Desember"
    };
    JComboBox cboMths   = new JComboBox(Mths);
    JTextField txtYear  = new JTextField();
    
    //Radio Button - Oshi
    JRadioButton rbPria     = new JRadioButton("Pria", true);
    JRadioButton rbWanita   = new JRadioButton("Wanita", false);
    ButtonGroup bgJK = new ButtonGroup();
    
    //Combo Box
    String Oshi[] = {
        "JKT48: Angelina Christy", "JKT48: Cynthia Yaputera", "JKT48: Fiony Alveria", "JKT48: Freya Jayawardana", "JKT48: Fritzy Rosmerian",
        "Trainee: Adeline Wijaya", "Trainee: Catherina Vallencia", "Trainee: Victoria Kimberly"
    };
    JComboBox cboOshi = new JComboBox(Oshi);
    
    //Button
    JButton cmdSimpan   = new JButton("SIMPAN");
    JButton cmdUbah     = new JButton("UBAH");
    JButton cmdHapus    = new JButton("HAPUS");
    JButton cmdBersih   = new JButton("BERSIH");
    JButton cmdCari     = new JButton("CARI");
    
    //Menggunakan class ButtonGroup untuk mengelompokkan objek JRadioButton JK
    public static void main(String[] args) {
        new form_anggotaJKT48(); //Konstruktor
    }
    
    public form_anggotaJKT48() {
        this.setSize(550, 380); //Ukuran form (lebar dan tinggi)
        setTitle("Form Anggota JKT48");
        setLocationRelativeTo(null); //Membuat form ke tengah layar
        
        //Berikut kode program untuk desain form
        
        bgJK.add(rbPria); //Agar option button dapat dipilih salah satu
        bgJK.add(rbWanita);
        
        //setBounds (X, Y, Width(lebar), High(tinggi))
        LblkdAngg.setBounds(10, 10, 100, 25);
        LblNama.setBounds(10, 40, 100, 25);
        LblOshi.setBounds(10, 70, 100, 25);
        LblJK.setBounds(10, 100, 100, 25);
        LblTglLahir.setBounds(10, 130, 100, 25);
        LblAlamat.setBounds(10, 160, 100, 25);
        LblTelp.setBounds(10, 225, 100, 25);
        
        //Perintah agar rata kanan
        LblkdAngg.setHorizontalAlignment(JLabel.RIGHT);
        LblNama.setHorizontalAlignment(JLabel.RIGHT);
        LblOshi.setHorizontalAlignment(JLabel.RIGHT);
        LblTglLahir.setHorizontalAlignment(JLabel.RIGHT);
        LblAlamat.setHorizontalAlignment(JLabel.RIGHT);
        LblTelp.setHorizontalAlignment(JLabel.RIGHT);
        
        //Ukuran untuk setiap fills
        txtKdAngg.setBounds(115, 10, 180, 25);
        txtNama.setBounds(115, 40, 180, 25);
        cboOshi.setBounds(115, 70, 180, 25);
        rbPria.setBounds(115, 100, 50, 25);
        rbWanita.setBounds(165, 100, 70, 25);
        txtDate.setBounds(115, 130, 30, 25);
        cboMths.setBounds(148, 130, 95, 25);
        txtYear.setBounds(248, 130, 47, 25);
        txtAlamat.setBounds(115, 160, 180, 60);
        txtAlamat.setLineWrap(true);
        txtAlamat.setWrapStyleWord(true);
        txtAlamat.setBorder(new JTextField().getBorder());
        txtTelp.setBounds(115, 225, 180, 25);
        
        // Tombol
        cmdCari.setBounds(300, 10, 100, 25);
        cmdSimpan.setBounds(50, 280, 100, 25);
        cmdUbah.setBounds(160, 280, 100, 25);
        cmdHapus.setBounds(270, 280, 100, 25);
        cmdBersih.setBounds(380, 280, 100, 25);
        
        //Memberikan warna pada tombol
        Color colorBg = new Color(255, 0, 94);
        Color colorTxt = Color.white;
        
        cmdSimpan.setBackground(colorBg); 
        cmdSimpan.setForeground(colorTxt);
        cmdUbah.setBackground(colorBg);
        cmdUbah.setForeground(colorTxt);
        cmdHapus.setBackground(colorBg);
        cmdHapus.setForeground(colorTxt);
        cmdCari.setBackground(colorBg);
        cmdCari.setForeground(colorTxt);
        cmdBersih.setBackground(colorBg);
        cmdBersih.setForeground(colorTxt);
        this.getContentPane().setLayout(null);
        
        //Menampilkan setiap komponen
        this.getContentPane().add(LblkdAngg);
        this.getContentPane().add(LblNama);
        this.getContentPane().add(LblOshi);
        this.getContentPane().add(LblJK);
        this.getContentPane().add(LblTglLahir);
        this.getContentPane().add(LblAlamat);
        this.getContentPane().add(LblTelp);
        this.getContentPane().add(txtKdAngg);
        this.getContentPane().add(txtNama);
        this.getContentPane().add(txtAlamat);
        this.getContentPane().add(txtTelp);
        this.getContentPane().add(rbPria);
        this.getContentPane().add(rbWanita);
        this.getContentPane().add(cboOshi);
        this.getContentPane().add(cmdSimpan);
        this.getContentPane().add(cmdUbah);
        this.getContentPane().add(cmdHapus);
        this.getContentPane().add(cmdBersih);
        this.getContentPane().add(cmdCari);
        this.getContentPane().add(txtDate);
        this.getContentPane().add(cboMths);
        this.getContentPane().add(txtYear);
        
        //Memanggil method untuk tombol mengerti bahwa tombol tersebut di klik
        cmdSimpan.addActionListener(this);
        cmdUbah.addActionListener(this);
        cmdHapus.addActionListener(this);
        cmdBersih.addActionListener(this);
        cmdCari.addActionListener(this);
        
        //Menonaktifkan tombol
        cmdUbah.setEnabled(false);
        cmdHapus.setEnabled(false);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==txtKdAngg || ae.getSource()==cmdCari) {
            cari();
        }
        if(ae.getSource()==cmdSimpan) {
            simpan();
        }
        if(ae.getSource()==cmdUbah) {
            ubah();
        }
        if(ae.getSource()==cmdHapus) {
            hapus();
        }
        if(ae.getSource()==cmdBersih) {
            bersih();
        }
    }
    
    void simpan() {
        if (txtKdAngg.getText().trim().isEmpty() || 
        txtNama.getText().trim().isEmpty() || 
        txtTelp.getText().trim().isEmpty()) {
        
        JOptionPane.showMessageDialog(null, "Mohon lengkapi semua data!");
        return;
        }
        try{
            Koneksi_MySQL objKoneksi = new Koneksi_MySQL();
            
            Connection conn=objKoneksi.bukaKoneksi();
            Statement St = conn.createStatement();
            
            String vJK = "Wanita";
            if (rbPria.isSelected()) {
                vJK = "Pria";
            }
            
            String year = txtYear.getText();
            String date = txtDate.getText();
            int monthofnumber = cboMths.getSelectedIndex() + 1;
            String tglLahirGabung = year + "-" + monthofnumber + "-" + date;
            
            String Sql = "insert into anggota values ('"+
                    txtKdAngg.getText()+"','"+txtNama.getText()+"','"+
                    cboOshi.getSelectedItem()+"','"+vJK+"','"+tglLahirGabung+"','"+txtAlamat.getText()+"','"+
                    txtTelp.getText()+"')";
            
            int Hasil=St.executeUpdate(Sql);
            if (Hasil>0) {
                JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan");
            }
            conn.close();
            bersih();
        }
        catch (Exception e) {
        }
    }
    
    void ubah(){
        try{
            Koneksi_MySQL objKoneksi = new Koneksi_MySQL();
            Connection conn=objKoneksi.bukaKoneksi();
            Statement St = conn.createStatement();
            //Default jika jenis kelamin tidak dipilih maka ayng tersimpan perempuan
            String vJK = "Wanita";
            if (rbPria.isSelected()) {
                vJK = "Pria";
            }
            
            String year = txtYear.getText();
            String date = txtDate.getText();
            int monthofnumber = cboMths.getSelectedIndex() + 1;
            String tglLahirGabung = year + "-" + monthofnumber + "-" + date;
            
            String Sql = "update anggota SET nama='"+txtNama.getText()+
                    "',oshimen='"+cboOshi.getSelectedItem()+
                    "',jnsKelamin='"+vJK+
                    "',tglLahir='"+tglLahirGabung+
                    "',alamat='"+txtAlamat.getText()+
                    "',telp='"+txtTelp.getText()+
                    "' where kdAngg='"+txtKdAngg.getText()+"'";
            
            int Hasil=St.executeUpdate(Sql);
            if (Hasil>0) {
                JOptionPane.showMessageDialog(null, "Data Berhasil Diubah");
            }
            conn.close();
            bersih();
        }
        catch (Exception e) {
        }
    }
    
    void hapus() {
        try{
            Koneksi_MySQL objKoneksi = new Koneksi_MySQL();
            Connection conn=objKoneksi.bukaKoneksi();
            Statement St = conn.createStatement();
            
            String Sql = "delete from anggota where kdAngg='"+txtKdAngg.getText()+"'";
            
            int Hasil=St.executeUpdate(Sql);
            if (Hasil>0) {
                JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus");
            }
            conn.close();
            bersih();
        }
        catch (Exception e) {
        }
    }
    
    void cari() {
        String vkdAngg = txtKdAngg.getText();
        bersih();
        txtKdAngg.setText(vkdAngg);
        
        if (vkdAngg.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Masukkan ID Anggota yang dicari!");
            return;
        }
        
        //Membuat objek koneksi
        try{
            Koneksi_MySQL objKoneksi = new Koneksi_MySQL();
            
            Connection conn=objKoneksi.bukaKoneksi();
            Statement St = conn.createStatement();
            
            String Sql = "select * from anggota where kdAngg='"+txtKdAngg.getText()+"'";
            
            ResultSet rs = St.executeQuery(Sql);
            
            if(rs.next()){
                txtNama.setText(rs.getString("nama"));
                txtAlamat.setText(rs.getString("alamat"));
                txtTelp.setText(rs.getString("telp"));
                
                if(rs.getString("jnsKelamin").equals("Pria")) {
                    rbPria.setSelected(true);
                } else {
                    rbWanita.setSelected(true);
                }
                
                cboOshi.setSelectedItem(rs.getString("oshimen"));
                
                String tglLahirDB = rs.getString("tglLahir"); // format 2005-12-27
                String[] splitTgl = tglLahirDB.split("-");
                
                txtYear.setText(splitTgl[0]);
                
                int bulanAngka = Integer.parseInt(splitTgl[1]);
                cboMths.setSelectedIndex(bulanAngka - 1); 
                txtDate.setText(splitTgl[2]);
                
                cmdSimpan.setEnabled(false);
                cmdUbah.setEnabled(true);
                cmdHapus.setEnabled(true);
            }
            
            rs.close();
            conn.close();
        }
        catch (Exception e) {
        }
    }
    
    void bersih() {
        txtKdAngg.setText("");
        txtNama.setText("");
        cboOshi.setSelectedIndex(0);
        rbPria.setSelected(true);
        rbWanita.setSelected(false);
        txtDate.setText("");
        cboMths.setSelectedIndex(0);
        txtYear.setText("");
        txtAlamat.setText("");
        txtTelp.setText("");
        
        cmdSimpan.setEnabled(true);
        cmdUbah.setEnabled(false);
        cmdHapus.setEnabled(false);
    }
}
