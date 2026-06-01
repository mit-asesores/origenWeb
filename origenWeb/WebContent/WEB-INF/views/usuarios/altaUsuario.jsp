<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<header class="cover">
	<div class="overlay"></div>
	<div class="container">
		<h1 class="animated fadeInLeft"><i class="fa fa-user-plus" aria-hidden="true"></i> Registro de Usuarios</h1>
	</div>
</header>



<section class="general">
	<div id="divAltaUsr" class="container">
	
		<div id="breadcumbs" class="btn-group btn-breadcrumb">
		  <a href="#" class="btn btn-default">Administración</a>
		  <a href="#" id="tabUsuarios" name="tabUsuarios" class="btn btn-default">Usuarios</a>
		  <a href="#" class="btn btn-default">Alta</a>
		</div>
		
		<br><br>
	
		<div class="std-content">
			<form id="usuariosFrm" name="usuariosFrm">
				<div class="row">
					<h3>Datos Generales</h3>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="nombre">Cve Usuario*</label>
						    <input type="text" class="form-control" id="cveUsuario" name="cveUsuario" maxlength="8" required>
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="password">Contraseña*</label>
						    <input type="password" class="form-control" id="password" name="password" maxlength="32" required>
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="confirmPassword">Confirma Contraseña*</label>
						    <input type="password" class="form-control" id="confirmPassword" name="confirmPassword" maxlength="32" required>
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="nombre">Nombre*</label>
						    <input type="text" class="form-control" id="nombre" name="nombre" maxlength="75" required>
						  </div>
						</div>
					</div>
					
				</div><!--row-->

				<div class="row">
					

					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="apaterno">Apellido Paterno*</label>
						    <input type="text" class="form-control" id="apPaterno" name="apPaterno" maxlength="50" required>
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="amaterno">Apellido Materno*</label>
						    <input type="text" class="form-control" id="apMaterno" name="apMaterno" maxlength="50" required>
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="email">Email*</label>
						    <input type="email" class="form-control" id="email" name="email" maxlength="75" required data-parsley-trigger="change">
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
								<label for="idPerfil">Perfil*</label>
							    <select id="idPerfil" name="idPerfil" class="form-control" required>
							    	<option value="" selected="selected">Seleccione</option>
							    	<c:forEach items="${perfiles}" var="perfilTO">
							    		<option value="${perfilTO.idPerfil }">${perfilTO.perfil }</option>
							    	</c:forEach>
						        </select>
							</div>
						</div>
					</div>
				</div><!--row-->
				<div class="row">					
					<div class="col-md-9">
						<div class="std-cols">
							<div class="form-group"></div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group no-label">
								<button class="btn btn-sm btn-block gpi-azul" type="submit" id="btnAceptar" name="btnAceptar">Aceptar <i class="fa fa-plus-circle" aria-hidden="true"></i></button>
							</div>
						</div>
					</div>
				
				</div><!--row-->
			</form>
		</div><!--std-content-->
	</div>
</section>

<script type="text/javascript" src="./js/parsley.js"></script>
<script type="text/javascript">

	$(function() {
		
		$('#usuariosFrm').parsley().on('field:validated', function() {
		    var ok = $('.parsley-error').length === 0;
		    $('.bs-callout-info').toggleClass('hidden', !ok);
		    $('.bs-callout-warning').toggleClass('hidden', ok);
		  })
		  .on('form:submit', function() {
			  
		  });
		
		$("#usuariosFrm").submit(function(event) {
			event.preventDefault();
			  if($("#usuariosFrm").find("#password").val()===$("#usuariosFrm").find("#confirmPassword").val()){
				  	var spinner = loading("divAltaUsr");
					$.post("./altaUsuario.do", $("#usuariosFrm").serialize(), function(data) {
						if(!confirm(data+" ¿Desea agregar otro elemento?"))
							$("#tabUsuarios").click();
						else 
							realizaPost('./muestraModuloAltaUsuario.do', null, '#divPrincipal', 'divPrincipal');
					});
					stopLoading(spinner);
				}
			  else{
				  muestraMensaje('Las contraseñas son diferentes');
				  return false;
			  	}
			
		});
		
		$("#tabUsuarios").click(function() {
			realizaPost("./usuarios.do", null, '#divPrincipal', 'divPrincipal');
		});
		
	});


</script>

