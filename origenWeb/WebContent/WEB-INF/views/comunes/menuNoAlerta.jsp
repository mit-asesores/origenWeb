<a href="#" id="autorizaciones" class="dropdown-toggle" data-toggle="dropdown" data-hover="dropdown" data-close-others="true">
<i class="fa fa-bell fa-2x" aria-hidden="true"></i>
<span style="background-color:red;position:absolute;top:17px;left:27px;" class="badge badge-danger">${numeroAlertas}</span>
</a>

<script type="text/javascript">
$(function() {
	$("#autorizaciones").click(function() {
		realizaPost("./autorizaciones.do", null, '#divPrincipal', 'divPrincipal');
	});
});
</script>