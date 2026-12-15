<%@ include file="header.jspf" %>
<c:choose><c:when test="${empty review}"><p>No result to show yet.</p></c:when><c:otherwise>
<h1>You scored ${score} of ${review.size()}</h1>
<c:forEach items="${review}" var="r"><div class="sheet ${r.ok ? 'right' : 'wrong'}">
<strong><c:out value="${r.text}"/></strong>
<div>Your answer: <c:out value="${r.chosen}"/> (${r.ok ? 'correct' : 'incorrect'})</div>
<div>Correct answer: <c:out value="${r.correct}"/></div></div></c:forEach></c:otherwise></c:choose>
<a href="${ctx}/student">Back to your exams</a>
<%@ include file="footer.jspf" %>
