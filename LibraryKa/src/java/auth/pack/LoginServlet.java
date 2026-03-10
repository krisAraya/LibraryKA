package auth.pack;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.pack.User;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        // TODO validar usuario en la base de datos

        if (true) {

            User user = new User();
            user.setName("Kris");

            session = request.getSession();
            session.setAttribute("Name", user.getName());

            response.sendRedirect("BookServlet");

        } else {

            response.sendRedirect("error.jsp");

        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Aquí normalmente se procesaría el login
    }

    @Override
    public String getServletInfo() {
        return "Login servlet";
    }
}