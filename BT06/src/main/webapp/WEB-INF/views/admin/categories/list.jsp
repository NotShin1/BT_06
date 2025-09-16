<%@ include file="/WEB-INF/views/layout/header.jsp" %>
<h2>Category Management</h2>
<a href="${pageContext.request.contextPath}/admin/categories?action=form" class="btn btn-primary mb-3">➕ Add Category</a>

<table class="table table-bordered table-hover">
    <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Action</th>
        </tr>
    </thead>
    <tbody>
    <c:forEach var="c" items="${categories}">
        <tr>
            <td>${c.id}</td>
            <td>${c.name}</td>
            <td>
                <a href="${pageContext.request.contextPath}/admin/categories?action=form&id=${c.id}" class="btn btn-sm btn-warning">Edit</a>
                <a href="${pageContext.request.contextPath}/admin/categories?action=delete&id=${c.id}" class="btn btn-sm btn-danger" onclick="return confirm('Delete this category?')">Delete</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<%@ include file="/WEB-INF/views/layout/footer.jsp" %>
