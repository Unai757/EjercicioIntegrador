import java.io.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        int numero;
        int contador = 0;
        int suma = 0;
        int media= 0;


        List<Integer> lista = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nombre del archivo: ");
        String archivo = sc.nextLine();
        try (BufferedReader reader = new BufferedReader(new
                FileReader(archivo))) {
            String linea;

            while ((linea = reader.readLine()) != null) {
                try {
                    numero = Integer.parseInt(linea);
                    lista.add(numero);
                    contador++;
                    suma += numero;
                } catch (NumberFormatException e) {
                    System.out.println("No es un numero");
                }
            }
        } catch (IOException e) {
            System.out.println("Ocurrió un error al leer el archivo: " +
                    e.getMessage());
        }
        if (contador > 0) {
            media = suma / contador;
        }
        int contadorMedia = 0;
        for (Integer numerov : lista) {
            if (numerov > media) {
                contadorMedia++;
            }
        }
        int[] arrayNumeros = new int[contadorMedia];
        System.out.println("La media es: " + media);
        int posicion = 0;
        for (Integer numeros : lista) {
            if (numeros > media) {
                arrayNumeros[posicion] = numeros;
                posicion++;
                System.out.println("Numero que ha superado a la media es: " + numeros);
            }

        }
        System.out.println("Como quieres llamar al archivo nuevo");
        String archivo2 = sc.nextLine();
        try (BufferedWriter writer = new BufferedWriter(new
                FileWriter(archivo2, true))) {
         for (Integer numeros : arrayNumeros){
             writer.write(numeros.toString());
             writer.newLine();
         }
        } catch (IOException e) {
            System.out.println("Ocurrió un error al escribir en el archivo: " +
                    e.getMessage());
        }


    }
}