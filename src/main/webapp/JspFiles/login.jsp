<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title> Login <%=application.getAttribute("appName") %></title>
<link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr"
      crossorigin="anonymous"
    />
    <!-- font awesome cdn link start -->
    <script
      src="https://kit.fontawesome.com/6dc415f0d4.js" crossorigin="anonymous"
    ></script>
    <!-- font awesome link end -->
    
    <link rel="stylesheet" href="<%= request.getContextPath() %>/CSS/style.css" type="text/css" />
</head>
<body>
<%@ include file="../includes/header.jsp" %>


<div class="login-container">
      <div class="login-card shadow">
        <h3 class="text-center mb-4">Welcome Back</h3>
        <%
        String error=(String)request.getAttribute("error");
        if(error!=null){%> 
        <div class="alert alert-danger text-center py-1"><%= error %></div>
        <%}
        String reg=request.getParameter("registered");
        if("true".equals(reg)){%>
         <div class="alert alert-success text-center py-1">☑️ Successfully Registered</div>
        
        <%} %>
        
        <form action="../LoginServlet" method="post">         
          <div class="mb-3">
            <input
              type="email"
              name="emailtxt"
              class="form-control"
              placeholder="email"
              required
            />
          </div>
          <div  class="mb-3">
            <input
              type="password"
              name="pass"
              class="form-control"
              placeholder="password"
              required
            />
          </div>
          <button type="submit" class="btn btn-login mt-2">Login</button>
          <div class="text-center mt-3">
            <small
              >Don't have an account
              <a href="register.jsp" class="text-warning">Go To Register</a></small >
          </div>
        </form>
      </div>
    </div>

<%@ include file="../includes/footer.jsp" %>
<script
      src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"
      integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q"
      crossorigin="anonymous"
    ></script>
</body>
</html>