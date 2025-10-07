package Unidad_1;

import java.io.File;

/**
 *
 * @author Lab3
 */
public class Practica_1 {

    public static void main(String[] args) {
        //Comprobar si el archivo existe
        File archivo = null;
        archivo = new File("archivito.txt");
        System.out.println(archivo.exists());
        System.out.println(archivo.getAbsolutePath());//Regresa la direccion del archivo
        System.out.println(archivo.getAbsoluteFile());
    }
    
}
