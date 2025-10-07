package Unidad_1;

import static Unidad_1.Practica2.escribir;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Lab3
 */
public class Practica2 {

    //Funcion de la clase
    public static void escribir() {
        FileWriter fichero = null;
        PrintWriter pw = null;

        try {
            fichero = new FileWriter("practica.txt", true);
            pw = new PrintWriter(fichero);

            pw.print("Hola mundo");
            
            pw.close();
        } catch (IOException ex) {

        }

    }

    public static void main(String[] args) throws IOException {
        

    }
    public static void leer(){
        try {
            File fichero = null;
            FileReader fr = null;
            Scanner leer = null;
            
            String linea = "";
            
            fichero = new File("practica.txt");
            
            fr = new FileReader(fichero);
            leer = new Scanner(fr);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Practica2.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
