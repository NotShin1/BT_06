<%@ include file="/WEB-INF/views/layout/header.jsp" %>
<h2>User Management</h2>
<a href="${pageContext.request.contextPath}/admin/users?action=form" class="btn btn-primary mb-3">➕ Add User</a>

<table class="table table-bordered table-hover">
    <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Username</th>
            <th>Role</th>
            <th>Action</th>
        </tr>
    </thead>
    <tbody>
    <c:forEach var="u" items="${users}">
        <tr>
            <td>${u.id}</td>
            <td>${u.username}</td>
            <td><span class="badge bg-info">${u.role}</span></td>
            <td>
                <a href="${pageContext.request.contextPath}/admin/users?action=form&id=${u.id}" class="btn btn-sm btn-warning">Edit</a>
                <a href="${pageContext.request.contextPath}/admin/users?action=delete&id=${u.id}" class="btn btn-sm btn-danger" onclick="return confirm('Delete this user?')">Delete</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<%@ include file="/WEB-INF/views/layout/footer.jsp" %>
