/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aula3.exercicio19;

/**
 *
 * @author jwern
 */
public class Aula3Exercicio19 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int n = Integer.parseInt(JOptionPane.showInputDialog("Digite o número de vezes:"));
          String frase = JOptionPane.showInputDialog("Digite a frase:");

          for(int i=0; i<n;i++){
            JOptionPane.showMessageDialog(null,"frase: " + frase); 
          }   
    }
    
}
