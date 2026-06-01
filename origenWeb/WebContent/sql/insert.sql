INSERT INTO CTL_PERFILES (`ID_PERFIL`, `PERFIL`, `DESCRIPCION`, `ESTATUS`) VALUES ('1', 'ADMINISTRADOR DEL SISTEMA', 'ADMINISTRADOR DEL SISTEMA', '1');
INSERT INTO CTL_PERFILES (`ID_PERFIL`, `PERFIL`, `DESCRIPCION`, `ESTATUS`) VALUES ('2', 'GERENTE', 'GERENTE', '1');




INSERT INTO origenWeb.CTL_PERMISOS (ID_PERMISO,DESCRIPCION,ESTATUS) VALUES (1,'CONSULTA_USUARIOS',1);
INSERT INTO origenWeb.CTL_PERMISOS (ID_PERMISO,DESCRIPCION,ESTATUS) VALUES (2,'CREA_USUARIOS',1);
INSERT INTO origenWeb.CTL_PERMISOS (ID_PERMISO,DESCRIPCION,ESTATUS) VALUES (3,'MODIFICA_USUARIOS',1);
INSERT INTO origenWeb.CTL_PERMISOS (ID_PERMISO,DESCRIPCION,ESTATUS) VALUES (4,'BORRA_USUARIOS',1);


-- PERFIL ADMINISTRADOR DE SISTEMA
INSERT INTO origenWeb.TBL_PERMISOS_PERFIL (ID_PERMISO,ID_PERFIL,ESTATUS) VALUES (1,1,1);
INSERT INTO origenWeb.TBL_PERMISOS_PERFIL (ID_PERMISO,ID_PERFIL,ESTATUS) VALUES (2,1,1);
INSERT INTO origenWeb.TBL_PERMISOS_PERFIL (ID_PERMISO,ID_PERFIL,ESTATUS) VALUES (3,1,1);
INSERT INTO origenWeb.TBL_PERMISOS_PERFIL (ID_PERMISO,ID_PERFIL,ESTATUS) VALUES (4,1,1);

-- PERFIL GERENTE
INSERT INTO origenWeb.TBL_PERMISOS_PERFIL (ID_PERMISO,ID_PERFIL,ESTATUS) VALUES (1,2,1);




INSERT INTO CTL_USUARIOS (ID_USUARIO,ID_PERFIL,NOMBRE,AP_PATERNO,AP_MATERNO,EMAIL,CVE_USUARIO,PWD,ESTATUS) 
VALUES (1,1,'MakeIT','DB','','make.it.pruebas@gmail.com','makeit','375a52cb87b22005816fe7a418ec6660',0);


INSERT INTO `CTL_USUARIOS` (`ID_USUARIO`, `ID_PERFIL`, `NOMBRE`, `AP_PATERNO`, `AP_MATERNO`, `EMAIL`, `CVE_USUARIO`, `PWD`, `ESTATUS`) VALUES
(2, 2, 'Luisa Fernanda', 'Aguirre', '.', 'fernanda@gmail.com', 'faguirre', 'b4573402d42076673e6c897e610784bb', 1);




INSERT INTO origenWeb.CTL_PROPIEDADES (`ID_PROPIEDAD`, `VALOR`, `DESCRIPCION`, `ESTATUS`) VALUES
(1, 'email_from', 'make.it.pruebas@gmail.com', 1),
(2, 'email_password', 'btabjwfdnllfqulq', 1),
(3, 'mail.transport.protocol', 'smtp', 1),
(4, 'mail.host', 'smtp.gmail.com', 1),
(5, 'mail.smtp.auth', 'true', 1),
(6, 'mail.smtp.port', '465', 1),
(7, 'mail.debug', 'false', 1),
(8, 'mail.smtp.socketFactory.class', 'javax.net.ssl.SSLSocketFactory', 1),
(9, 'mail.smtp.socketFactory.port', '465', 1),
(10, 'mail.smtp.socketFactory.fallback', 'false', 1),
(11, 'layout_header', '', 1),
(12, 'ftp_ftpPort', '21', 1),
(13, 'ftp_hostname', 'localhost', 1),
(14, 'ftp_password', 'gpi123', 1),
(15, 'ftp_root', 'c:	emp', 1),
(16, 'ftp_tipo', 'FTP', 1),
(17, 'ftp_username', 'gpi', 1),
(18, 'sftp_hostname', '34.94.83.20...', 1),
(19, 'sftp_password', '', 1),
(20, 'sftp_port', '22', 1),
(21, 'sftp_root', '/home/makeit/origenWeb/', 1),
(22, 'sftp_username', 'makeit', 1),
(23, 'ruta.logotipos.mis.empresas', 'D:\\\\Iesvs Arce\\\\MakeIT\\\\Proyectos\\\\origenWeb\\\\logotipos\\\\', 1);
COMMIT;


