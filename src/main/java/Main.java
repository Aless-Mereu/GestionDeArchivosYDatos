import controller.PeticionesController;
import dao.UsuarioDAOImp;
import entities.Usuario;
import entities.Usuarios;
import javax.swing.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        PeticionesController controller = new PeticionesController();

        int option;

        do {
            String menu = """
                ===MENU===
                0. Salir
                1. Exportar cliente a fichero a xml
                2. Importar datos de XML a base de datos
                3. Listar usuarios
                4. Transformar XML a HTML
                5. Capturar datos JSON y guardar en base de datos
                
               
              
                """;

            String input = JOptionPane.showInputDialog(menu);

            option = Integer.parseInt(input);

            switch (option) {

                case 0 -> {
                    System.exit(0);
                }
                case 1 -> {
                    String rutaExportar = JOptionPane.showInputDialog(
                            "Ingrese la ruta del archivo XML:",
                            "src/main/resources/usuarios.xml"
                    );
                    if (rutaExportar != null) {
                        controller.exportarUsuariosAxml(rutaExportar);
                    }
                }

                case 2 ->{
                    String rutaImportar = JOptionPane.showInputDialog(
                            "Ingrese la ruta del archivo XML:",
                            "src/main/resources/usuarios.xml"
                    );
                    if (rutaImportar != null) {
                        controller.importarUsuariosDesdeXml(rutaImportar);
                    }
                }

                case 3 -> controller.listarUsuarios();

                case 4 -> controller.transformarXmlAHtml(
                        "src/main/resources/usuarios.xml",
                        "src/main/resources/transformacion.xsl",
                        "src/main/resources/usuarios.html"
                );

                case 5 -> {
                    String url = JOptionPane.showInputDialog(
                            "Ingrese la direccion url",
                            "https://dummyjson.com/products"
                    );
                    if (url != null) {
                        controller.capturarDatosJson(url);
                    }
                }


            }
        }while (true);


    }

    }

