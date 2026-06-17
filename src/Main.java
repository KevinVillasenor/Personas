import java.util.Scanner; //importando la clase Scanner

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in); //creando un objeto Scanner

        //variables
        int hombres = 0;
        int mujeres = 0;
        int menores = 0;
        int mayores = 0;
        int cantidadPersonas;

        //solicitando la cantidad de personas que seran capturadas------------------------------
        System.out.println("cuantas personas deceas registrar: ");
        cantidadPersonas = teclado.nextInt();
        teclado.nextLine();

        Persona[] personas = new Persona[cantidadPersonas];

        //creando el arreglo para guardar personas capturadas
        for(int i = 0; i < cantidadPersonas; i++){
            System.out.println("Nombre: ");//obteniendo nombre
            String nombre = teclado.nextLine();

            System.out.println("Edad: ");//obteniendo edad
            int edad = teclado.nextInt();
            teclado.nextLine();

            System.out.println("Genero: ");//obteniendo genero
            String genero = teclado.nextLine();


            //creando objeto segun genero
            if(genero.equalsIgnoreCase("hombre")){
                personas[i] = new Hombre(nombre, edad, genero);
                hombres++;
            }else if(genero.equalsIgnoreCase("mujer")){
                personas[i] = new Mujer(nombre, edad, genero);
                mujeres++;
            }else{
                System.out.println("Genero no valido");
            }

            //clasificando por edad
            if(edad < 18){
                menores++;
            }else{
                mayores++;
            }
        }

        //imprimiendo en pantalla
        System.out.println("--------------Personas registradas----------------");
        for(Persona p : personas){
            System.out.println(p);
        }

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Total hombres: " + hombres);
        System.out.println("Total mujeres: " + mujeres);
        System.out.println("Total menores: " + menores);
        System.out.println("Total adultos: " + mayores);
    }
}