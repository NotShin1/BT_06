<%@ include file="/WEB-INF/views/layout/header.jsp" %>
<h2>${user.id == null ? "Add User" : "Edit User"}</h2>

<form action="${pageContext.request.contextPath}/admin/users" method="post" class="mt-3">
    <input type="hidden" name="action" value="save"/>
    <input type="hidden" name="id" value="${user.id}"/>

    <div class="mb-3">
        <label class="form-label">Username</label>
        <input type="text" class="form-control" name="username" value="${user.username}" required>
    </div>
    <div class="mb-3">
        <label class="form-label">Password</label>
        <input type="password" class="form-control" name="password" value="${user.password}" required>
    </div>
    <div class="mb-3">
        <label class="form-label">Role</label>
        <select class="form-select" name="role">
            <option value="ADMIN" ${user.role=="ADMIN"?"selected":""}>ADMIN</option>
            <option value="USER" ${user.role=="USER"?"selected":""}>USER</option>
            <option value="MANAGER" ${user.role=="MANAGER"?"selected":""}>MANAGER</option>
        </select>
    </div>

    <button type="submit" class="btn btn-success">Save</button>
    <a href="${pageContext.request.contextPath}/admin/users?action=list" class="btn btn-secondary">Cancel</a>
</form>
<%@ include file="/WEB-INF/views/layout/footer.jsp" %>
