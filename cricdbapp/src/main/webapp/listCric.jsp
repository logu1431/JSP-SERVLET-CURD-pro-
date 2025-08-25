<%@ page import="java.util.*,com.example.Cric" %>
<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Cricket</title>
</head>
<body>
  <h2>Cricket</h2>

  <%
    List<Cric> cricList = (List<Cric>) request.getAttribute("cricList");
    if (cricList == null || cricList.isEmpty()) {
  %>
      <p>No cricket players yet.</p>
  <%
    } else {
  %>
      <table border="1" cellpadding="6" cellspacing="0">
        <tr>
          <th>ID</th><th>Name</th><th>Age</th><th>Role</th>
        </tr>
        <%
          for (Cric s : cricList) {
        %>
            <tr>
              <td><%= s.getId() %></td>
              <td><%= s.getName() %></td>
              <td><%= s.getAge() %></td>
              <td><%= s.getRole() %></td>
            </tr>
        <%
          }
        %>
      </table>
  <%
    }
  %>

  <p>
    <a href="<%= request.getContextPath() %>/addCric.jsp">Add Cricket</a>
    <a href="<%= request.getContextPath() %>/">Home</a>
  </p>
</body>
</html>
