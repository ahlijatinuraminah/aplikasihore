/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aplikasimulti;

/**
 *
 * @author Ahlijati Nuraminah
 */
public class AplikasiMulti {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         LoginView login = new LoginView(); //memanggil frame loginview
        login.setLocationRelativeTo(null); //set lokasi di tengah
        login.setVisible(true); //menampilkan loginview
    }
    
}
