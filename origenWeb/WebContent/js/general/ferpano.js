/**
 * 
 */

function realizaPost(url, idForm, divResult, idLoadingTarget) {
	
	var spinner = loading(idLoadingTarget);
	if(idForm != null) {

		$.post(url, $(idForm).serialize(), function(data){
			
			//SUCCESS
			//console.log("1:"+ data);
			$(divResult).empty().append(data);
			stopLoading(spinner);
			 
		}).fail(function(xhr) {
			//console.log("xhr("+ xhr.status +"): "+ xhr.responseText);
			stopLoading(spinner);
			
			//FAIL
			if (xhr.status === 403) {
				
				// Manejo específico para HTTP status 403 (SesionException)
				$("body").html(xhr.responseText);
				
			} else if (xhr.status === 500) {
				
				// Manejo específico para HTTP status 403 (MakeitException | NullPointerException)
				//$("body").html(xhr.responseText);
				alert(xhr.responseText);
			} else {
				// Manejo de otros errores
				console.error("Error en la solicitud AJAX:", xhr.statusText);
			}
		});
		
		
	} else {
		$.post(url, function(data){			
			$(divResult).empty().append(data);
			stopLoading(spinner);
		}).fail(function(xhr) {
			//console.log("xhr("+ xhr.status +"): "+ xhr.responseText);
			stopLoading(spinner);
			
			//FAIL
			if (xhr.status === 403) {
				
				// Manejo específico para HTTP status 403 (SesionException)
				//alert(xhr.responseText);
				$("body").html(xhr.responseText);
				
			} else if (xhr.status === 500) {
				
				// Manejo específico para HTTP status 403 (MakeitException | NullPointerException)
				//$("body").html(xhr.responseText);
				alert(xhr.responseText);
			} else {
				// Manejo de otros errores
				console.error("Error en la solicitud AJAX:", xhr.statusText);
			}
		});
	}
	
}

function loading(idTarget) {
	var opts = {
		lines : 13,
		length : 28,
		width : 14,
		radius : 38,
		scale : 0.25,
		corners : 1.0,
		opacity : 0.25,
		rotate : 0,
		direction : 1,
		speed : 1.5,
		trail : 60
	};
	var target = document.getElementById(idTarget);
	var spinner = new Spinner(opts).spin(target);
	
	return spinner;
}

function stopLoading(spinner) {
	spinner.stop();
}


function muestraMensaje(msg) {
	
	$.alert({
	    title: 'Mensaje',
	    content: msg
	});
	
}

function muestraMensajeConfirmacion(msg, idTab) {
	
	$.confirm({
	    title: 'Confirmaci&oacute;n',
	    content: msg,
	    buttons: {
	    	confirm: {
	    		text: 'Aceptar',
	    		action: function(){
	            	$(idTab).click();
	            }
	    	}
	        
	    }
	});
	
}


function muestraMensajeConfirmacionEliminar(url, idFrm, index) {
	
	var $alertObj = $.confirm({
	    title: 'Confirmaci&oacute;n',
	    content: '&#191;Seguro que desea eliminar el registro?',
//	    onContentReady: function () {
//	    	alert(this.buttons.html());
//	    	
//	    	this.$content.find('.btn-default').focus();
//	    },
	    buttons: {
	    	confirm: {
	    		text: 'Aceptar',
	    		action: function () {
	    			
	    			$.post(url, $(idFrm).serialize(), function(data) {
	    				
	    				muestraMensaje(data);
	    				if(data.indexOf("FPE001") != -1) {
	    					$("#row" + index).remove();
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

