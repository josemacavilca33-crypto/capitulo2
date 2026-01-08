<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="mvc" uri="http://www.springframework.org/tags/form" %>

<html>
    <head>
        <title>Nueva Tarea</title>

        <link rel="stylesheet"
              href="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/css/bootstrap.min.css">
    </head>

    <body>
        <div class="container">
            <h3>➕ Nueva Tarea</h3>
            <mvc:form modelAttribute="taskBean" action="taskSave.do" method="post">
                <div class="form-group">
                    <mvc:label path="title">Título</mvc:label>
                    <mvc:input path="title"
                               cssClass="form-control"
                               cssErrorClass="form-control formFieldError"/>
                    <mvc:errors path="title" cssClass="text-danger"/>
                </div>

                <div class="form-group">
                    <mvc:label path="description">Descripción</mvc:label>
                    <mvc:textarea path="description"
                                  cssClass="form-control"
                                  cssErrorClass="form-control formFieldError"/>
                    <mvc:errors path="description" cssClass="text-danger"/>
                </div>

                <button type="submit" class="btn btn-success">Guardar</button>
                <a href="taskAccion.do" class="btn btn-default">Cancelar</a>

            </mvc:form>
        </div>
    </body>
</html>
