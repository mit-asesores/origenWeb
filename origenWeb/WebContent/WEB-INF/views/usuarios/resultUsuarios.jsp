<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<section class="usuarios">
	<div class="container">
		<div class="table-container table-responsive table-generic">
			<table id="display" class="table table-striped table-bordered" cellspacing="0" width="100%">
		    <thead class="blue-header">
		    	<tr>
		    		<th>Clave</th>
			        <th>Nombre</th>
			        <th>Apellido Paterno</th>
			        <th>Apellido Materno</th>
			        <th>Perfil</th>
			        <th>Estatus</th>
			        <makeit:seguridad permiso="3">
			        <th>Editar</th>
			        </makeit:seguridad>
			        <makeit:seguridad permiso="4">
			        <th>Borrar</th>
			        </makeit:seguridad>
			      </tr>
		    </thead>
		    <tbody>
		    
		    	<c:forEach items="${usuarios }" var="usuarioTO" varStatus="index">
		    		<tr id="row${index.index}">
		    			<td>${usuarioTO.cveUsuario }</td>
				        <td>${usuarioTO.nombre }</td>
				        <td>${usuarioTO.apPaterno }</td>
				        <td>${usuarioTO.apMaterno }</td>
				        <td>${usuarioTO.perfil.descripcion }</td>
				        <td>
				        	<c:choose>
				        		<c:when test="${usuarioTO.estatus == 1}"><span class="status verde">Activo</span></c:when>
				        		<c:otherwise><span class="status rojo">Inactivo</span></c:otherwise>
				        	</c:choose>
				        </td>
				        <makeit:seguridad permiso="3">
				        <td class="acciones"><a href="#" onclick="actualizaUsuario(${usuarioTO.idUsuario});"><span class="glyphicon glyphicon-pencil" aria-hidden="true"></span></a></td>
				        </makeit:seguridad>
				        <makeit:seguridad permiso="4">
				        <td class="acciones"><a href="#" onclick="eliminaUsuario(${usuarioTO.idUsuario},${index.index});"><span class="glyphicon glyphicon-trash" aria-hidden="true"></span></a></td>
				        </makeit:seguridad>
				      </tr>
		    	</c:forEach>
		    </tbody>
			</table>
		</div>
	</div>
</section>
<form id="actualizaUsuarioFrm" name="actualizaUsuarioFrm">
	<input type="hidden" name="idUsuario" id="idUsuario">
</form>

<script type="text/javascript">

function actualizaUsuario(idUsuario) {
	$("#actualizaUsuarioFrm").find("#idUsuario").val(idUsuario);
	realizaPost('./muestraModuloActualizacionUsuario.do', '#actualizaUsuarioFrm', '#divPrincipal', 'divPrincipal');
}

function eliminaUsuario(idUsuario,index) {
	
	var $alertObj = $.confirm({
	    title: 'Confirmaci&oacute;n',
	    content: '&#191;Seguro que desea eliminar el registro?',
	    buttons: {
	    	confirm: {
	    		text: 'Aceptar',
	    		action: function () {
	    			$("#actualizaUsuarioFrm").find("#idUsuario").val(idUsuario);
	    			
	    			$.post("./bajaUsuario.do", $("#actualizaUsuarioFrm" ).serialize(), function(data) {
	    				
	    				muestraMensaje(data);
	    				if(data.indexOf("FPE001") != -1) {
	    					$("#row" + index).remove();
	    				} else if(data.indexOf("FPI001") != -1) {
	    					$("#btnAceptarBusqueda").click();
	    				}
	    				
	    			});
	    			
	    		}
	    	},
	    	cancel: {
	            text: 'Cancelar',
	            btnClass: 'btn-blue',
	            keys: ['enter', 'shift'],
	            action: function(){}
	        }
	    }
	});
}



$(document).ready(function(){
	$('#display').DataTable({
		search: {
    	    'caseInsensitive': true
    	  }
	});
	
});

</script>
