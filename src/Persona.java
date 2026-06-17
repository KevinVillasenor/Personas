public class Persona {
    //parametros
    private String nombre;
    private int edad;
    private String genero;

    //constructor
    public Persona(String nombre,int edad, String genero){
        this.nombre = nombre;
        this.edad = edad;
        this.genero = genero;
    }

    //metodos
    public void MostrarDatos(){
        System.out.println("nombre: " + this.nombre);
        System.out.println("edad: " + this.edad);
        System.out.println("genero: " + this.genero);
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre +
                ", Edad: " + edad +
                ", Genero: " + genero;
    }

}
