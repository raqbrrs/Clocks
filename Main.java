/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package q3;

/**
 *
 * @author Raquel Barros
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Clock br = new BR();
        br.setSecond(0);
        br.setHour(25);
        br.setMinute(0);
        
        
        System.out.println(br.getTime());
        System.out.println(new US().convert(br));
                }
    
}
