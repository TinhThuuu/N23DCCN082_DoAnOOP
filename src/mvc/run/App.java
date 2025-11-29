/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mvc.run;

import java.awt.EventQueue;
import mvc.view.HomeFrm;

/**
 *
 * @author hoang
 */
public class App {
    public static void main(String[] args) {
        // Tất cả các tác vụ liên quan đến Swing UI nên được thực hiện
        // trên Event Dispatch Thread (EDT) để đảm bảo an toàn luồng.
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Tạo một đối tượng của HomeFrm và hiển thị nó
                HomeFrm homeFrm = new HomeFrm();
                homeFrm.setVisible(true);
            }
        });
    }
}
