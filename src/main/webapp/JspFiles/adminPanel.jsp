<%@page import="HireSenseApp.Pojo.JobsPojo"%>
<%@page import="HireSenseApp.Pojo.UsersPojo"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Panel <%=application.getAttribute("appName") %></title>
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

	<%
      	HttpSession sess=request.getSession(false);
		if(sess==null || sess.getAttribute("userId")==null || !"admin".equals(sess.getAttribute("userRole")))
		{
			response.sendRedirect("login.jsp");
			return ;
		}
      	int adminId=(Integer)session.getAttribute("userId");
      %>
   <main class="container py-5">
      <h2 class="mb-4">👑 Admin DashBoard</h2>
      <!--filter section start-->
      <div class="p-4 mb-4">
        <h5>👥Filter Users</h5>
        <form action="AdminDashboardServlet" method="get">
          <div class="row g-2">
            <div class="col-md-4">
              <input
                type="text"
                name="search"
                class="form-control"
                placeholder="Serach by name or email"
                value="${param.search}"
                
              />
            </div>
            <div class="col-md-3">
              <select name="role" id="" class="form-select">
                <option value="">All roles</option>
                <option value="employer"${param.role=='employer'?'selected':'' }>Employer</option>
                <option value="user"${param.role=='user'?'selected':'' }>User</option>
              </select>
            </div>
            <div class="col-md-3">
              <select name="status" id="" class="form-select">
                <option value="">All status</option>
                <option value="active"${param.status=='active'?'selected':'' }>Active</option>
                <option value="blocked"${param.status=='status'?'selected':'' }>Blocked</option>
              </select>
            </div>
            <div class="col-md-2">
              <button type="submit" class="btn btn-login">Apply Filters</button>
            </div>
          </div>
        </form>
      </div>
      <!--filter section end-->

      <!--user table start-->
      <%
     	 List<UsersPojo> userList=(List<UsersPojo>)request.getAttribute("users");
      	
      if(userList!=null && !userList.isEmpty()){
		%>
      <div class="card p-4 mb-5">
        <h5>📄User</h5>
        <table class="table">
          <thead>
            <tr>
              <th>Name</th>
              <th>Email</th>
              <th>Role</th>
              <th>Status</th>
              <th>Action</th>
            </tr>
          </thead>
          <tbody>
          <%
		 			for(UsersPojo user:userList){
		 		%>
            <tr>
              <td><%= user.getUserName() %></td>
              <td><%= user.getEmailId() %></td>
              <td><%= user.getRole() %></td>
              <td><%= user.getStatus() %></td>
              <td>
              <% if("active".equals(user.getStatus())) { %>
                <a href="BlockUserServlet?userId=<%= user.getId() %>&status=blocked" class="btn btn-danger">Block</a>

             <% } else { %>
                <a href="BlockUserServlet?userId=<%= user.getId() %>&status=active" class="btn btn-success">Unblock</a>
              <% } %>
            </td>
            
            
            </tr>
              <%  } %>
              
	      <%}else{%> 
            <tr>
              <td colspan="5" class="text-center text-warning">
                No Users Found
              </td>
            </tr>   
           <%} %>
           
          </tbody>
        </table>
      </div>
      <!--user table end-->
      <!--manage job listing table-->
      <%
      List<JobsPojo> jobList=(List<JobsPojo>)request.getAttribute("job");
      if(jobList!=null && !jobList.isEmpty()){
		%>
      <div class="card p-4 mb-5">
        <h5>🤵Manage job Listing</h5>
        <table class="table">
          <thead>
            <tr>
              <th>Job Title</th>
              <th>Company</th>
              <th>Applicants</th>
              <th>Action</th>
            </tr>
          </thead>
          <tbody>
           <%
		 			for(JobsPojo job:jobList){
		 		%>
            <tr>
              <td><%=job.getTitle()%></td>
              <td><%=job.getCompany()%></td>
              <td><%=job.getApplicationCount() %></td>

              <td>
                <a href="RemoveJobServlet?jobId=<%=job.getId() %>" class="btn btn-danger">Remove</a>
              </td>
            </tr>
                 <%
		 			}
		 	     %>	
		 	     <%
		              }else{
	            %>
            <tr>
              <td colspan="4" class="text-center text-warning">
                No Jobs Found
              </td>
            </tr>
             <%
		             }
	         %>
          </tbody>
        </table>
      </div>
      <!--manage job listing table end-->
    </main>
<%@ include file="../includes/footer.jsp" %>
<script
      src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"
      integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q"
      crossorigin="anonymous"
    ></script>
</body>
</html>