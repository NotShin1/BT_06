<%@ include file="/WEB-INF/views/layout/header.jsp" %>
<h2>${category.id == null ? "Add Category" : "Edit Category"}</h2>

<form action="${pageContext.request.contextPath}/admin/categories" method="post" class="mt-3">
    <input type="hidden" name="action" value="save"/>
    <input type="hidden" name="id" value="${category.id}"/>

    <div class="mb-3">
        <label class="form-label">Name</label>
        <input type="text" class="form-control" name="name" value="${category.name}" required>
    </div>

    <button type="submit" class="btn btn-success">Save</button>
    <a href="${pageContext.request.contextPath}/admin/categories?action=list" class="btn btn-secondary">Cancel</a>
</form>
<%@ include file="/WEB-INF/views/layout/footer.jsp" %>
