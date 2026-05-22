<!-- Nav bar  code start here -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
      <div class="container-fluid">
        <a href="../jspFiles/index.jsp" class="navbar-brand fw-bold"><%= application.getAttribute("appName") %></a>
        <!-- menu bar toggle button code -->
        <button
          type="button"
          class="navbar-toggler"
          data-bs-toggle="collapse"
          data-bs-target="#mynav"
        >
          <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="mynav">
          <ul class="navbar-nav ms-auto">
          <%
          
          String role=(String)session.getAttribute("userRole");
          //System.out.println(" line no 19 header jsp in the user role is "+role);
          if(role==null)
          {
          %>
            <!-- Login and Register link start here -->
            <li class="nav-item">
              <a href="<%= request.getContextPath() %>/JspFiles/index.jsp" class="nav-link">Home</a>
            </li>
            <li class="nav-item">
              <a href="<%= request.getContextPath() %>/JspFiles/login.jsp" class="nav-link">Login</a>
            </li>
            <li class="nav-item">
              <a href="<%= request.getContextPath() %>/JspFiles/register.jsp" class="nav-link">Register</a>
            </li>
            <!-- Login and Register link end here -->
            <%
          	}
          else if(role.equalsIgnoreCase("user"))
          {
            %>
            <!-- Hiring person link start here -->
            <li class="nav-item">
              <a href="<%= request.getContextPath() %>/JspFiles/index.jsp" class="nav-link">Home</a>
            </li>
            <li class="nav-item">
              <a href="<%= request.getContextPath() %>/JspFiles/userDashboard.jsp" class="nav-link">User DashBoard</a>
            </li>
            <li class="nav-item">
              <a href="<%= request.getContextPath() %>/JspFiles/logout.jsp" class="nav-link">Logout</a>
            </li>
            <!-- Hiring person link end here-->
            <%
          	}
          else if(role.equalsIgnoreCase("employer"))
          {
            %>
            <!-- Employer link start here  -->
            <li class="nav-item">
              <a href="<%= request.getContextPath() %>/JspFiles/index.jsp" class="nav-link">Home</a>
            </li>
            <li class="nav-item">
              <a href="<%= request.getContextPath() %>/JspFiles/employerDashboard.jsp" class="nav-link">Employer DashBoard</a>
            </li>
            <li class="nav-item">
              <a href="<%= request.getContextPath() %>/JspFiles/logout.jsp" class="nav-link">Logout</a>
            </li>
            <!-- Employer link end here  -->
            <%
          	}
          else if(role.equalsIgnoreCase("admin"))
          {
            %>
            <!-- admin link start here -->
            <li class="nav-item">
              <a href="<%= request.getContextPath() %>/JspFiles/index.jsp" class="nav-link">Home</a>
            </li>
            <li class="nav-item">
              <a href="<%= request.getContextPath() %>/JspFiles/admin.jsp" class="nav-link">Admin Panel</a>
            </li>
            <li class="nav-item">
              <a href="<%= request.getContextPath() %>/JspFiles/logout.jsp" class="nav-link">Logout</a>
            </li>
            <!-- admin link end here -->
            <%
          	}
            %>
          </ul>
        </div>
      </div>
    </nav>
    <!--nav bar code end here  -->