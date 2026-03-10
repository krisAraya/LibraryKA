<%-- 
    Document   : addBook
    Created on : 9 mar 2026, 10:22:07 p. m.
    Author     : 34977
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="container">

<h2>Agregar Libro</h2>

<form action="addBook" method="post">

<input class="form-control" name="name" placeholder="Nombre del libro" required><br>

<input class="form-control" name="category" placeholder="Categoría" required><br>

<input class="form-control" name="year" type="number" placeholder="Año" required><br>

<input class="form-control" name="writer" placeholder="Autor" required><br>

<input class="form-control" name="image" placeholder="URL de imagen"><br>

<button class="btn btn-primary">Guardar</button>

</form>

</body>
</html>
