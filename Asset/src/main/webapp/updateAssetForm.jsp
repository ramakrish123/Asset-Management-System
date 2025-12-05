<%@ include file="navbar.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <title>Update patients</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <div class="container">
        <h2 class="text-center text-primary">Update Information</h2>
        <form action="UpdateAssetServlet" method="post" class="mt-4">
<input type="hidden" name="asset_id" value="${asset.asset_id}">

            <div class="mb-3">
                <label for="name" class="form-label">patient Name:</label>
<input type="text" class="form-control" name="name" value="${asset.name}" required>            </div>

            <div class="mb-3">
                <label for="description" class="form-label">Description:</label>
<textarea class="form-control" name="description">${asset.description}</textarea>            </div>

            <div class="mb-3">
                <label for="value" class="form-label">Value:</label>
<input type="number" step="0.01" class="form-control" name="value" value="${asset.value}" required>            </div>

            <button type="submit" class="btn btn-success">Update patients</button>
        </form>
    </div>
</body>
</html>