<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Student App</title>
</head>
<body>
  <h2>Student App</h2>

<button type="button" id="btnJs">View</button>
<button type="button" id="btnJsAdd">Add</button>
<button type="button" id="btnJsUpdate">Update</button>
<button type="button" id="btnJsDelete">Delete</button>

  <script>
    document.getElementById('btnJs').addEventListener('click', function () {
      window.location.href = '<%= request.getContextPath() %>/cricket';
    });

    document.getElementById('btnJsAdd').addEventListener('click', function () {
      window.location.href = '<%= request.getContextPath() %>/addCric.jsp';
    });

    document.getElementById('btnJsUpdate').addEventListener('click', function () {
      window.location.href = '<%= request.getContextPath() %>/UpdateCric.jsp';
    });

    document.getElementById('btnJsDelete').addEventListener('click', function () {
      window.location.href = '<%= request.getContextPath() %>/deleteCric.jsp';
    });
  </script>
</body>
</html>
