package sammy;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Dummy implementation for UsuarioService to make the test compile and run
class UsuarioService {
    private java.util.Map<String, String> users = new java.util.HashMap<>();

    public boolean registrarUsuario(String usuario, String contrasena) {
        if (users.containsKey(usuario)) return false;
        users.put(usuario, contrasena);
        return true;
    }

    public boolean iniciarSesion(String usuario, String contrasena) {
        return users.containsKey(usuario) && users.get(usuario).equals(contrasena);
    }

    public boolean cambiarContraseña(String usuario, String nuevaContrasena) {
        if (!users.containsKey(usuario)) return false;
        users.put(usuario, nuevaContrasena);
        return true;
    }

    public boolean eliminarUsuario(String usuario) {
        return users.remove(usuario) != null;
    }

    public int contarUsuarios() {
        return users.size();
    }
}

public class UsuarioServiceTest {

    private UsuarioService usuarioService;

    @BeforeEach
    void setUp() {
        usuarioService = new UsuarioService();
    }

    @Test
    void testRegistrarUsuario() {
        assertTrue(usuarioService.registrarUsuario("juan", "1234"));
        assertFalse(usuarioService.registrarUsuario("juan", "5678")); // Ya existe
    }

    @Test
    void testIniciarSesion() {
        usuarioService.registrarUsuario("maria", "abcd");
        assertTrue(usuarioService.iniciarSesion("maria", "abcd"));
        assertFalse(usuarioService.iniciarSesion("maria", "xyz"));
    }

    @Test
    void testCambiarContraseña() {
        usuarioService.registrarUsuario("pepe", "1234");
        assertTrue(usuarioService.cambiarContraseña("pepe", "5678"));
        assertFalse(usuarioService.cambiarContraseña("noexiste", "123"));
    }

    @Test
    void testEliminarUsuario() {
        usuarioService.registrarUsuario("ana", "pass");
        assertTrue(usuarioService.eliminarUsuario("ana"));
        assertFalse(usuarioService.eliminarUsuario("ana")); // Ya eliminado
    }

    @Test
    void testContarUsuarios() {
        usuarioService.registrarUsuario("u1", "p1");
        usuarioService.registrarUsuario("u2", "p2");
        assertEquals(2, usuarioService.contarUsuarios());
    }
}
