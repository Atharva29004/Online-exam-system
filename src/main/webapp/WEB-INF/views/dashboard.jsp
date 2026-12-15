<%@ include file="header.jspf" %>
<h1>Your exams</h1>
<a class="btn btn-primary mb-4" href="${ctx}/student/exam">Start exam</a>
<c:if test="${empty results}"><p>No attempts yet. Your scores will appear here.</p></c:if>
<c:forEach items="${results}" var="r"><div class="sheet">Scored ${r.score} of ${r.total} on ${r.taken_at}</div></c:forEach>
<%@ include file="footer.jspf" %>
