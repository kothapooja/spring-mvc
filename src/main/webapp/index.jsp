<%@taglib uri="http://java.sun.com/jstl/core" prefix="c"%> 
<%@ taglib prefix="f" uri="http://www.springframework.org/tags/form"%> 
<html> 
<head> 
<!-- CSS only --> 

<!-- Bootstrap 5.0.2 CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css"
      rel="stylesheet"
      integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
      crossorigin="anonymous">

<!-- Bootstrap 5.0.2 JS Bundle -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"
        integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM"
        crossorigin="anonymous"></script>
<title>Spring MVC</title> 
</head> 
<body style="background-color: #b1e6bc"> 
 <div class="container mt-5"> 
  <h1 align="center" style="font-weight: bold;">Teacher
Portal</h1> 
  <a href="teacherform" class="btn btn-info" style="font-weight: 
bold;">Add 
   New Teacher</a> 
  <table class="table mt-5 table-info "> 
   <thead> 
    <tr> 
     <th scope="col">#</th> 
     <th scope="col">Name</th> 
     <th scope="col">Email</th> 
     <th scope="col">Subject</th> 
     <th scope="col">City</th> 
     <th scope="col">Country</th> 
     <th scope="col">Action</th> 
    </tr> 
   </thead> 
   <tbody> 
    <c:forEach var="teac" items="${list}"> 
     <tr> 
      <th scope="row"><c:out value="${teac.id }" 
/></th> 
      <td><c:out value="${teac.name}" /></td> 
      <td><c:out value="${teac.email}" /></td> 
      <td><c:out value="${teac.subject}" /></td> 
      <td><c:out value="${teac.city}" /></td> 
      <td><c:out value="${teac.country}" /></td> 
      <td><a href="editteacherform/<c:out 
value="${teac.id}"/>" 
       class="btn btn-warning">Edit</a> 
<a href="deleteteacher/<c:out value="${teac.id}"/>"class="btn btn-danger">Delete</a></td> 

</tr> 
</c:forEach> 
</tbody> 
</table> 
</div> 
</body> 
</html>
