<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<header class="cover">
	<div class="overlay"></div>
	<div class="container">
		<h1 class="animated fadeInLeft"><i class="fas fa-user" aria-hidden="true"></i> Catálogo de Usuarios</h1>
	</div>
</header>

<section class="general">
	<div class="container">
		<div class="std-content">
			<form id="usuariosFrm" name="usuariosFrm">
				<div class="row">
					<h3>Datos Generales</h3>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="nombre">Nombre</label>
						    <input type="text" class="form-control" id="nombre" name="nombre">
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="apaterno">Apellido Paterno</label>
						    <input type="text" class="form-control" id="apPaterno" name="apPaterno">
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="amaterno">Apellido Materno</label>
						    <input type="text" class="form-control" id="apMaterno" name="apMaterno">
						  </div>
						</div>
					</div>
				</div><!--row-->

				<div class="row">
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="clave">Clave Usuario</label>
						    <input type="text" class="form-control" id="cveUsuario" name="cveUsuario">
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="estatus">Estatus</label>
						    <select id="estatus" name="estatus" class="form-control">
						    	<option value="-1">Seleccione</option>
						    	<option value="1">Activo</option>
					            <option value="2">Inactivo</option>
					        </select>
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="idPerfil">Perfil</label>
						    <select id="idPerfil" name="idPerfil" class="form-control">
						    	<option value="-1">Seleccione</option>
						    	<c:forEach items="${perfiles}" var="perfilTO">
						    		<option value="${perfilTO.idPerfil }">${perfilTO.descripcion }</option>
						    	</c:forEach>
					        </select>
						  </div>
						</div>
					</div>

					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group no-label">
								<button class="btn btn-sm btn-block gpi-azul" type="button" id="btnAceptarBusqueda" name="btnAceptarBusqueda">Buscar <i class="fa fa-search" aria-hidden="true"></i></button>
							</div>
						</div>
					</div>

				</div><!--row-->
			</form>
		</div><!--std-content-->
	</div>
</section>


<div class="container">
<makeit:seguridad permiso="2">
	<div class="col-md-3">
		<p><a href="#" id="btnAltaUsuario" class="btn btn-sm btn-block gpi-amarillo"> Nuevo Usuario <i class="fa fa-user-plus" aria-hidden="true"></i> </a></p>
	</div>
</makeit:seguridad>
</div>


<div id="divResultadoUsuarios">
	<jsp:include page="./resultUsuarios.jsp"></jsp:include>
</div>


<script type="text/javascript">

	$(function() {
		
		$("#usuariosFrm").find("#btnAceptarBusqueda").click(function() {
			realizaPost('./buscaUsuarios.do', '#usuariosFrm', '#divResultadoUsuarios', 'divResultadoUsuarios');
		});
		
		$("#btnAltaUsuario").click(function() {
			realizaPost('./muestraModuloAltaUsuario.do', null, '#divPrincipal', 'divPrincipal');
		});	
		
	});


</script>

