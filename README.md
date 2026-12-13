# Gestor de Gastos CLI con IA

Una aplicación de línea de comandos (CLI) desarrollada en **Java** para registrar gastos personales, analizar patrones de consumo y obtener consejos financieros automáticos generados por Inteligencia Artificial.

## Características

- **Registro de gastos:** Añade gastos con cantidad, categoría y descripción.
- **Persistencia local:** Los datos se guardan automáticamente en un archivo de texto plano (`gastos.txt`) para no perder la información al cerrar la app.
- **Análisis de datos:** Calcula totales y porcentajes por categoría usando **Java Streams**.
- **Consejos con IA:** Se conecta a la API de OpenAI (o Groq) para analizar tus gastos y darte 3 recomendaciones personalizadas.
- **Modo Offline:** Si no hay conexión o no hay API Key configurada, el sistema devuelve consejos locales predefinidos (resiliencia).

## Tecnologías usadas

- **Java 17+** (Records, Streams, Switch expressions).
- **HttpClient** (nativo de Java) para las peticiones a la API de IA.
- **Manejo de archivos** (I/O) para la persistencia local.

## Cómo ejecutarlo

1. Clona este repositorio:
   ```bash
   git clone https://github.com/TU_USUARIO/gestor-gastos.git
