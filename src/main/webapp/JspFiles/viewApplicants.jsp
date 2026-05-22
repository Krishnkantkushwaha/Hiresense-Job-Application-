<%@page import="java.util.List"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="HireSenseApp.Pojo.ApplicationsPojo"%>
<%@page import="HireSenseApp.Pojo.JobsPojo"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title><%= application.getAttribute("appName") %></title>
<link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr"
      crossorigin="anonymous"
    />
    <!-- font awesome cdn link start -->
    <script
      src="https://kit.fontawesome.com/6dc415f0d4.js" crossorigin="anonymous"
    ></script>
    <!-- font awesome link end -->
    
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css"
	rel="stylesheet">
 <link rel="stylesheet" href="<%= request.getContextPath() %>/CSS/style.css" type="text/css" />s
<style>
body {
	background-color: #f2f4ff;
	color: #212529;
}

.applicant-card {
	background-color: white;
	border-radius: 1rem;
	box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
	padding: 1.5rem;
	height: 100%;
	position: relative;
	transition: all 0.3s ease;
}

.applicant-card:hover {
	transform: translateY(-5px);
	box-shadow: 0 8px 24px rgba(0, 0, 0, 0.15);
}

.match-badge {
	position: absolute;
	bottom: 15px;
	right: 15px;
	background-color: #007bff;
	color: white;
	font-size: 12px;
	padding: 4px 10px;
	border-radius: 12px;
}

.small-btn {
	font-size: 0.8rem;
	padding: 3px 8px;
}

.text-dark p, .text-dark span, .text-dark strong {
	color: #000 !important;
}
</style>
</head>
<body>
	<%@ include file="../includes/header.jsp" %>
	<%
		if(session.getAttribute("userId") ==null || !"employer".equals(session.getAttribute("userRole")))
		{
			response.sendRedirect("login.jsp");
			return ;
		}
		
		JobsPojo job=(JobsPojo)request.getAttribute("job");
		
	%>

	<main class="container py-5">
		<div class="card bg-white p-4 mb-4 border-0 shadow-sm rounded-4">
			<h4><%=job.getTitle() %> @ <%= job.getCompany() %></h4>
			<p class="text-muted">
				<i class="bi bi-geo-alt"></i>
				<%= job.getLocation() %>
				&nbsp; <i class="bi bi-briefcase"></i>
				<%= job.getExperience() %>
				&nbsp; <i class="bi bi-currency-rupee"></i>
				<%= job.getPackageLPA() %>
				&nbsp; <i class="bi bi-people"></i>
				<%= job.getVacancies() %>
			</p>
		</div>

		<div class="card bg-white p-4 mb-4 border-0 shadow-sm rounded-4">
			<form method="get" action="ViewApplicationServlet">
				<input type="hidden" name="jobId" value="<%= job.getId() %>" />
				<div class="row align-items-center">
					<div class="col-md-4">
						<label for="status" class="form-label">Filter by Status</label> 
                        <select name="status" class="form-select" onchange="this.form.submit()">
							<option value="applied" <%= "applied".equals(request.getAttribute("selectedStatus")) ? "selected" : "" %>>Applied</option>
							<option value="shortlisted" <%= "shortlisted".equals(request.getAttribute("selectedStatus")) ? "selected" : "" %> >ShortListed </option>
							<option value="rejected" <%= "rejected".equals(request.getAttribute("selectedStatus")) ? "selected" : "" %> >Rejected</option>
						</select>
					</div>
				</div>
			</form>
		</div>

		<h5 class="mb-3">👤 Applicants List</h5>
		<div class="row g-4">
		<%
			List<ApplicationsPojo> applicants=(List<ApplicationsPojo>)request.getAttribute("applicants");
			//System.out.println("Hello: "+applicants);
			if(applicants!=null && !applicants.isEmpty())
			{
				//System.out.println("inside VAjsp. inside if");
				for(ApplicationsPojo app:applicants)
				{
					//System.out.println("inside VAjsp. inside for loop");
		%>

			<div class="col-md-6 col-lg-4">
				<div class="applicant-card">
					<h6 class="fw-bold">
						👤 User ID: <%= app.getUserId() %></h6>
					<p class="mb-1">
						<i class="bi bi-bar-chart"></i> <strong>Status:</strong> <span
							class="text-capitalize"><%= app.getStatus() %></span>
					</p>
					<p class="mb-1"><i class="bi bi-calendar-check"></i> <strong>Applied: </strong> <%= app.getAppliedAt() %></p>
					<p class="mb-1">
						<i class="bi bi-file-earmark-arrow-down"></i> <strong>Resume:</strong>
						<%
							if(app.getResumePath()!=null && !app.getResumePath().isEmpty())
							{					
						%>
						<a href="DownloadResumeServelt?path= <%= app.getResumePath() %>"
							target="_blank" class="btn btn-outline-primary btn-sm small-btn">Download Resume</a>
							<%}
							else{
							%>
	
						<span class="text-danger">No Resume</span>
						<%}
						%>

					</p>
					<form method="post" action="UpdateApplicationStatusServlet"
						class="d-flex gap-2 mt-3">
						<input type="hidden" name="appId" value="<%= app.getId() %>" />
						<input type="hidden" name="jobId" value="<%= app.getJobId() %>" />
						
						<button type="submit" name="status" value="shortlisted"
							class="btn btn-success btn-sm small-btn">ShortList</button>
							
						<button type="submit" name="status" value="rejected"
							class="btn btn-danger btn-sm small-btn">Reject</button>
					</form>
					
					
					
						
						<button type="button" class="btn btn-secondary btn-sm small-btn mt-2" 
						onclick='showDetails(<%=app.getId() %>,<%=app.getJobId() %>,<%= app.getScroe() %>,"<%=app.getStatus().replace("\"", "&quot;")%>","<%=new java.text.SimpleDateFormat("dd MMM yyyy").format(app.getAppliedAt()) %>")'>
						<i class="bi bi-eye"></i> View Full Details
						</button>
					
					<div class="match-badge">Match:
                        <strong><%= app.getScroe() %> %</strong>
					</div>
				</div>
			</div>
			<%
				}
			}
			else{
			%>
			<div class="col-12">
				<div class="alert alert-warning text-center">No applicants found for this status.</div>
			</div>
		</div>
		<%} %>
		
		<!--view details code-->
		<div class="modal fade" id="jobDetailsModal">
			<div class="modal-dialog modal-dialog-centered modal-lg">
				<form action="#" method="post" class="modal-content bg-white ">
					<div class="modal-header">
						<h5 class="fw-bold" id="modalJobTitle">Software developer</h5>
						<button type="button" class="btn-close " data-bs-dismiss="modal"></button>
					</div>
					<div class="modal-body">
						<p>	<strong>Applicants ID :</strong> <span id="modalApplicationId"></span></p>
						<p>	<strong>Job ID :</strong> <span id="modalJobId"></span></p>
						<p>	<strong>Score :</strong> <span id="modalScore"></span></p>
						<p>	<strong>Status :</strong> <span id="modalStatus"></span></p>						
						<p>	<strong>Posted Date :</strong> <span id="modalPostedDate"></span></p>
					</div>
				</form>
			</div>
		</div>
		<!--view details code end-->
	</main>
	
	<script>
	function showDetails(id, jobId, score, status, posted) {
		document.getElementById("modalApplicationId").innerText = id;
		document.getElementById("modalJobId").innerText = jobId;
		document.getElementById("modalScore").innerText = score;
		document.getElementById("modalStatus").innerText = status;
		document.getElementById("modalPostedDate").innerText = posted;

		new bootstrap.Modal(document.getElementById('jobDetailsModal')).show();
		}
	</script>

	<%@ include file="../includes/footer.jsp" %>
<script
      src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"
      integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q"
      crossorigin="anonymous"
    ></script>
</body>
</html>
