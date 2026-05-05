import java.util.ArrayList;


public class RegistroDisquera {

    // 2. Estructura de la Clase
    private static RegistroDisquera instance=null; // Instancia unica
    ArrayList<String> Artistas = new ArrayList<>();

    private RegistroDisquera(){}

    public static RegistroDisquera getInstance(){
        if(instance == null)
            instance = new RegistroDisquera();
        return instance;
    }

    // 3.Comportamiento
    public void registrarArtista(String nombre){
        Artistas.add(nombre);
    }

    public void mostrarArtistas(){
        for(int i=0;i<Artistas.size();i++){
            System.out.println(Artistas.get(i));
        }
    }


    // 4. Prueba en la clase Main
    public static void main(String[] args) {
        RegistroDisquera departamentoMarketing = RegistroDisquera.getInstance();
        RegistroDisquera departamentoProduccion = RegistroDisquera.getInstance();

        departamentoMarketing.registrarArtista("Dua Lipa");
        departamentoMarketing.registrarArtista("The Weeknd");

        departamentoProduccion.registrarArtista("Rosalía");

        departamentoMarketing.mostrarArtistas();

        System.out.println(departamentoMarketing ==  departamentoProduccion);
    }


}
