<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Index page</title>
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

<!-- front page content start here -->	
    <main>
      <div class="hero">
        <h1>Get Hired Smarter with AI</h1>
        <p>
          AI Powered resume analysis ans smart job matching in one plateForm.
        </p>
        <a href="register.jsp" class="btn btn-cta mt-4"> Get Start</a>
      </div>
      <!-- feature content start here  -->
      <div class="container py-5">
        <div class="row text-center">
          <div class="col-md-4 mb-4">
            <div class="feature-card">
              <h4>AI resume Insights</h4>
              <p>
                Let our AI analyze your resume and extract deep insight like skills,
                 experience and summary.
              </p>
            </div>
          </div>

          <div class="col-md-4 mb-4">
            <div class="feature-card">
              <h4>Skill gap Analyzer</h4>
              <p>
                identify missing skills by comparing your resume with job requirements- instantly.
              </p>
            </div>
          </div>

          <div class="col-md-4 mb-4">
            <div class="feature-card">
              <h4>Smart job matching</h4>
              <p>
                Get job suggestions that best match your resume, 
                skills, and goals - powered by intelligent AI.
              </p>
            </div>
          </div>
        </div>
      </div>
      <!-- feature content end here -->
    </main>
    <!-- front page content end here -->

<%@ include file="../includes/footer.jsp" %>
<script
      src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"
      integrity="sha384-ndDqU0Gzau9qJ1lfW4pNLlhNTkCfHzAVBReH9diLvGRem5+R9g2FzA8ZGN954O5Q"
      crossorigin="anonymous"
    ></script>
</body>
</html>