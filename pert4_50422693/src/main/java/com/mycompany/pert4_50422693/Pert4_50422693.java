/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pert4_50422693;

import com.mycompany.pert4_50422693.view.MahasiswaView;
import javax.swing.SwingUtilities;

public class Pert4_50422693 {

    public static void main(String[] args) {
        // Jalankan GUI di thread EventQueue (standar untuk Swing)
        SwingUtilities.invokeLater(() -> {
            MahasiswaView view = new MahasiswaView();
            view.setVisible(true);
        });
    }
}

