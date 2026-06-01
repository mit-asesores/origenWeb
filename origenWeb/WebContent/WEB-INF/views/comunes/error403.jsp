<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:useBean id="now" class="java.util.Date" />
<fmt:formatDate var="year" value="${now}" pattern="yyyy" />


<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<title>Administración OrigenWeb</title>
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
<link href="./css/parsley.css" rel="stylesheet">

<!--[if lt IE 9]>
  <script src="https://oss.maxcdn.com/html5shiv/3.7.2/html5shiv.min.js"></script>
  <script src="https://oss.maxcdn.com/respond/1.4.2/respond.min.js"></script>
<![endif]-->
</head>


  <body>
  	<div class="container">
		<div class="row">
        	<div class="col-md-12">            	
                   	<p><h3 class="text-center">Ups! Ha ocurrido un problema</h3></p>
                   	<p><b><h2 class="text-center">${mensajeErrorTO.mensaje}</h2></b></p>                   	 
            </div>
        </div>
        <div class="row">
        	<div class="col-md-12" style="text-align: center;">
        		<img src="./images/error-status.svg" alt="Error" width="80%" height="80%">
            </div>
       </div>
       <div class="row">
        	<div class="col-md-12">
        		<p><b><h4 class="text-center">Por favor vuelva a intentarlo o contacte al administrador de la aplicaci&oacute;n.</h4></b></p>
            </div>
       </div>
        <div class="row">
        	<div class="col-md-4"></div>
            <div class="col-md-4">
            	<a href="./muestraLogin.do" id="btnInicio" class="btn btn-sm btn-block gpi-azul"><i class="fa fa-arrow-circle-o-left" aria-hidden="true"></i>&nbsp;Ir al inicio</a>
            </div>
        </div>
    </div>
    
    
    

  </body>
  
</html>