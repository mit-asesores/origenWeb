<div class="topbar">
	<div class="container">
		<p><a href="./logout.do"><i class="fa fa-user" aria-hidden="true"></i> ${usuarioTO.cveUsuario} - ${usuarioTO.nombre} ${usuarioTO.apPaterno}.  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;  <i class="fa fa-sign-out" aria-hidden="true"></i> Salir</a></p>
	</div><!--container-->
</div>

<nav class="navbar navbar-default navbar-static-top">
  <div class="container">
    <div class="navbar-header">
      <button type="button" class="navbar-toggle collapsed" data-toggle="collapse" data-target="#navbar" aria-expanded="false" aria-controls="navbar">
        <span class="sr-only">makeIT</span>
        <span class="icon-bar"></span>
        <span class="icon-bar"></span>
        <span class="icon-bar"></span>
      </button>
      <a class="navbar-brand" href="#/"><img src="./images/logo.png" alt="Logo Ferpano"></a>
    </div>
    <div id="navbar" class="navbar-collapse collapse">
      <ul class="nav navbar-nav navbar-right">
      	<li class="dropdown">
      		<a id="home" href="#" class="dropdown-toggle" data-toggle="dropdown" role="button" aria-haspopup="true" aria-expanded="false">Inicio&nbsp;&nbsp;&nbsp;&nbsp;</a>
      	</li>
        <li class="dropdown">
            <a href="#" class="dropdown-toggle" data-toggle="dropdown" role="button" aria-haspopup="true" aria-expanded="false">Administración <span class="caret"></span></a>
            <ul class="dropdown-menu">
            	<li><a id="usuarios" href="#">Usuarios</a></li>
            </ul>
        </li>
        

        <li class="dropdown">
            <a href="#" class="dropdown-toggle" data-toggle="dropdown" role="button" aria-haspopup="true" aria-expanded="false">Reportes <span class="caret"></span></a>
            <ul class="dropdown-menu">
            	<li><a id="reporteUno" href="#">Reporte 1</a></li>
            </ul>
        </li>  
		   	

      </ul>
    </div><!--/.nav-collapse -->
  </div>
</nav>

<form id="dataUsuarioForm">
	<input type="hidden" id="idUsuario" name="idUsuario" value="${usuarioTO.idUsuario}" />
</form>

<script>

	$(function() {
		$('.dropdown-toggle').dropdown();
		
		$("#home").click(function() {
			realizaPost("./home.do", null, '#divPrincipal', 'divPrincipal');
		});
		
		$("#usuarios").click(function() {
			realizaPost("./usuarios.do", null, '#divPrincipal', 'divPrincipal');
		});

		
	});
</script>