package didier_proyecto_aula;

import java.util.HashMap;

public class UsuarioService {
    private HashMap<String, String> usuarios = new HashMap<>();

    public boolean registrarUsuario(String username, String password) {
        if (usuarios.containsKey(username)) {
            return false; // Usuario ya existe
        }
        usuarios.put(username, password);
        return true;
    }

    public boolean iniciarSesion(String username, String password) {
        return usuarios.containsKey(username) && usuarios.get(username).equals(password);
    }

    public boolean cambiarContraseña(String username, String nuevaPassword) {
        if (!usuarios.containsKey(username)) {
            return false;
        }
        usuarios.put(username, nuevaPassword);
        return true;
    }

    public boolean eliminarUsuario(String username) {
        if (!usuarios.containsKey(username)) {
            return false;
        }
        usuarios.remove(username);
        return true;
    }

    public int contarUsuarios() {
        return usuarios.size();
    }
}
