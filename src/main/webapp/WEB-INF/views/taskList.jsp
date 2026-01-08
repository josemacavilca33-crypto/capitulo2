<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="edu.cibertec.capitulo2.model.TaskDTO" %>

<html>
    <head>
        <title>Task Board</title>

        <link rel="stylesheet"
              href="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/css/bootstrap.min.css">
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.4.1/jquery.min.js"></script>
        <script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/js/bootstrap.min.js"></script>

        <style>
            .column {
                min-height: 420px;
                padding: 10px;
                border-radius: 6px;
            }
            .task-card {
                cursor: move;
                margin-bottom: 10px;
            }
            .drag-over {
                border: 2px dashed #31708f;
            }
            .badge-counter {
                float: right;
            }
        </style>
    </head>

    <body>

        <%
            List<TaskDTO> list = (List<TaskDTO>) request.getAttribute("list");
            int p = 0, i = 0, c = 0;
            for (TaskDTO t : list) {
                if ("PENDING".equals(t.getStatus())) p++;
                if ("INPROGRESS".equals(t.getStatus())) i++;
                if ("COMPLETE".equals(t.getStatus())) c++;
            }
        %>

        <div class="container">
            <h3>📌 Task Board</h3>
            <a href="taskCreate.do" class="btn btn-primary">➕ Nueva Tarea</a>
            <hr>

            <!-- 🔥 CONTENEDOR AJAX -->
            <div id="boardContainer">

                <div class="row">

                    <!-- PENDING -->
                    <div class="col-md-4">
                        <div class="panel panel-danger column" data-status="PENDING">
                            <div class="panel-heading">
                                PENDING
                                <span class="badge badge-counter"><%=p%></span>
                            </div>
                            <div class="panel-body">
                                <%
                                    for (TaskDTO t : list) {
                                        if ("PENDING".equals(t.getStatus())) {
                                %>
                                <div class="panel panel-danger task-card"
                                     draggable="true"
                                     data-id="<%=t.getId()%>">
                                    <div class="panel-body">
                                        <b><%=t.getTitle()%></b>
                                        <p><%=t.getDescription()%></p>
                                        <button class="btn btn-xs btn-danger btn-delete"
                                                data-id="<%=t.getId()%>">
                                            🗑 Eliminar
                                        </button>
                                    </div>
                                </div>
                                <% }} %>
                            </div>
                        </div>
                    </div>

                    <!-- INPROGRESS -->
                    <div class="col-md-4">
                        <div class="panel panel-warning column" data-status="INPROGRESS">
                            <div class="panel-heading">
                                IN PROGRESS
                                <span class="badge badge-counter"><%=i%></span>
                            </div>
                            <div class="panel-body">
                                <%
                                    for (TaskDTO t : list) {
                                        if ("INPROGRESS".equals(t.getStatus())) {
                                %>
                                <div class="panel panel-warning task-card"
                                     draggable="true"
                                     data-id="<%=t.getId()%>">
                                    <div class="panel-body">
                                        <b><%=t.getTitle()%></b>
                                        <p><%=t.getDescription()%></p>
                                        <button class="btn btn-xs btn-danger btn-delete"
                                                data-id="<%=t.getId()%>">
                                            🗑 Eliminar
                                        </button>
                                    </div>
                                </div>
                                <% }} %>
                            </div>
                        </div>
                    </div>

                    <!-- COMPLETE -->
                    <div class="col-md-4">
                        <div class="panel panel-success column" data-status="COMPLETE">
                            <div class="panel-heading">
                                COMPLETE
                                <span class="badge badge-counter"><%=c%></span>
                            </div>
                            <div class="panel-body">
                                <%
                                    for (TaskDTO t : list) {
                                        if ("COMPLETE".equals(t.getStatus())) {
                                %>
                                <div class="panel panel-success task-card"
                                     draggable="true"
                                     data-id="<%=t.getId()%>">
                                    <div class="panel-body">
                                        <b><%=t.getTitle()%></b>
                                        <p><%=t.getDescription()%></p>
                                        <button class="btn btn-xs btn-danger btn-delete"
                                                data-id="<%=t.getId()%>">
                                            🗑 Eliminar
                                        </button>
                                    </div>
                                </div>
                                <% }} %>
                            </div>
                        </div>
                    </div>

                </div>
            </div>
        </div>

        <script>
            let draggedId = null;

            $(document).on("dragstart", ".task-card", function (e) {
                draggedId = $(this).data("id");
                e.originalEvent.dataTransfer.setData("text/plain", ""); // 🔥 OBLIGATORIO
            });

            $(document).on("dragover", ".column", function (e) {
                e.preventDefault();
                $(this).addClass("drag-over");
            });

            $(document).on("dragleave", ".column", function () {
                $(this).removeClass("drag-over");
            });

            $(document).on("drop", ".column", function (e) {
                e.preventDefault();
                $(this).removeClass("drag-over");

                let status = $(this).data("status");
                console.log({draggedId, status});
                $.ajax({
                    url: "taskUpdateStatus.do",
                    type: "POST",
                    data: {
                        id: draggedId,
                        status: status
                    },
                    success: function () {
                        reloadBoard();
                    }
                });
            });

            // 🗑 ELIMINAR
            $(document).on("click", ".btn-delete", function () {
                if (!confirm("¿Eliminar esta tarea?"))
                    return;

                let id = $(this).data("id");

                $.ajax({
                    url: "taskDelete.do",
                    type: "POST",
                    data: {id: id},
                    success: function () {
                        reloadBoard();
                    }
                });
            });

            // 🔁 RECARGA REAL
            function reloadBoard() {
                $("#boardContainer").load("taskBoard.do #boardContainer > *");
            }
        </script>


    </body>
</html>
