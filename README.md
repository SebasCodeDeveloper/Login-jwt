<h2 align="center">
  <img src="https://raw.githubusercontent.com/devicons/devicon/master/icons/spring/spring-original.svg" width="45px" />
  <strong>Authentication Service – Spring Security & JWT</strong>
</h2>

<p align="center">
Microservicio de autenticación desarrollado con <strong>Spring Boot</strong> y <strong>Spring Security</strong>, basado en un modelo <strong>Stateless</strong> utilizando <strong>JSON Web Tokens (JWT)</strong>. 
La solución garantiza control de acceso seguro, validación de credenciales y protección criptográfica siguiendo principios de Clean Code y arquitectura desacoplada.
</p>

<p align="center">
  <img src="https://media.giphy.com/media/QssGEmpkyEOhBCb7e1/giphy.gif" width="180"/>
</p>

---
# 🚀 Authentication Architecture & Security Framework

Este repositorio contiene un **microservicio de autenticación de grado industrial**, diseñado bajo el paradigma de **Clean Code** y **SOLID Principles**.  
La solución implementa un flujo de autenticación **Stateless** utilizando **JSON Web Tokens (JWT)** con una capa de persistencia robusta en **MySQL**.

---

## 🏗️ Arquitectura del Sistema

El proyecto sigue una **estructura en capas** para garantizar el desacoplamiento y la facilidad de mantenimiento:

- **Controller Layer**  
  Gestión de endpoints RESTful y validación de esquemas de entrada.

- **Service Layer**  
  Lógica de negocio, orquestación de servicios y hashing de credenciales.

- **Security Layer**  
  Filtros personalizados, interceptores de seguridad y gestión criptográfica.

- **Data Access Layer**  
  Repositorios optimizados mediante **Spring Data JPA**.

---

## 🔒 Estándares de Seguridad e Integridad

Para este desarrollo se aplicaron controles de calidad basados en normativas de **seguridad digital**:

- **Criptografía Avanzada**  
  Implementación de **HMAC-SHA512** para la firma de tokens, garantizando una entropía superior a **512 bits** según el estándar **RFC 7518**.

- **Hashing de Contraseñas**  
  Protección contra ataques de fuerza bruta mediante **algoritmos de derivación de claves**.

- **Validación de Insumos**  
  Filtrado de datos en tiempo de ejecución (**Runtime Validation**) para prevenir inyecciones y datos corruptos.

---

## 🧪 Reporte de Aseguramiento de Calidad (QA Report)

Como **Analista de Control y Calidad**, el desarrollo incluyó un ciclo de pruebas documentado.

### 📋 Matriz de Pruebas de Integración

| ID    | Caso de Prueba                         | Herramienta | Resultado Esperado          | Resultado Obtenido |
|------|----------------------------------------|-------------|-----------------------------|--------------------|
| TC-01 | Acceso a Endpoints Públicos            | Postman     | HTTP 201 Created            | ✅ Pass            |
| TC-02 | Validación de Acceso No Autorizado     | Postman     | HTTP 401 Unauthorized       | ✅ Pass            |
| TC-03 | Integridad de Hashing en DB            | MySQL       | Hash BCrypt Válido           | ✅ Pass            |
| TC-04 | Robustez de Firma JWT                 | JUnit       | Key Size ≥ 512 bits          | ✅ Pass            |

---

## 🛠️ Guía de Implementación (Setup)

### ✅ Requisitos Previos

- **JDK 21**
- **MySQL Server 8.0**
- **Maven 3.9+**

---

### ⚙️ Configuración de Variables de Entorno

Para asegurar la estabilidad del **Building Effective Model**, el proyecto requiere la siguiente configuración en `application.yml`:

```yaml
jwt:
  secret: ${JWT_SECRET_KEY} # Alfanumérico, mínimo 64 caracteres
  expiration: 86400000       # 24 horas en milisegundos
```

  <!-- dwdcdac-->
<div align="center">
  <h3>
    <img src='https://raw.githubusercontent.com/ShahriarShafin/ShahriarShafin/main/Assets/handshake.gif' width="60px" />
    For More Information, Please Check Out or Connect Me Via
  </h3>
</div>
<br>

</div>
<p align="center">
  <a href="mailto:sebatianpena950@gmail.com"  target="_blank">
    <img align="center" alt="TienHuynh-TN | Gmail" width="26px" src="https://github.com/SebasCodeDeveloper/SebasCodeDeveloper/blob/main/gmail.gif" />
  </a> &nbsp;&nbsp;
  
  <a href="https://www.linkedin.com/in/sebastian-penna-dev/" target="_blank">
    <img align="center" alt="TienHuynh-TN | Linkedin" width="43px" src="https://media3.giphy.com/media/a9eTxCdJhDU98Jp79g/giphy.gif" />
  </a> &nbsp;&nbsp;
  
  <a href="https://www.facebook.com/sebastian.pena.507464/" target="_blank">
      <img align="center"  width="44px" src="https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjExNHMwbHBtODN4c3R2cTBpMGl3MmF4d3E0ZHM0emF5NWs4YzF2MWE1dSZlcD12MV9zdGlja2Vyc19zZWFyY2gmY3Q9cw/pUAgNUnRUqxyx5PsHe/giphy.gif" />
  </a> &nbsp;&nbsp;
  
  <a href="https://www.instagram.com/sebas.720.pdc/" target="_blank">
    <img align="center" alt="TienHuynh-TN | Instagram" width="35px" src="https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjExM2s5ZG1qYmV1a2sybHV0eGt1ejhsNXhkc2t1OThyamozOWFzd29vMSZlcD12MV9zdGlja2Vyc19zZWFyY2gmY3Q9cw/rZAStCy2giIh7le1Gs/giphy.gif" />
  </a> &nbsp;&nbsp;
  
  <a href="https://github.com/SebasCodeDeveloper" target="_blank">
    <img align="center" alt="TienHuynh-TN | GitHub" width="26px" src="https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjExZW91YjQ0eHppM2c5bmluajMyN2VhaW1xeDY5djI0YXMyYm9nYjN0aCZlcD12MV9zdGlja2Vyc19zZWFyY2gmY3Q9cw/OFEabGCcVqsckIGn8G/giphy.gif" />
  </a> &nbsp;&nbsp;  
<br><br>

<div align="center">
  :heart_eyes: Thanks for watching my profile! Have a nice day! :wink: <br/>
  &copy; 2026 Johan Sebastian Peña Ordoñez
</div> 

<div align="center"> 
  <img src="https://media.giphy.com/media/v1.Y2lkPTc5MGI3NjExZW91YjQ0eHppM2c5bmluajMyN2VhaW1xeDY5djI0YXMyYm9nYjN0aCZlcD12MV9zdGlja2Vyc19zZWFyY2gmY3Q9cw/CwTvSiWflgCGKgz5eb/giphy.gif" width="10%"/>
	
  <img src="https://raw.githubusercontent.com/bornmay/bornmay/Update/svg/Bottom.svg" alt="Github Stats" />
</div>
