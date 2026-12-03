# DAVID SISA - EXAMEN REQUISITOS Y 

- Esta hecho en Spring Boot, y requiere JAVA 21.
- Para probar puede usar el PowerShell usando el mismo comando mostrado en el .pdf adjunto en la raiz del propio Proyecto
- Utilizar IDEA ya que las dependencias se instalan facil.
- realizar docker compose up --build para levantar Spring con la imagen y a empezar a ver.


## RESPUESTA PREGUNTA: 

- ¿por qué puede fallar y cómo lo corregiría?

- Por direccion incorrecta: 
dentro del contenedor, el localhost apunta al propio contenedor de entrada. 
En Compose debe usarse http://procesador:8081.
- 