<%@page import="java.util.List"%>
<%@page import="model.pack.Book"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">

    <title>Books List</title>
</head>

<body>

<div class="container mt-5">

<h1>Books List</h1>

<a class="btn btn-primary mb-3" href="CatalogServlet?path=books-form.jsp">Add Book</a>

<%
List<Book> bookList = (List<Book>) request.getAttribute("bookList");
%>

<table class="table table-bordered">

<thead class="table-dark">
<tr>
<th>ID</th>
<th>Title</th>
<th>Category</th>
<th>Year</th>
<th>Writer</th>
<th>Actions</th>
</tr>
</thead>

<tbody>

<% if(bookList != null){ %>

<% for(Book book : bookList){ %>

<tr>

<td><%=book.getId()%></td>

<td><%=book.getTitle()%></td>

<td><%=book.getCategoryName()%></td>

<td><%=book.getYearName()%></td>

<td><%=book.getWriterName()%></td>

<td>

<a class="btn btn-warning btn-sm"
   href="BookServlet?action=Edit&bookId=<%=book.getId()%>">Edit</a>

<a class="btn btn-danger btn-sm"
href="BookServlet?action=Delete&bookId=<%=book.getId()%>">Delete</a>

</td>

</tr>

<% } %>

<% } %>

</tbody>

</table>

</div>

</body>
</html>