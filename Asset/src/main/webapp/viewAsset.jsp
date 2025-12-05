<%@ include file="navbar.jsp" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<head>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>

<h2>List of patients</h2>
<div class="container">
    <table class="table table-bordered table-striped">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Patient Name</th>
                <th>disease</th>
                <th>Value</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="asset" items="${assetList}">
                <tr>
                    <td>${asset.asset_id}</td>
                    <td>${asset.name}</td>
                    <td>${asset.description}</td>
                    <td>${asset.value}</td>
                    <td>
                        <a href="DeleteAssetServlet?asset_id=${asset.asset_id}" class="btn btn-danger btn-sm" onclick="return confirm('Are you sure you want to delete this patient?')">Delete</a>
                 <a href="EditAssetServlet?asset_id=${asset.asset_id}" class="btn btn-warning btn-sm">Edit</a>   </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>
