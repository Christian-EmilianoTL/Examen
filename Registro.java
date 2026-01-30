import java.util.Scanner; 
public class Registro{
    public static void main (String [] args){
    Scanner ingreso = new Scanner(System.in);  
    
        final int edadMinima = 1;

        int personastotales = 0;

        int hombrestotales = 0;
        int ninostotales = 0;
        int jovenestotales = 0;
        int adultostotales = 0;
        int adultosmayores = 0; 
        int adultosjovenes = 0;


        int mujerestotales = 0;
        int ninastotales = 0; 
        int jovenastotales = 0; 
        int adultastotales = 0; 
        int adultasjovenes = 0;
        int adultasmayores = 0;

        char continuar = 's'; 
         while (continuar == 's' || continuar != 'S'){
        System.out.print("Ingrese un sexo: Hombre (H) o Mujer (M): ");
            char sexo = ingreso.next().charAt(0);

            System.out.print("Dime una edad: ");
            int edad = ingreso.nextInt();

            if (edad < edadMinima) {
                System.out.println("Edad no válida");
            } else {
    
                if (edad >= 1 && edad <= 15) {
                    System.out.println("Clasificación: Niño");
                     ninostotales++;
                     ninastotales++;
                } else if (edad >= 16 && edad <= 21) {
                    System.out.println("Clasificación: Adolescente");
                     jovenestotales++;
                     jovenastotales++;
                } else if (edad >= 22 && edad <= 30) {
                    System.out.println("Clasificación: Adulto joven");
                     adultosmayores++; 
                     adultastotales++;
                } else if (edad >= 31 && edad <= 60) {
                    System.out.println("Clasificación: Adulto");
                    adultosjovenes++;
                    adultasjovenes++;
                    System.out.println("Clasificación: Adulto mayor");
                    adultosmayores++;
                    adultasmayores++;
                }


                switch (sexo) {
                    case 'H':
                    case 'h':
                        hombrestotales++;
                        break;

                    case 'M':
                    case 'm':
                        mujerestotales++;
                        break;

                    default:
                        System.out.println("Sexo no válido");
                        break;
                }

                personastotales++;
            }

            System.out.print("¿Desea continuar? (s/n): ");
            continuar = ingreso.next().charAt(0);
        }

        System.out.println("-------Resumen-------");
        System.out.println("Totalidad de personas: " + personastotales);
        System.out.println("Total de hombres: " + hombrestotales);
        System.out.println("Total de niños: "+ ninostotales); 
        System.out.println("Total de jovenes: "+ jovenestotales); 
        System.out.println("Total de adultos: "+ adultostotales); 
        System.out.println("Total de adultos mayores: "+ adultosmayores); 

        System.out.println("Total de mujeres: " + mujerestotales);
        System.out.println("Total de niñas: "+ ninastotales); 
        System.out.println("Total de jovenes: "+ jovenastotales); 
        System.out.println("Total de adultos: "+ adultastotales); 
        System.out.println("Total de adultas mayores: "+ adultasmayores); 


      ingreso.close(); 
    }
}