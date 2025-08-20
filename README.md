# 📚 Book Catalog CLI (Spring Boot)

Aplicación de consola desarrollada con Spring Boot + Java 21 que permite consultar, registrar y listar libros y autores a través de una interfaz de línea de comandos (CLI).

La app levanta un contexto de Spring Boot pero funciona como un programa de consola interactivo, evitando endpoints web.

---
## ✨ Funcionalidades

🔍 Buscar libro por título (modo menú y modo rápido).
📖 Listar libros registrados con su idioma.
👩‍💻 Listar autores.
🧬 Listar autores vivos en un año específico.
🌍 Listar libros por idioma (ejemplo: eng, spa, fra).
⌨️ Modo rápido: si ingresas texto que no corresponde a una opción del menú, se interpreta como búsqueda por título inmediata.
👋 Salida limpia de la aplicación al seleccionar 0.

---

##🏗️ Arquitectura

El proyecto sigue una arquitectura sencilla en capas:

- model → Entidades (Book, Author).

- repository → Acceso a datos (in-memory o persistente, según implementación).

- services → Lógica de negocio (ej: BookService).

- console → Entrada principal tipo CLI (ConsoleApp).

---

## ⚙️ Requisitos previos
- Java

- Maven

- Git (opcional)

---


