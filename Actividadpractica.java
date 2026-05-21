import java.util.Scanner;

public class Actividadpractica {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] temperaturas = new double[7];

        ingresarTemperaturas(temperaturas, sc);

        mostrarTemperaturas(temperaturas);

        calcularPromedio(temperaturas);

        temperaturaMayor(temperaturas);

        temperaturaMenor(temperaturas);

        diasCalurosos(temperaturas);

        diasFrios(temperaturas);
    }

    // FUNCIÓN PARA INGRESAR TEMPERATURAS
    public static void ingresarTemperaturas(double[] temperaturas, Scanner entrada) {

        for (int i = 0; i < temperaturas.length; i++) {

            System.out.println("Ingrese la temperatura del día " + (i + 1));

            temperaturas[i] = entrada.nextDouble();
        }
    }

    // FUNCIÓN PARA MOSTRAR TEMPERATURAS
    public static void mostrarTemperaturas(double[] temperaturas) {

        System.out.println("\nTemperaturas registradas:");

        for (int i = 0; i < temperaturas.length; i++) {

            System.out.println(temperaturas[i]);
        }
    }

    // FUNCIÓN PARA PROMEDIO
    public static void calcularPromedio(double[] temperaturas) {

        double suma = 0;

        for (int i = 0; i < temperaturas.length; i++) {

            suma += temperaturas[i];
        }

        double promedio = suma / temperaturas.length;

        System.out.println("\nPromedio: " + promedio);
    }

    // FUNCIÓN TEMPERATURA MAYOR
    public static void temperaturaMayor(double[] temperaturas) {

        double mayor = temperaturas[0];

        for (int i = 0; i < temperaturas.length; i++) {

            if (temperaturas[i] > mayor) {

                mayor = temperaturas[i];
            }
        }

        System.out.println("Temperatura más alta: " + mayor);
    }

    // FUNCIÓN TEMPERATURA MENOR
    public static void temperaturaMenor(double[] temperaturas) {

        double menor = temperaturas[0];

        for (int i = 0; i < temperaturas.length; i++) {

            if (temperaturas[i] < menor) {

                menor = temperaturas[i];
            }
        }

        System.out.println("Temperatura más baja: " + menor);
    }

    // FUNCIÓN DÍAS CALUROSOS
    public static void diasCalurosos(double[] temperaturas) {

        int calurosos = 0;

        for (int i = 0; i < temperaturas.length; i++) {

            if (temperaturas[i] >= 30) {

                calurosos++;
            }
        }

        System.out.println("Días mayores o iguales a 30°: " + calurosos);
    }

    // FUNCIÓN DÍAS FRÍOS
    public static void diasFrios(double[] temperaturas) {

        int frios = 0;

        for (int i = 0; i < temperaturas.length; i++) {

            if (temperaturas[i] < 27) {

                frios++;
            }
        }

        System.out.println("Días menores a 27°: " + frios);
    
    }
    sc.close();
}