package controller;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import dao.ProductoDaoImp;
import dao.UsuarioDAOImp;
import entities.Producto;
import entities.RespuestasProductos;
import entities.Usuario;
import entities.Usuarios;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class PeticionesController {

    //*************METODOS DE BASE DE DATOS***************

    /*la capa logica pero no contra la base de datos
    si un usuario se registra -> como actuar ante un error producido por elementos
    externos
    mandar un correo electronico a todos los elementos
    extraer todos los datos de la base de datos*/

    private UsuarioDAOImp usuarioDAOImp;

    public PeticionesController() {
        usuarioDAOImp = new UsuarioDAOImp();
    }

    public void insertarUsuario(Usuario usuario) {
        // intentar insertar un usuario
        //si tengo un error en el correo
        // pido nuevamente el correo y lo intento agregar nuevamente

        Scanner sc = new Scanner(System.in);
        boolean fallo = false;
        String correo;

        do {
            try {
                usuarioDAOImp.insertarDato(usuario);
            } catch (SQLException e) {
                System.out.println("Error, correo duplicado");
                System.out.println("PPor favor, introduzca un nuevo correo");
                fallo = true;
                correo = sc.next();
                usuario.setMail(correo);

            }
        } while (fallo);
        System.out.println("Usuario creado exitosamente");

    }

    public void eliminarUsuario(int id) {
        //la logica
        //quiere borrar tambien los documentos asociados usuario con id
        int rows = usuarioDAOImp.eliminarDato(id);
        if (rows > 1) {
            System.out.println("Usuarios eliminados exitosamente");
        } else if (rows == 1) {
            System.out.println("Usuario eliminado exitosamente");
        } else if (rows == 0) {
            System.out.println("No se encontro usuario con ese id");
        } else {
            System.out.println("Fallo en el proceso de eliminar usuario");
        }
    }

    public void actualiarDatos(String nombre) {
        // DAO -> busqueda por nombre
        // pidiendo de uno en uno el nuevo correo
        // DAO de uno en uno -> actualizar por nombre
    }

    //Metodo para OBTENER la lista de usuarios (reutilizable)

    public List<Usuario> obtenerUsuarios() {
        return usuarioDAOImp.listarDatos();
    }

    //Metodo para LISTAR/MOSTRAR los usuarios por consola
    public void listarUsuarios() {
        // System.out.println("Quieres listar todos los datos o solo alguno");
        List<Usuario> usuarios = obtenerUsuarios();
        if (usuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados");
            return;
        }
        for (Usuario item : usuarioDAOImp.listarDatos()) {
            item.mostrarDatos();
        }
    }

    //***********METODOS PARA EXPORTAR/IMPORTAR DATOS A/DE XML/JSON********
    public void exportarUsuariosAxml(String rutaArchivo) {
        List<Usuario> listaUsuarios = obtenerUsuarios();
        if (listaUsuarios.isEmpty()) {
            System.out.println("No hay usuarios registrados");
            return;
        }

        try {
            JAXBContext jaxbContext = JAXBContext.newInstance(Usuarios.class);
            Marshaller marshaller = jaxbContext.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);

            Usuarios usuariosWrapper = new Usuarios(listaUsuarios);
            marshaller.marshal(usuariosWrapper, new File(rutaArchivo));

            System.out.println("XML generado correctamente en: " + rutaArchivo);
            System.out.println(" Total usuarios exportados : " + listaUsuarios.size());

        } catch (JAXBException e) {
            System.out.println("Error al exportar a XML " + e.getMessage() + " " + rutaArchivo);
            throw new RuntimeException(e);
        }
    }

    /**
     * Importa usuarios desde un archivo XML e inserta en la base de datos
     */
    public void importarUsuariosDesdeXml(String rutaArchivo) {
        try {
            JAXBContext jaxbContext = JAXBContext.newInstance(Usuarios.class);
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();

            File archivoXml = new File(rutaArchivo);

            // Si el archivo no existe en la ruta dada, intentar buscarlo en resources
            if (!archivoXml.exists()) {
                System.out.println("⚠ Buscando en resources...");
                java.net.URL resourceUrl = getClass().getClassLoader().getResource(rutaArchivo);

                if (resourceUrl != null) {
                    archivoXml = new File(resourceUrl.getFile());
                } else {
                    System.out.println("✗ El archivo no existe: " + rutaArchivo);
                    System.out.println("✗ Ruta intentada: " + archivoXml.getAbsolutePath());
                    return;
                }
            }

            System.out.println("✓ Leyendo archivo: " + archivoXml.getAbsolutePath());

            Usuarios usuarios = (Usuarios) unmarshaller.unmarshal(archivoXml);

            if (usuarios.getLista() == null || usuarios.getLista().isEmpty()) {
                System.out.println("✗ No se encontraron usuarios en el XML.");
                return;
            }

            // Insertar en la base de datos
            int insertados = 0;
            int errores = 0;

            List<Usuario> listaUsuarios = usuarios.getLista();

            for (Usuario usuario : listaUsuarios) {
                try {
                    usuarioDAOImp.insertarDato(usuario);
                    insertados++;
                    System.out.println("✓ Usuario insertado: " + usuario.getNombre());
                } catch (SQLException e) {
                    errores++;
                    System.out.println("✗ Error al insertar: " + usuario.getNombre() + " - " + e.getMessage());
                }
            }

            // Resumen
            System.out.println("\n=== RESUMEN DE IMPORTACIÓN ===");
            System.out.println("Total usuarios en XML: " + listaUsuarios.size());
            System.out.println("Insertados correctamente: " + insertados);
            System.out.println("Errores: " + errores);

        } catch (JAXBException e) {
            System.out.println("✗ Error al leer el XML: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Transforma el archivo XML a HTML usando XSLT
     */
    public void transformarXmlAHtml(String archivoXml, String archivoXsl, String archivoHtml) {
        try {
            javax.xml.transform.TransformerFactory factory =
                    javax.xml.transform.TransformerFactory.newInstance();

            javax.xml.transform.Source xslt =
                    new javax.xml.transform.stream.StreamSource(new File(archivoXsl));

            javax.xml.transform.Transformer transformer = factory.newTransformer(xslt);

            javax.xml.transform.Source xml =
                    new javax.xml.transform.stream.StreamSource(new File(archivoXml));

            javax.xml.transform.Result html =
                    new javax.xml.transform.stream.StreamResult(new File(archivoHtml));

            transformer.transform(xml, html);

            System.out.println("✓ HTML generado exitosamente: " + archivoHtml);

        } catch (Exception e) {
            System.out.println("✗ Error al transformar XML a HTML: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Captura los datos del JSON del API de dummyjson y los guarda enn una tabla de la base de datos
     */

    public void capturarDatosJson(String urlString) {

        //Captura el json
        ObjectMapper objectMapper = new ObjectMapper();
        //inserta los datos en la base de datos
        int insertados = 0;
        int errores = 0;
        RespuestasProductos respuestasProductos = null;
        try {
            URL url = new URL(urlString);
           respuestasProductos = objectMapper.readValue(url, RespuestasProductos.class);
            for(Producto item: respuestasProductos.getProductos()){
                try {
                    ProductoDaoImp productoDaoImp = new ProductoDaoImp();
                    productoDaoImp.insertarDato(item);
                    insertados++;
                    System.out.println("✓ Usuario insertado: " + item.getDescripcion());
                } catch (SQLException e) {
                    errores++;
                    System.out.println("✗ Error al insertar: " + item.getDescripcion() + " - " + e.getMessage());
                }
            }
        } catch (MalformedURLException e) {
            System.out.println("Error en la URL indicada");;
        } catch (StreamReadException e) {
            System.out.println("Error en la lectura. No es un JSON");
        } catch (DatabindException e) {
            System.out.println("Error en el mapeado del JSON");;
        } catch (IOException e) {
            System.out.println("Error en la conexon de red");
        }

        // Resumen
        System.out.println("\n=== RESUMEN DE IMPORTACIÓN ===");
        System.out.println("Total usuarios en json: " + (respuestasProductos != null ? respuestasProductos.getProductos().size() : 0) );
        System.out.println("Insertados correctamente: " + insertados);
        System.out.println("Errores: " + errores);









    }














}
