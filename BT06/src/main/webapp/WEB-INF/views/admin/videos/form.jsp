<%@ include file="/WEB-INF/views/layout/header.jsp" %>
<h2>${video.id == null ? "Add Video" : "Edit Video"}</h2>

<form action="${pageContext.request.contextPath}/admin/videos" method="post" class="mt-3">
    <input type="hidden" name="action" value="save"/>
    <input type="hidden" name="id" value="${video.id}"/>

    <div class="mb-3">
        <label class="form-label">Title</label>
        <input type="text" class="form-control" name="title" value="${video.title}" required>
    </div>
    <div class="mb-3">
        <label class="form-label">Description</label>
        <input type="text" class="form-control" name="description" value="${video.description}">
    </div>
    <div class="mb-3">
        <label class="form-label">Category</label>
        <select class="form-select" name="categoryId">
            <c:forEach var="c" items="${categories}">
                <option value="${c.id}" ${video.category != null && video.category.id == c.id ? "selected" : ""}>${c.name}</option>
            </c:forEach>
        </select>
    </div>

    <button type="submit" class="btn btn-success">Save</button>
    <a href="${pageContext.request.contextPath}/admin/videos?action=list" class="btn btn-secondary">Cancel</a>
</form>
<%@ include file="/WEB-INF/views/layout/footer.jsp" %>
