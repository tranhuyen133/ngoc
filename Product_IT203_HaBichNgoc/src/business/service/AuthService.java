package business.service;

import business.dao.UserDAO;
import entity.User;

public class AuthService {

    UserDAO dao = new UserDAO();

    public void register(User u) throws Exception {

        if (!u.getEmail().contains("@")) {
            System.out.println("Email sai");
            return;
        }

        dao.register(u);
    }

    public User login(String email, String pass) throws Exception {
        return dao.login(email, pass);
    }
}

