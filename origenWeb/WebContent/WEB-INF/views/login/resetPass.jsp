<!DOCTYPE html>
<html lang="es_MX">
<head>
<title>Recuperar Contraseña</title>
<meta charset="utf-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta name="description" content="">
<meta itemprop="description" content="" />
<meta name="author" content="MakeIT">

<!-- FAVICONS -->
<link rel="apple-touch-icon" sizes="180x180" href="images/favicons/apple-touch-icon.png">
<link rel="icon" type="image/png" sizes="32x32" href="images/favicons/favicon-32x32.png">
<link rel="icon" type="image/png" sizes="16x16" href="images/favicons/favicon-16x16.png">
<link rel="manifest" href="images/favicons/site.webmanifest">
<link rel="mask-icon" href="images/favicons/safari-pinned-tab.svg" color="#e3212b">
<link rel="shortcut icon" href="images/favicons/favicon.ico">
<meta name="msapplication-TileColor" content="#e3212b">
<meta name="msapplication-config" content="images/favicons/browserconfig.xml">
<meta name="theme-color" content="#ffffff">
    
<!-- CSS -->
<link href="./css/style.css" rel="stylesheet">

<!--[if lt IE 9]>
  <script src="https://oss.maxcdn.com/html5shiv/3.7.2/html5shiv.min.js"></script>
  <script src="https://oss.maxcdn.com/respond/1.4.2/respond.min.js"></script>
<![endif]-->
</head>

<body class="login">


<div class="container-small">
	<form class="form-signin" id="formReset" action="#" method="post" data-parsley-validate>
		<input type="hidden" id="tokenResetPwd" name="tokenResetPwd" value="${token}">
		<h1><img src="images/logo-ferpano.png" alt="Logo Ferpano"></h1>
		<h2>Recuperar Contraseña</h2>

	   <label for="inputUser">Usuario</label>
	   <input type="text" id="cveUsuario" name="cveUsuario" class="form-control" value="${cveUsuario}">
	   <label for="inputPassword">Nueva Contraseña</label>
	   <input type="password" id="password" name="password" class="form-control" required>
	   <label for="inputPassword">Confirmar contraseña</label>
	   <input type="password" id="password2" name="password2" class="form-control" required>

	   <button class="btn btn-lg gpi-azul" type="submit">Aceptar</button>
	 </form>
	 <p class="form-control"><a id="cancelar" name="cancelar" href="./muestraLogin.do">Cancelar</a></p>
</div><!--container-->


<!-- ======== JS ======== -->
<script src="https://ajax.googleapis.com/ajax/libs/jquery/1.11.1/jquery.min.js"></script>
<script src="./js/bootstrap.min.js"></script>
<script type="text/javascript" src="./js/jquery.min.js"></script>
<script type="text/javascript" src="./js/parsley.js"></script>

<script type="text/javascript">
$(function() {
	$("#cveUsuario").prop('readonly', true);
$('#formReset').parsley().on('field:validated', function() {
    var ok = $('.parsley-error').length === 0;
    $('.bs-callout-info').toggleClass('hidden', !ok);
    $('.bs-callout-warning').toggleClass('hidden', ok);
  })
  .on('form:submit', function() {
	
  });
  
$("#formReset").submit(function(event) {
	event.preventDefault();
	  if($("#formReset").find("#password").val()===$("#formReset").find("#password2").val()){
			$.post("./reseteaPassword.do", $("#formReset").serialize(), function(data) {
				alert(data);
				$("#cancelar").click();
			});
		}
	  else{
		  alert('Las contraseñas son diferentes');
		  return false;
	  	}
	
	});
	
$("#cancelar").click(function() {
	window.location="./muestraLogin.do";
});
});
</script>

</body>
</html>
