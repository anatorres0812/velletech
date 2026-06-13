package controller;

import dao.UsuarioDAO;

public class LoginController {

    UsuarioDAO dao = new UsuarioDAO();

    public boolean login(String u, String p) {
        return dao.login(u, p);
    }
}