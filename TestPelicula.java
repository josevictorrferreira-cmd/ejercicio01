package ejercicio01;

public class TestPelicula {
    public static void  main(String[] args){
        Pelicula pelicula = new Pelicula("Origen", "Cristopher Nolan", 148);

        System.out.println("Datos de la pelicula");
        pelicula.mostrarInformacion();

        pelicula.setTitulo("Interstellar");
        pelicula.setDirector("Chsitopher Nolan");
        try{
            pelicula.setDuracionMinutos(-168);
        }catch (IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println(pelicula);

        System.out.println();
        System.out.println("Titulo: " + pelicula.getTitulo());
        System.out.println("Director: " + pelicula.getDirector());
        System.out.println("Duracion: " + pelicula.getDuracionMinutos());
    }
}
