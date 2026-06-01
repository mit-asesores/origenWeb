<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<header class="cover">
	<div class="overlay"></div>
	<div class="container">
		<h1 class="animated fadeInLeft"><i class="fa fa-pencil" aria-hidden="true"></i> Modificación de Usuarios</h1>
	</div>
</header>



<section class="general">
	<div class="container">
	
		<div id="breadcumbs" class="btn-group btn-breadcrumb">
		  <a href="#" class="btn btn-default">Administración</a>
		  <a href="#" id="tabUsuarios" name="tabUsuarios" class="btn btn-default">Usuarios</a>
		  <a href="#" class="btn btn-default">Modificación</a>
		</div>
		
		<br><br>
	
		<div class="std-content">
			<form id="modificaUsuarioFrm" name="modificaUsuarioFrm">
				<div class="row">
					<h3>Datos Generales</h3>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="nombre">Edita Contraseña: </label>
						    <input type="checkbox" id="editaPwd" name="editaPwd">
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group"></div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group"></div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group"></div>
						</div>
					</div>
					
				</div><!--row-->
				<div class="row">
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="nombre">Cve Usuario*</label>
						    <input type="text" value="${usuarioTO.cveUsuario}" class="form-control" id="cveUsuario" name="cveUsuario" maxlength="8" required>
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="password">Contraseña*</label>
						    <input type="password" value="${usuarioTO.password}" class="form-control" disabled="disabled" id="password" name="password" maxlength="32" required>
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="confirmPassword">Confirma Contraseña*</label>
						    <input type="password" value="${usuarioTO.password}" class="form-control" disabled="disabled" id="confirmPassword" name="confirmPassword" maxlength="32" required>
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="nombre">Nombre*</label>
						    <input type="text" value="${usuarioTO.nombre}" class="form-control" id="nombre" name="nombre" maxlength="75" required>
						  </div>
						</div>
					</div>
					
				</div><!--row-->

				<div class="row">
					

					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="apaterno">Apellido Paterno*</label>
						    <input type="text" value="${usuarioTO.apPaterno}" class="form-control" id="apPaterno" name="apPaterno" maxlength="50" required>
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="amaterno">Apellido Materno*</label>
						    <input type="text" value="${usuarioTO.apMaterno}" class="form-control" id="apMaterno" name="apMaterno" maxlength="50" required>
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
						    <label for="email">Email*</label>
						    <input type="email" value="${usuarioTO.email}" class="form-control" id="email" name="email" maxlength="75" required data-parsley-trigger="change">
						  </div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
								<label for="idPerfil">Perfil*</label>
							    <select id="idPerfil" name="idPerfil" class="form-control" required>
							    	<option value="">Seleccione</option>
							    	<c:forEach items="${perfiles}" var="perfilTO">
							    		<option value="${perfilTO.idPerfil }" <c:if test="${usuarioTO.perfil.idPerfil == perfilTO.idPerfil}">selected</c:if>>${perfilTO.perfil }</option>
							    	</c:forEach>
						        </select>
							</div>
						</div>
					</div>					
				</div><!--row-->
				<div class="row">					
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group">
								<label for="estatus">Estatus</label>
							    <select id="estatus" name="estatus" class="form-control" required data-parsley-min="0">
							    	<option value="-1">Seleccione</option>
							    	<option value="1" <c:if test="${usuarioTO.estatus == 1}">selected</c:if>>Activo</option>
					            	<option value="0" <c:if test="${usuarioTO.estatus == 0}">selected</c:if>>Inactivo</option>					            					            
						        </select>
							</div>
						</div>
					</div>
					<div class="col-md-6">
						<div class="std-cols">
							<div class="form-group"></div>
						</div>
					</div>
					<div class="col-md-3">
						<div class="std-cols">
							<div class="form-group no-label">
								<button class="btn btn-sm btn-block gpi-azul" type="submit" id="btnAceptar" name="btnAceptar">Aceptar <i class="fa fa-arrow-circle-o-right" aria-hidden="true"></i></button>
							</div>
						</div>
					</div>
				
				</div><!--row-->
				<input type="hidden" id="idUsuario" name="idUsuario" value="${usuarioTO.idUsuario}">
				<input type="hidden" id="isEditaPwd" name="isEditaPwd" value="0">
			</form>
		</div><!--std-content-->
	</div>
</section>
<input type="hidden" id="pwdTemp" name="pwdTemp" value="${usuarioTO.password}">

<script type="text/javascript" src="./js/parsley.js"></script>
<script type="text/javascript">

	$(function() {
		
		
		$('#modificaUsuarioFrm').parsley().on('field:validated', function() {
		    var ok = $('.parsley-error').length === 0;
		    $('.bs-callout-info').toggleClass('hidden', !ok);
		    $('.bs-callout-warning').toggleClass('hidden', ok);
		  })
		  .on('form:submit', function() {
			  
		  });
		
		$("#modificaUsuarioFrm").submit(function(event) {
			event.preventDefault();
			  if($("#modificaUsuarioFrm").find("#password").val()===$("#modificaUsuarioFrm").find("#confirmPassword").val()){
					$.post("./actualizacionUsuario.do", $("#modificaUsuarioFrm").serialize(), function(data) {
						muestraMensaje(data);
						$("#tabUsuarios").click();
					});	
				}
			  else{
				  muestraMensaje('Las contraseñas son diferentes');
				  return false;
			  	}
			
		});
		
		$("#tabUsuarios").click(function() {
			realizaPost("./usuarios.do", null, '#divPrincipal', 'divPrincipal');
		});
		
		$("#editaPwd").click(function() {
			
			if ($("#editaPwd").is(':checked')) {
			    $("#confirmPassword").removeAttr("disabled");
			    $("#password").removeAttr("disabled");
			    
			    $("#isEditaPwd").val("1");
			    
			    $("#confirmPassword").val("");
			    $("#password").val("")
			    
			} else {
				
				$("#confirmPassword").val($("#pwdTemp").val());
			    $("#password").val($("#pwdTemp").val())
			    
			    $("#isEditaPwd").val("0");
				
			    $("#confirmPassword").attr("disabled", true);
			    $("#password").attr("disabled", true);
			    
			}
		});
		
	});


</script>

