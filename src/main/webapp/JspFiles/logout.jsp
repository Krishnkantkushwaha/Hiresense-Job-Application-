<%
    // ---- Destroy current session ----
    session.invalidate();

    // ---- Stop browser from using cached pages ----
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    // ---- Redirect user to login page ----
    response.sendRedirect("login.jsp");
%>
