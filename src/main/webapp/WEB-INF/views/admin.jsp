<%@ include file="header.jspf" %>
<form method="post" action="${ctx}/admin" class="sheet">
<h2>${empty edit ? 'Add a question' : 'Update question'}</h2>
<input type="hidden" name="csrf" value="${csrf}"><input type="hidden" name="id" value="${empty edit ? 0 : edit.id}">
<textarea class="form-control mb-2" name="text" maxlength="500" placeholder="Question" required><c:out value="${edit.text}"/></textarea>
<input class="form-control mb-2" name="a" placeholder="Option A" value="<c:out value='${edit.a}'/>" maxlength="200" required>
<input class="form-control mb-2" name="b" placeholder="Option B" value="<c:out value='${edit.b}'/>" maxlength="200" required>
<input class="form-control mb-2" name="c" placeholder="Option C" value="<c:out value='${edit.c}'/>" maxlength="200" required>
<input class="form-control mb-2" name="d" placeholder="Option D" value="<c:out value='${edit.d}'/>" maxlength="200" required>
<label class="form-label">Correct option<select class="form-select" name="answer">
<c:forTokens items="A,B,C,D" delims="," var="o"><option ${edit.answer == o ? 'selected' : ''}>${o}</option></c:forTokens></select></label>
<div><button class="btn btn-primary">${empty edit ? 'Add question' : 'Update question'}</button></div></form>
<h2>Questions</h2>
<c:forEach items="${questions}" var="x"><div class="sheet d-flex justify-content-between gap-3">
<div><c:out value="${x.text}"/> <small class="text-muted">Answer: ${x.answer}</small></div>
<form method="post" action="${ctx}/admin" class="d-flex gap-2 align-items-start">
<input type="hidden" name="csrf" value="${csrf}"><input type="hidden" name="id" value="${x.id}">
<a class="btn btn-sm btn-outline-secondary" href="${ctx}/admin?edit=${x.id}">Edit</a>
<button class="btn btn-sm btn-outline-danger" name="action" value="delete">Delete</button></form></div></c:forEach>
<h2>Student results</h2><div class="table-responsive"><table class="table"><tr><th>Name</th><th>Email</th><th>Score</th><th>Taken</th></tr>
<c:forEach items="${results}" var="r"><tr><td><c:out value="${r.name}"/></td><td><c:out value="${r.email}"/></td><td>${r.score}/${r.total}</td><td>${r.taken_at}</td></tr></c:forEach></table></div>
<%@ include file="footer.jspf" %>
