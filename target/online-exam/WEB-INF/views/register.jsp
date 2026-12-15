<%@ include file="header.jspf" %>
<form method="post" action="${ctx}/register" class="sheet narrow">
<h1>Register as a student</h1>
<c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
<input type="hidden" name="csrf" value="${csrf}">
<label class="form-label w-100">Name<input class="form-control" name="name" maxlength="80" required></label>
<label class="form-label w-100">Email<input class="form-control" type="email" name="email" maxlength="120" required></label>
<label class="form-label w-100">Password<input class="form-control" type="password" name="password" minlength="6" required></label>
<button class="btn btn-primary w-100">Register</button>
<p class="mt-3 mb-0"><a href="${ctx}/login">Back to log in</a></p></form>
<%@ include file="footer.jspf" %>
