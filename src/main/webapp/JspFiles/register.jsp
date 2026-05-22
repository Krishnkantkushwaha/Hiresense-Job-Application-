<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title><%=application.getAttribute("appName") %></title>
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
    <script>
    function showSpinner()
    {
    	document.querySelector(".btn-login").disabled=true;
    	document.getElementById("lodingSpinner").classList.remove("d-none");
    }
    
    </script>
</head>
<body>
<%@ include file="../includes/header.jsp" %>

<!-- Registration content start here -->
    <div class="login-container">
      <div class="login-card shadow">
        <h3 class="text-center">Create Your Account</h3>
        <div id="loadingSpinner" class="text-center d-none mt-3">
        <div class="spinner-border text-light">
        </div>
        <p class="mt-2">sending OTP, Please Wait...</p>
        </div>
        <form action="../SendRegisterOTPServlet" method="post" onsubmit="showSpinner()">
          <div class="mb-3">
            <input
              type="text"
              name="name"
              class="form-control"
              placeholder="Full name"
              required
            />
          </div>

          <div class="mb-3">
            <input
              type="email"
              name="emailid"
              class="form-control"
              placeholder="email id"
              required
            />
          </div>

          <div class="mb-3">
            <input
              type="password"
              name="pass"
              class="form-control"
              placeholder="password"
              required
            />
          </div>
          <div class="mb-3">
            <select name="role" class="form-select">
              <option value="" disabled selected>Select an option</option>
              <option value="user">Job Seeker</option>
              <option value="employer">Employer</option>
            </select>
          </div>
          <button type="submit" class="btn btn-login mt-2">Register</button>
        </form>
        <div class="text-center mt-3">
          <small >Already have an account?
            <a href="login.jsp" class="text-warning">Login</a></small
          >
        </div>
      </div>
    </div>
    <!-- Registration content end here -->
    <% if("true".equals(request.getParameter("showOtp"))){ %>
    	<div class=" modal fade show" id="otp_modal" style="display:block" aria-modal="true" role="dialog">
    	<div class=" modal-dialog modal-dialog-centered">
    	<div class="modal-content bg-dark text-white">
    	<div class="modal-header">
    	<h5 class="modal-title">Enter OTP Sent to your email</h5>
    	<button type="button" class="btn-close btn-close-white" aria-label="close"  onclick="window.location.href='register.jsp'"></button>
    	</div>
    	<form action="../VerifyRegisterOTPServlet" method="post">
    	<div class="modal-body">
    	<% 
    	System.out.println("message of valid or invalid "+request.getParameter("error"));
    	if("invalid".equals(request.getParameter("error"))){ %>
    	<div class="alert alert-danger text-center py-1">Invalid OTP. please try Again!</div>
    	<%} %>
    	<input type="text" name="otp" class="form-control mt-2" placeholder="Enter Otp" required/>
    	
    	</div>
    	<div class="modal-footer">
    	<button type="submit" class="btn btn-success w-100">Verify & Register</button>
    	</div>
    </form>
   </div>
  </div>
</div>
    	<script>
    	document.body.classList.add("modal-open");
    	</script>
    <%} %>

<%@ include file="../includes/footer.jsp" %>
<script
      src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"
      integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q"
      crossorigin="anonymous"
    ></script>
</body>
</html>