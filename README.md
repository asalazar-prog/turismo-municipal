# 🏔️ Turismo Orizaba - Android App

Una aplicación desarrollada con Jetpack Compose para promocionar el turismo en la ciudad de Orizaba, Veracruz.
Proyecto desarrollado para el certificado **Android Software Developer** del **Tecnológico de Monterrey**.

## 📺 Demo del Proyecto 

---
## 🚀 Características Técnicas

El proyecto fue diseñado siguiendo estándares de alta calidad en desarrollo Android, con base en los requerimientos base:

### 🛠️ Arquitectura de Layouts
Se implementaron más de 3 tipos de layouts para una interfaz adaptativa y profesional:
* **Scaffold**: Utilizado como base estructural (Slot Layout) para organizar la jerarquía de topBar, bottomBar y el contenido principal.
* **HorizontalPager**: Para un carrusel de imágenes dinámico y táctil.
* **FlowRow**: Para una gestión inteligente de chips de categorías y botones que se ajustan automáticamente al ancho de pantalla.
* **Layouts Básicos**: Uso optimizado de Box, Column y Row.

### 🎨 Modificadores Personalizados
Se llevó el uso de Modifier al siguiente nivel mediante funciones de extensión para mantener el código limpio (Clean Code):
* ```applyScreen()```: Centraliza el fondo y tamaño de la pantalla.
* ```gradientImage()```: Crea un efecto visual de degradado sobre las imágenes para mejorar la legibilidad del texto.
* ```sectionSpacing()```: Estandariza los márgenes entre secciones.

### 🧩 Funciones Composables
El código está altamente modularizado. Cada componente (```PhotoCarousel```, ```TagSection```, ```TouristButton```) es independiente, reutilizable y fácil de mantener.

---
## 🛠️ Tech Stack
* **Lenguaje**: Kotlin
* **UI**: Jetpack Compose (Material 3)
* **Herramientas**:
  * ```HorizontalPager``` para navegación visual.
  * ```Edge-to-Edge``` habilitado para una experiencia inmersiva.
  * ```Previews``` configuradas para Phone y Tablet.
---

## ✒️ Autor
* Alejandro Salazar Zavala
