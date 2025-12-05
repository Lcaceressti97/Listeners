ENTERPRISE APPLICATION FRAMEWORK SERVICE

- Crear (si no existe) en el directorio WEB-INF el archivo sun-jaxws.xml con el siguiente contenido:

	<?xml version="1.0" encoding="UTF-8"?>
	<endpoints version="2.0" xmlns="http://java.sun.com/xml/ns/jax-ws/ri/runtime">
		<endpoint implementation="hn.com.tigo.eaf.ws.EnterpriseApplicationFramework" name="EnterpriseApplicationFramework" url-pattern="/EnterpriseApplicationFramework"/>
	</endpoints>
	
- Adicionar (si no existen) las siguientes líneas al archivo web.xml:

	<listener>
		<listener-class>com.sun.xml.ws.transport.http.servlet.WSServletContextListener</listener-class>
	</listener>
	<servlet>
		<servlet-name>EnterpriseApplicationFramework</servlet-name>
		<servlet-class>com.sun.xml.ws.transport.http.servlet.WSServlet</servlet-class>
		<load-on-startup>1</load-on-startup>
	</servlet>
	<servlet-mapping>
		<servlet-name>EnterpriseApplicationFramework</servlet-name>
		<url-pattern>/EnterpriseApplicationFramework</url-pattern>
	</servlet-mapping>