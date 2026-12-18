# Abys — Android

Cliente **Android nativo** de [Abys](Abys), el gestor personal de ingresos laborales en
bolivianos (BOB). Replica el comportamiento de la app web (v1.0.0) contra el **mismo backend**
(`/api/v1`) y funciona **offline-first**: todo se lee y se escribe primero en el dispositivo, y se
sincroniza en segundo plano.

- **Lenguaje / UI:** Kotlin + Jetpack Compose + Material 3.
- **Arquitectura:** Clean Architecture (`data` · `domain` · `presentation`) + MVVM con estado
  unidireccional (`UiState`).
- **Persistencia local:** Room (SQLite) como *single source of truth* de la UI.
- **Red:** Retrofit + OkHttp + kotlinx.serialization contra `/api/v1`.
- **Sincronización:** WorkManager (periódica, al abrir la app y al recuperar conectividad) con cola
  de operaciones pendientes y reintentos.
- **Seguridad:** URL y credenciales en `EncryptedSharedPreferences`; sin secretos en el código.
- **Imágenes:** Coil, con Photo Picker para QR, logos y comprobantes.

---

## Funcionalidades

| Pantalla | Equivalente web | Qué hace |
|---|---|---|
| **Dashboard** | `/` | KPIs de 30 días e histórico, gráficos semanal/mensual/anual, distribución por fuente, historial. Calculado localmente sobre Room. |
| **Registrar** | `/registrar` | Alta de pagos con un **monto por día trabajado** (total derivado), modo detallado o distribuido (`preciso`/`redondeado`/`enteros`), calendario con herramientas **Trabajo / Pago / Quitar** y puntos por fuente, notas y comprobante opcional. Tras guardar permanece en la pantalla con el formulario limpio. |
| **Ingresos** | `/ingresos` | Listado con filtros (rango, fuente, método), detalle expandible, edición, borrado, miniatura y **zoom del comprobante**, generación de split. |
| **Splits** | `/splits` | Cálculo por fuente, pendiente por cuenta, "Ver datos", selección de transferencias y **Realizar (N)** en dos pasos. La cuenta **General (reserva)** no suma al pendiente. |
| **Configuración** | `/configuracion` | CRUD de **cuentas** (tasa, historial, QR) y **fuentes** (color, split automático, logo), modo de cálculo por defecto, defaults de registro y pestaña **App**. |
| **Salud** | `/health` | Estado del backend y de la base de datos. |

**Pestaña App (extra Android):** URL del backend editable y persistida cifrada, presets
(**Público** `test3.mikylab.com` / **Emulador** `10.0.2.2:8080`), *Probar conexión* (`GET /health`),
sincronización manual y contador de pendientes con el último error.

### Reglas de negocio respetadas

- Montos en **centavos enteros** (`monto_enteros`, `26500` = 265,00 Bs) y tasas en **basis points**
  (`tasa_bps`, `2000` = 20 %). La conversión ocurre solo en presentación.
- Zona horaria **`America/La_Paz`** (UTC−4) para fechas de negocio.
- Errores del backend `{ "error": { "code", "message", "details" } }`.
- El **total del pago es derivado** (Σ de sus días): no se envía en los requests, evitando
  `422 TOTAL_DESINCRONIZADO`.
- Soft delete e inmutabilidad de snapshots históricos.
- Límites de cuenta de v1.0.0 validados en cliente: alias ≤ 100, banco ≤ 100, número ≤ 50.
- Archivos: PNG/JPG/WEBP/GIF y ≤ 10 MB (paridad con el web).

---

## Arquitectura

```
app/src/main/java/com/mikylab/abys/
├── core/            # dinero, fechas, red, seguridad, archivos, resultados, DI
├── data/
│   ├── local/       # Room: entidades, DAOs, relaciones, base de datos
│   ├── remote/      # Retrofit: API, DTOs y mappers
│   ├── repository/  # implementaciones offline-first
│   └── sync/        # cola de operaciones, PushProcessor, workers
├── domain/
│   ├── model/       # modelos de negocio
│   ├── repository/  # interfaces
│   ├── usecase/     # validaciones y distribución
│   └── split/       # cálculo de splits (espejo de splitcalc)
└── presentation/    # Compose + ViewModels por feature
    ├── dashboard/ registrar/ ingresos/ splits/ configuracion/ health/
    ├── navigation/ components/ theme/
```

**Flujo offline-first**

1. La UI observa `Flow`s de Room y escribe a través de repositorios.
2. Cada escritura actualiza Room y encola una operación (`UPSERT`, `DELETE`, `UPLOAD`,
   `SET_RATE`, `RECALC`, `REALIZE`, `DELETE_QR`, `DELETE_LOGO`, …).
3. `PushProcessor` envía la cola en orden (`createdAt ASC`), se detiene ante errores reintentables
   y guarda el último error; los workers de WorkManager reintentan con backoff.
4. El pull reconcilia `localId` ↔ `serverId` y reemplaza snapshots cuando el servidor es autoridad
   (p. ej. transacciones de un split).

Documentación viva:

- [`docs/api-contract.md`](docs/api-contract.md) — endpoints, DTOs, errores y convenciones.
- [`docs/data-model.md`](docs/data-model.md) — mapeo backend → Room y estrategia de sync.
- [`docs/feature-matrix.md`](docs/feature-matrix.md) — matriz web → Android con textos y estados.
- [`docs/parallel-plan.md`](docs/parallel-plan.md) — partición de trabajo por áreas.
- [`docs/graphify.md`](docs/graphify.md) — uso del grafo de conocimiento.

---

## Requisitos

- **JDK 17**.
- **Android SDK 36** (compile/target) y `minSdk 26`.
- Gradle se resuelve con el wrapper incluido (`gradlew` / `gradlew.bat`).
- Para validar contra el backend local: Go + PostgreSQL y el backend de `Abys/backend` en
  `localhost:8080` (opcional; por defecto la app apunta al backend público).

---

## Compilar y probar

```bash
# Linux / macOS
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
./gradlew :app:lintDebug
```

```powershell
# Windows
.\gradlew.bat :app:assembleDebug
.\gradlew.bat :app:testDebugUnitTest
.\gradlew.bat :app:lintDebug
```

El APK de debug queda en:

```
app/build/outputs/apk/debug/app-debug.apk
```

> No compilar con `--offline` si la caché de artefactos no está completa (`aapt2` puede fallar).

---

## Configuración del backend

| BuildConfig | Valor | Uso |
|---|---|---|
| `DEFAULT_BASE_URL` | `https://test3.mikylab.com/api/v1` | Backend público por defecto |
| `PRODUCTION_BASE_URL` | `https://test3.mikylab.com/api/v1` | Preset "Público" |
| `EMULATOR_BASE_URL` | `http://10.0.2.2:8080/api/v1` | Preset "Emulador" (host desde AVD) |

La URL efectiva se puede cambiar en **Configuración → App**; se normaliza a `/api/v1` y se guarda
cifrada. Los estáticos (`/uploads/...`) se resuelven sin el prefijo `/api/v1`.

---

## Grafo de conocimiento

El repositorio versiona `graphify-out/` (sin la caché) para consultar el grafo en cualquier máquina.
Se regenera con:

```bash
graphify update .
# o, tras refactors que eliminan código:
graphify update . --force
```

Consultas habituales:

```bash
graphify query "flujo de sincronizacion offline" --budget 1200
graphify explain SyncScheduler
graphify path "RegistrarViewModel" "PagoRepositoryImpl"
```

Ver [`docs/graphify.md`](docs/graphify.md) para el uso desde agentes (subagente/MCP).

---

## Estado

- Versión de la app: **1.1.0** (`versionName`, `versionCode 2`), con paridad funcional sobre Abys 1.0.0.
- Verificación actual: **97 tests / 14 suites**, `assembleDebug` OK y `lintDebug` con
  **0 errores / 50 warnings**.
- `Abys/` es el repositorio de referencia (backend + web) y **no se modifica** desde este proyecto.

Cambios por versión en [`CHANGELOG.md`](CHANGELOG.md).
