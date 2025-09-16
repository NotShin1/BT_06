<%@ include file="/WEB-INF/views/layout/header.jsp" %>
<h2>Video Management</h2>
<a href="${pageContext.request.contextPath}/admin/videos?action=form" class="btn btn-primary mb-3">➕ Add Video</a>

<table class="table table-bordered table-hover">
    <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Title</th>
            <th>Description</th>
            <th>Category</th>
            <th>Action</th>
        </tr>
    </thead>
    <tbody>
    <c:forEach var="v" items="${videos}">
        <tr>
            <td>${v.id}</td>
            <td>${v.title}</td>
            <td>${v.description}</td>
            <td>${v.category.name}</td>
            <td>
                <a href="${pageContext.request.contextPath}/admin/videos?action=form&id=${v.id}" class="btn btn-sm btn-warning">Edit</a>
                <a href="${pageContext.request.contextPath}/admin/videos?action=delete&id=${v.id}" class="btn btn-sm btn-danger" onclick="return confirm('Delete this video?')">Delete</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<%@ include file="/WEB-INF/views/layout/footer.jsp" %>
