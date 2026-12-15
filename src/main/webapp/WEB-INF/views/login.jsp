<%@ include file="header.jspf" %>
<form method="post" action="${ctx}/login" class="sheet narrow">
<h1>Log in</h1><p>Admins and students use the same form.</p>
<c:if test="${param.registered == '1'}"><div class="alert alert-success">Account created. You can log in now.</div></c:if>
<c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
<input type="hidden" name="csrf" value="${csrf}">
<label class="form-label w-100">Email<input class="form-control" type="email" name="email" required></label>
<label class="form-label w-100">Password<input class="form-control" type="password" name="password" required></label>
<button class="btn btn-primary w-100">Log in</button>
<p class="mt-3 mb-0">New student? <a href="${ctx}/register">Register</a></p></form>
<%@ include file="footer.jspf" %>
