<%@ include file="navbar.jsp" %>

<head>
    <!-- ✅ Bootstrap 5 CSS -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    
    <!-- ✅ Optional: Bootstrap Icons -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css">

    <!-- ✅ Custom CSS -->
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>

<body>
    <div class="container mt-5">
        <h2 class="text-center mb-4">Welcome to Patient Management System</h2>
        
        <div class="list-group">
            <a href="addAssetForm.html" class="list-group-item list-group-item-action">
                <i class="bi bi-plus-circle"></i> Add patients
            </a>
            <a href="ViewAssetServlet" class="list-group-item list-group-item-action">
                <i class="bi bi-card-list"></i> View patients
            </a>
        </div>
    </div>
</body>
