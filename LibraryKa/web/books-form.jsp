<%@page import="java.util.List"%>
<%@page import="model.pack.Catalog"%>
<%@page import="model.pack.Book"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">
    <title>Books Form</title>
</head>

<body>

<div class="container text-center mt-5">

<%
Book book = (Book) request.getAttribute("Book");

List<Catalog> categoryList = (List<Catalog>) request.getAttribute("CategoryList");
List<Catalog> writerList = (List<Catalog>) request.getAttribute("WriterList");
List<Catalog> yearList = (List<Catalog>) request.getAttribute("YearList");
%>

<h1><%= (book == null) ? "Create new book" : "Modify book" %></h1>

<div class="card mx-auto" style="width: 20rem;">
<div class="card-body">

<form method="POST" action="BookServlet">

<input type="hidden" name="txtBookId"
value="<%= (book == null) ? "" : book.getId() %>">

<div class="form-floating mb-3">

<input class="form-control"
type="text"
name="txtTitle"
id="txtTitle"
value="<%= (book == null) ? "" : book.getTitle() %>"
placeholder="Title">

<label for="txtTitle">Title</label>

</div>


<div class="form-floating mb-3">

<input class="form-control"
type="text"
name="txtImage"
id="txtImage"
value="<%= (book == null) ? "" : book.getImageUrl() %>"
placeholder="Image URL">

<label for="txtImage">Image URL</label>

</div>


<div class="form-floating mb-3">

<select class="form-select" name="selCategory">

<% if(categoryList != null){ 
   for (Catalog cat : categoryList) { %>

<option value="<%=cat.getId()%>"
<%= (book == null) ? "" :
(cat.getId() == book.getCategory()) ? "selected" : "" %>>

<%=cat.getDescription()%>

</option>

<% } } %>

</select>

<label>Category</label>

</div>


<div class="form-floating mb-3">

<select class="form-select" name="selWriter">

<% if(writerList != null){ 
   for (Catalog cat : writerList) { %>

<option value="<%=cat.getId()%>"
<%= (book == null) ? "" :
(cat.getId() == book.getWriter()) ? "selected" : "" %>>

<%=cat.getDescription()%>

</option>

<% } } %>

</select>

<label>Writer</label>

</div>


<div class="form-floating mb-3">

<select class="form-select" name="selYear">

<% if(yearList != null){ 
   for (Catalog cat : yearList) { %>

<option value="<%=cat.getId()%>"
<%= (book == null) ? "" :
(cat.getId() == book.getYear()) ? "selected" : "" %>>

<%=cat.getDescription()%>

</option>

<% } } %>

</select>

<label>Year</label>

</div>


<button class="btn btn-primary" type="submit">
<%= (book == null) ? "Save" : "Modify" %>
</button>

</form>

</div>
</div>

</div>

</body>
</html>