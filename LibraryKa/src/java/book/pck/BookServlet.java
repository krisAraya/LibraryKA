package book.pck;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.pack.Book;

public class BookServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        BookDAO dao = new BookDAO();

        if (action == null) {

            List<Book> books = dao.getAllBooks();
            request.setAttribute("bookList", books);
            request.getRequestDispatcher("books.jsp").forward(request, response);

        } else if (action.equals("Edit")) {

            int id = Integer.parseInt(request.getParameter("bookId"));

            request.setAttribute("Book", dao.getBookById(id));

            request.getRequestDispatcher("CatalogServlet?path=books-form.jsp")
                    .forward(request, response);

        } else if (action.equals("Delete")) {

            int id = Integer.parseInt(request.getParameter("bookId"));
            dao.deleteBook(id);

            response.sendRedirect("BookServlet");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("txtBookId");

        Book book = new Book();

        book.setTitle(request.getParameter("txtTitle"));

        String category = request.getParameter("selCategory");
        String year = request.getParameter("selYear");
        String writer = request.getParameter("selWriter");

        book.setCategory(category == null || category.isEmpty() ? 0 : Integer.parseInt(category));
        book.setYear(year == null || year.isEmpty() ? 0 : Integer.parseInt(year));
        book.setWriter(writer == null || writer.isEmpty() ? 0 : Integer.parseInt(writer));

        book.setImageUrl(request.getParameter("txtImage"));

        BookDAO dao = new BookDAO();

        if (id == null || id.equals("")) {

            dao.insertBook(book);

        } else {

            book.setId(Integer.parseInt(id));
            dao.updateBook(book);

        }

        response.sendRedirect("BookServlet");
    }

    @Override
    public String getServletInfo() {
        return "Book management servlet";
    }
}