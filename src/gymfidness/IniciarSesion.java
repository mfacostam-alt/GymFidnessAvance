
package gymfidness;

import java.util.Scanner;

public class IniciarSesion {

    private String usuario;
    private String contrasenna;

    public IniciarSesion() {

    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasenna() {
        return contrasenna;
    }

    public void setContrasenna(String contrasenna) {
        this.contrasenna = contrasenna;
    }

    public void mostrarUsuario() throws ErrorP {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("\nIngrese su nombre de usuario: ");
        this.usuario = scanner.nextLine().trim();
        
        System.out.print("Ingrese su contrasenna: ");
        this.contrasenna = scanner.nextLine().trim();
        
        //Si ingresa el usuario Alex y la contraseña 1234, se lanzará una excepción
        if (this.usuario.equalsIgnoreCase("alex") && this.contrasenna.equals("1234")) {
            throw new ErrorP("Acceso restringido para el usuario");
        }
    }
}

