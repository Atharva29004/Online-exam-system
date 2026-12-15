<%@ include file="header.jspf" %>
<h1>Exam</h1>
<c:choose><c:when test="${empty questions}"><p>No questions have been added yet.</p></c:when><c:otherwise>
<form method="post" action="${ctx}/student/exam"><input type="hidden" name="csrf" value="${csrf}">
<c:forEach items="${questions}" var="x" varStatus="n"><fieldset class="sheet"><legend>${n.count}. <c:out value="${x.text}"/></legend>
<label class="choice"><input type="radio" name="q${x.id}" value="A"> <c:out value="${x.a}"/></label>
<label class="choice"><input type="radio" name="q${x.id}" value="B"> <c:out value="${x.b}"/></label>
<label class="choice"><input type="radio" name="q${x.id}" value="C"> <c:out value="${x.c}"/></label>
<label class="choice"><input type="radio" name="q${x.id}" value="D"> <c:out value="${x.d}"/></label></fieldset></c:forEach>
<button class="btn btn-primary">Submit exam</button></form></c:otherwise></c:choose>
<%@ include file="footer.jspf" %>
