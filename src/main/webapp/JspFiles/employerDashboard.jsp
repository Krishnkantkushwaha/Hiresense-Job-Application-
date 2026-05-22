<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="HireSenseApp.Pojo.JobsPojo"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Employer DashBoard <%=application.getAttribute("appName") %></title>
<link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr"
      crossorigin="anonymous"
    />
    <!-- font awesome CDN link start -->
    <script
      src="https://kit.fontawesome.com/6dc415f0d4.js" crossorigin="anonymous"
    ></script>
    <!-- font awesome link end -->    
     <link rel="stylesheet" href="<%= request.getContextPath() %>/CSS/style.css"/>
</head>
<body>
<%@ include file="../includes/header.jsp" %>
<%
	Integer userId=(Integer)session.getAttribute("userId");	
	if(userId==null)
	{
		response.sendRedirect("login.jsp");
		return;
	}
%>
<!-- Employer dashBoard form start -->
    <main class="container py-5">
      <h2 class="mb-4">Welcome, <%=session.getAttribute("userName") %> 🧑‍💻</h2>
      <div class="p-4 mb-4 job-form-card">
        <h5>🔉Post a new Job</h5>
        
        <form action="PostJobsServlet" method="POST">
          <div class="mb-3">
            <input
              type="text"
              class="form-control"
              placeholder="Job Title"
              name="job_title"
              required
            />
          </div>

          <div class="mb-3">
            <textarea
              class="form-control"
              placeholder="job description"
              name="description"
              required
            >
            </textarea>
          </div>

          <div class="mb-3">
            <input
              type="text"
              class="form-control"
              placeholder="requires skills(comma seprated)"
              name="required_skills"
              required
            />
          </div>

          <div class="mb-3">
            <input
              type="text"
              class="form-control"
              placeholder="company name"
              name="company"
              required
            />
          </div>

          <div class="mb-3">
            <select name="location" id="#location" class="form-select">
              <option value="location" disabled selected>
                Select Location
              </option>
              <option value="mumbai">Mumbai</option>
              <option value="agra">Agra</option>
              <option value="kolkata">Kolkata</option>
              <option value="pune">Pune</option>
              <option value="delhi">Delhi</option>
              <option value="devas">Devas</option>
              <option value="hydrabad">Hydrabad</option>
              <option value="bengluru">Bengluru</option>
            </select>
          </div>

          <div class="mb-3">
            <select name="experience" id="#experience" class="form-select">
              <option value="experience" disabled selected>Experience</option>
              <option value="fresher">Fresher</option>
              <option value="1-3year">1-3 Year</option>
              <option value="3-5 year">3-5 Year</option>
              <option value="5-7 year">5-7 Year</option>
            </select>
          </div>

          <div class="mb-3">
            <select name="packagelpa" id="#package" class="form-select">
              <option value="packageslpa" disabled selected>
                packages(LPA)
              </option>
              <option value="3-5 lpa">3-5 LPA</option>
              <option value="5-8 lpa">5-8 LPA</option>
              <option value="10-15 lpa">10-15 LPA</option>
              <option value="15-25 lpa">15-25 LPA</option>
            </select>
          </div>

          <div class="mb-3">
            <input
              type="number"
              class="form-control"
              placeholder="vacancies"
              name="number_vacancies"
              required
            />
          </div>

          <button type="submit" class="btn btn-login">Post Job</button>
        </form>
      </div>
      <!-- Employer dashBoard form end -->

      <!-- search and filter job start here -->
      <form action="EmployerDashboardServlet" method="get">
        <div class="row g-2">
          <div class="col-md-4">
            <input
              type="text"
              name="search"
              class="form-control"
              placeholder="search by title"
              value="${param.search }"
              required
            />
          </div>

          <div class="col-md-3">
            <select name="status" id="#statusjob" class="form-select">
              <option value="status" disabled selected>Status</option>
              <option value="active" ${param.status=='active' ? 'selected':'' }>Active</option>
              <option value="inactive" ${param.status=='inactive' ? 'selected':'' }>InActive</option>
            </select>
          </div>

          <div class="col-md-3">
            <select name="sort" id="#sort" class="form-select">
              <option value="sort" disabled selected>Sort by Applicant</option>
              <option value="asc" ${param.sort=='asc' ? 'selected':'' }>Least to most</option>
              <option value="desc" ${param.sort=='desc' ? 'selected':'' }>Most to least</option>
            </select>
          </div>
          <div class="col-md-2">
            <button type="submit" class="btn btn-login">Search</button>
          </div>
        </div>
      </form>
      <!-- search and filter job end here -->
      
      <!-- jobs Table start here -->
      <%
      	List<JobsPojo> joblist=(ArrayList<JobsPojo>)request.getAttribute("jobList");
      	
      	if(joblist!=null && !joblist.isEmpty())
      	{%>
      	<div class="card p-5 mt-5 bg-glass">
      	<h5><%=joblist.get(0).getCompany() %>'s Posted Current Jobs</h5>
      	<table class="table mt-3">
      	<thead>
      	<tr>
      	<th>Job Title</th>
      	<th>Applicants</th>
      	<th>Status</th>
      	<th>Action</th>
      	</tr>
      	</thead>
      	<tbody>
      	<%
      		for(JobsPojo pojo:joblist){
      	%>
      	<tr>
      	<td> <%=pojo.getTitle() %></td>
      	<td> <%=pojo.getApplicationCount() %></td>
      	<td> <%=pojo.getStatus().toUpperCase() %></td>
      	<td><a href="ViewApplicationServlet?jobId=<%= pojo.getId() %>" class=" btn btn-sm btn-info">View</a>
      		<a href="ToggleJobStatusServlet?jobId=<%= pojo.getId() %>"  class=" <%= "active".equalsIgnoreCase(pojo.getStatus())?" btn btn-warning":" btn btn-success" %>">
      		 <%="active".equalsIgnoreCase(pojo.getStatus())?"Deactivate":"Activate" %></a>
      	</td>
      	</tr>
      	<%} %>
      	</tbody>      	
      	</table>
      	</div>
      	<%
      		}
      	else{
      	%>
      	<p class="text-center ">No jobs Posted!</p>
      	<%} %>
      <!-- jobs Table end here -->
    </main>
    
    <%
    	String succ=request.getParameter("success");   
    	if("1".equalsIgnoreCase(succ)){
    %>
    <script>
    Swal.fire({
    	title:"job Posted!",
    	text:"Your job has been successfully posetd!",
    	timer:2000,
    	icon:"success",
    	showConfirmButton:false
    	});    
    </script>
    <%
    	} 
    	String error=request.getParameter("error");
    	if("1".equals(error)){
    %>
    <script>
    Swal.fire({
    	title:"job Posted!",
    	text:"something went wrong! please try again",
    	timer:2000,
    	icon:"error",
    	confirmButtonText:"okey"
    	});    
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