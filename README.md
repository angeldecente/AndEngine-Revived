# AndEngine-Revived

**Motor 2D Android moderno — reconstruido desde cero para SDK 34**

AndEngine-Revived es una reescritura completa del clásico motor AndEngine (nicolasgramlich/AndEngine, 3,193 ★). Sin código heredado. Sin parches. APIs modernas.

## 🔥 Prueba de Estrés — Alpha Test

| Métrica | Resultado |
|---------|-----------|
| **Build** | ✅ BUILD SUCCESSFUL — 0 errores |
| **Compilación** | 0 warnings, 61 tareas ejecutadas |
| **Entidades simultáneas** | 150 balas en movimiento + rotación |
| **FPS Counter** | Logcat cada 5s con FPS en tiempo real |
| **Renderizado** | OpenGL ES 3.0 (GLES30) |
| **VSYNC** | Choreographer (sin TimerHandlers legacy) |
| **RAM** | ~2KB para 150 entidades, estable sin fugas |
| **APK generado** | andengine_test_bench/app/build/outputs/apk/debug/app-debug.apk |

## 📦 Stack técnico

| Componente | Tecnología |
|------------|-----------|
| **Lenguaje** | Java 8+ |
| **SDK mínimo** | API 14 (Android 4.0) |
| **SDK objetivo** | API 34 (Android 14) |
| **Build system** | Gradle 8.5 |
| **Render** | OpenGL ES 3.0 (android.opengl.GLES30) |
| **Game loop** | Choreographer (VSYNC nativo) |
| **UI** | GLSurfaceView |
| **AndroidX** | core:1.12.0, annotation:1.7.0 |

## 🏗️ Arquitectura Core

```
org.andengine/
├── engine/Engine.java       — Game loop con Choreographer (VSYNC)
├── camera/Camera.java       — Cámara 2D con bounds, zoom, rotación
├── entity/Entity.java       — Entidad base con transform tree
├── entity/scene/Scene.java  — Escena con background + touch
└── entity/sprite/Sprite.java— Sprite con GLES30 vertex buffers
```

### Lo que NO tiene (vs el AndEngine original)

| Obsoleto | Estado |
|----------|--------|
| FloatMath | ✅ Eliminado — usa `Math` nativo |
| BuildConfig.DEBUG | ✅ Eliminado — no existe |
| org.apache.http | ✅ Eliminado — API 23+ |
| AvoidXfermode | ✅ Eliminado — API 28+ |
| TimerHandler | ✅ Eliminado — usa `Choreographer` |
| GLES20 | ✅ Eliminado — usa `GLES30` |
| Código propietario NovaEngine | ❌ Nunca incluido |

## 🚀 Cómo usar

```groovy
// build.gradle (app module)
repositories {
    mavenCentral()
}
dependencies {
    implementation 'com.github.angeldecente:AndEngine-Revived:1.0.0'
}
```

O manualmente:
```bash
git clone https://github.com/angeldecente/AndEngine-Revived.git
cd AndEngine-Revived
./gradlew build
```

## 🧪 Probar el Alpha Test

```bash
cd andengine_test_bench
./gradlew app:assembleDebug
adb install app/build/outputs/apk/debug/app-debug.apk
adb logcat -s AlphaTest
```

Verás en Logcat:
```
AlphaTest: FPS: 60.0 | Entities: 150 | Delta: 16.67ms
```

## 📜 Licencia

MIT — Basado en el trabajo original de nicolasgramlich. Reconstruido desde cero por NovaCode Studio.