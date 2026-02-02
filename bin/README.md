# Laboratorio U3L2 – Suite de pruebas + CI/CD + Cobertura (Eclipse + Maven)

Este proyecto está preparado para cumplir los pasos del documento **MDS-30746-U3L2**:
- Pruebas automatizadas con **JUnit (Jupiter)**
- Cobertura con **JaCoCo** (mínimo 70% líneas y métodos)
- Pipeline **GitHub Actions** (checkout → mvn clean test → jacoco:report)

## 1) Requisitos
- Java **17**
- Maven (incluido en Eclipse o instalado)

> Nota: la guía menciona JUnit Jupiter 6.x. En Maven Central la versión estable es 5.x; por eso el `pom.xml` usa `5.10.2`. Si en tu entorno ya existe 6.x, puedes cambiar la propiedad `junit.jupiter.version`.

## 2) Abrir en Eclipse
1. `File` → `Import...` → `Maven` → `Existing Maven Projects`
2. Selecciona la carpeta del proyecto (donde está `pom.xml`)
3. `Finish`

Si no descarga dependencias:
- Click derecho en el proyecto → `Maven` → `Update Project...` → `OK`

## 3) Ejecutar pruebas
### En Eclipse (JUnit)
- Abre `src/test/java/vistas/CitasServiceTest.java`
- Click derecho → `Run As` → `JUnit Test`

### Con Maven
- Click derecho proyecto → `Run As` → `Maven test`

## 4) Generar y ver cobertura (JaCoCo)
Ejecuta:
- `Run As` → `Maven build...` y en Goals coloca:
  - `clean test`

Luego abre el reporte:
- `target/site/jacoco/index.html`

Si la cobertura es < 70%, Maven falla por el **jacoco-check**.

## 5) Pipeline CI/CD
El workflow está en:
- `.github/workflows/ci.yml`

Al hacer `push` o `pull_request` GitHub Actions ejecuta:
- `mvn -B clean test`
- `mvn -B jacoco:report`
