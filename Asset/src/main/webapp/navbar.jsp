<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!-- ✅ Bootstrap & Icons -->
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css">

<style>
    /* ✅ Custom Navbar Icon Styles */
    .navbar-nav .nav-link i {
        margin-right: 8px; /* Adds spacing between icon & text */
        font-size: 1.2em; /* Make icons bigger */
    }

    /* ✅ Individual Icon Colors */
    .home-icon { color: #ffcc00; }         /* Gold */
    .add-icon { color: #28a745; }          /* Green */
    .view-icon { color: #17a2b8; }         /* Cyan */
    .edit-icon { color: #ff9800; }         /* Orange */
    .delete-icon { color: #dc3545; }       /* Red */
    .profile-icon { color: #f8f9fa; }      /* White */
    .logout-icon { color: #ff0000; }       /* Bright Red */
    .login-icon { color: #007bff; }        /* Blue */
</style>

<nav class="navbar navbar-expand-lg navbar-dark" style="background-color: black;">
    <div class="container-fluid">
        <a class="navbar-brand" href="home.jsp">
            <i class="bi bi-shield-check home-icon"></i> Patient management
        </a>

        <!-- ✅ Navbar Toggler for Mobile View -->
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav me-auto">
                <li class="nav-item"><a class="nav-link" href="home.jsp"><i class="bi bi-house-door home-icon"></i> Home</a></li>
                <li class="nav-item"><a class="nav-link" href="addAssetForm.html"><i class="bi bi-plus-circle add-icon"></i> Add patients</a></li>
                <li class="nav-item"><a class="nav-link" href="ViewAssetServlet"><i class="bi bi-list-ul view-icon"></i> View patients</a></li>
               
            </ul>

            <!-- ✅ User Dropdown -->
            <ul class="navbar-nav ms-3">
                <li class="nav-item dropdown">
<a class="nav-link dropdown-toggle text-warning" href="#" id="userDropdown" role="button" data-bs-toggle="dropdown">
    <i class="bi bi-person-circle profile-icon"></i> Welcome, <%= session.getAttribute("rollno") != null ? session.getAttribute("rollno") : "Guest" %>!
</a>                      
                    <ul class="dropdown-menu">
                        <% if (session.getAttribute("username") != null) { %>
                            <li><a class="dropdown-item" href="profile.jsp"><i class="bi bi-person profile-icon"></i> Profile</a></li>
                            <li><a class="dropdown-item" href="LogoutServlet"><i class="bi bi-box-arrow-right logout-icon"></i> Logout</a></li>
                        <% } else { %>
                            <li><a class="dropdown-item" href="login.html"><i class="bi bi-box-arrow-in-right login-icon"></i> Login</a></li>
                        <% } %>
                    </ul>
                </li>
            </ul>
        </div>
    </div>
</nav>

<!-- ✅ Scrolling Welcome Message -->
<marquee behavior="scroll" direction="left" scrollamount="6" style="color: yellow; font-weight: bold; background-color: black; padding: 5px; border-radius: 5px;">
    Welcome, <%= session.getAttribute("rollno") != null ? session.getAttribute("rollno") : "Guest" %>! Manage patients with ease!
</marquee>

<!-- ✅ Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
