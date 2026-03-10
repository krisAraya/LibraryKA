package book.pck;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class CatalogServlet extends HttpServlet {

   @Override
protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    CatalogDAO catalogDao = new CatalogDAO();
    String path = request.getParameter("path");

    try {

        request.setAttribute("CategoryList", catalogDao.getCatalog("Category"));
        request.setAttribute("WriterList", catalogDao.getCatalog("Writer"));
        request.setAttribute("YearList", catalogDao.getCatalog("Year"));

    } catch (Exception e) {

        e.printStackTrace();

    }

    request.getRequestDispatcher(path).forward(request, response);
}
}
