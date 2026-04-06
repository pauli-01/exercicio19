package com.mycompany.ex_19_osmar;
import javax.swing.JOptionPane;
public class Ex_19_osmar {

    public static void main(String[] args) {
        String p = JOptionPane.showInputDialog("escreva uma frase");
        String N = JOptionPane.showInputDialog("quantas vezes ele vai ser digitado");
        int n = Integer.parseInt(N);
        for(int i=0;i<=n;i++)
            System.out.println(i);
        
    }
}
