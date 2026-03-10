package book.pck;

import library.pack.DBConnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class getBooksServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            Connection conn = DBConnection.getConnection();

            PreparedStatement ps = conn.prepareStatement("SELECT * FROM Books;");
            ResultSet rs = ps.executeQuery();

            response.setContentType("text/html;charset=UTF-8");

            try (PrintWriter out = response.getWriter()) {

                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<title>Books List</title>");
                out.println("<style>table, th, td {border:1px solid black;border-collapse: collapse;}</style>");
                out.println("</head>");
                out.println("<body>");

                out.println("<h2>Books List</h2>");

                out.println("<table>");
                out.println("<tr>");
                out.println("<th>Title</th>");
                out.println("<th>Category</th>");
                out.println("<th>Year</th>");
                out.println("<th>Writer</th>");
                out.println("</tr>");

                while (rs.next()) {

                    out.println("<tr>");
                    out.println("<td>" + rs.getString("title") + "</td>");
                    out.println("<td>" + rs.getInt("category") + "</td>");
                    out.println("<td>" + rs.getInt("year") + "</td>");
                    out.println("<td>" + rs.getInt("writer") + "</td>");
                    out.println("</tr>");
                }

                out.println("</table>");
                out.println("</body>");
                out.println("</html>");
            }

        } catch (SQLException ex) {
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Books list servlet";
    }
}