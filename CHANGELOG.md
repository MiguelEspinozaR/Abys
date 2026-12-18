# Changelog

Todos los cambios notables de este proyecto se documentan en este archivo.
El formato está basado en [Keep a Changelog](https://keepachangelog.com/es/1.1.0/)
y este proyecto sigue [SemVer](https://semver.org/lang/es/).

## [No publicado]

## [1.1.0] - 2026-12-18

### Añadido

- **Herramientas del calendario en Registrar**: barra segmentada **Trabajo / Pago / Quitar**
  sobre el calendario, como `CalendarioDias` del web. El toque en un día aplica la herramienta
  activa (`Trabajo` alterna el día trabajado, `Pago` fija la fecha de pago y `Quitar` elimina el
  día y limpia la fecha de pago si coincidía). Tras guardar, la herramienta vuelve a `Trabajo`.
- Tests de `RegistrarViewModel` para el despacho de las tres herramientas.

### Corregido

- En Registrar no había forma de fijar la **fecha de pago** desde el calendario: el callback
  existía pero el día solo se marcaba/quitaba con toque y toque largo. Ahora se usa la
  herramienta `Pago` como en la web.

### Verificación

- `:app:testDebugUnitTest` → 97 tests / 14 suites, 0 fallos.
- `:app:assembleDebug` → OK; `:app:lintDebug` → 0 errores / 50 warnings.

## [1.0.0] - 2026-11-27

Alineación con **Abys 1.0.0** y cierre de los flujos que faltaban para usar la app de punta a punta.

### Añadido

- **CRUD de cuentas** en Configuración: crear, editar, eliminar (soft delete), cambiar tasa con
  opción de aplicar a pendientes, historial de tasas y subir/cambiar/quitar **QR** con Photo Picker.
- **CRUD de fuentes** en Configuración: crear, editar, eliminar, selector de color (paleta + hex
  validado), split automático con modo y subir/cambiar/quitar **logo**.
- **Validaciones de cuenta de v1.0.0** en cliente (`ValidarCuentaUseCase`): alias ≤ 100,
  banco ≤ 100, número ≤ 50, con mensajes es-BO antes de encolar la operación.
- **Comprobante opcional** en Registrar: Photo Picker, validación de tipo y tamaño, copia a
  almacenamiento persistente y subida multipart tras crear el pago.
- **Miniatura y zoom del comprobante** en el detalle de Ingresos, con soporte de rutas locales
  aún no sincronizadas.
- Utilidad `ArchivosLocales` (PNG/JPG/WEBP/GIF, ≤ 10 MB) con copia a `filesDir/adjuntos`.
- Tests de `ValidarCuentaUseCase` y `ArchivosLocales`.

### Cambiado

- El QR/logo se guarda localmente y se sube por la cola; la entidad queda en `PENDING_UPDATE`
  hasta confirmar.
- `logo_ruta` solo se envía al backend si es `/uploads/...` o una URL; una ruta local pendiente
  nunca viaja como ruta remota.
- `README.md` y este `CHANGELOG.md` añadidos; grafo de conocimiento regenerado.

### Corregido

- El borrado de QR/logo encolaba un `UPLOAD` sin archivo y terminaba en error fatal; ahora se
  encolan operaciones explícitas `DELETE_QR` / `DELETE_LOGO`.
- Los cambios de QR/logo no marcaban la entidad como pendiente de sincronizar.

### Verificación

- `:app:testDebugUnitTest` → 93 tests / 13 suites, 0 fallos.
- `:app:assembleDebug` → OK.
- `:app:lintDebug` → 0 errores / 50 warnings.
- Grafo: 3074 nodos · 9746 aristas · 210 comunidades.

## [0.4.1] - 2026-11-25

Porte del comportamiento web 0.4.0–0.4.1.

### Añadido

- **Defaults de registro** configurables en Configuración → Registro (método de pago y modo de
  registro), persistidos con `GET/PUT /settings/registrar` y aplicados al abrir Registrar.
- **Puntos por fuente** en el calendario de Registrar (hasta 3 colores por día, con leyenda).
- **Realizar (N)** en Splits: selección de transferencias pendientes con subtotal en vivo y
  confirmación en dos pasos.
- Cuenta **General** excluida del pendiente, pero visible con valor informativo y deshabilitada.
- Pestaña **App** en Configuración: URL editable, presets público/emulador, prueba de conexión y
  sincronización manual.

### Cambiado

- Tras guardar un pago se permanece en Registrar con el formulario limpio y los defaults aplicados.
- El modo de redondeo inicial sale de `split_modo_default`.
- Backend público (`https://test3.mikylab.com/api/v1`) como URL por defecto.

## [0.3.0] - 2026-11-18

Contrato 0.3.0 y dashboard v2.

### Añadido

- **Monto por día trabajado**: los días viajan como `{ fecha, monto_enteros }` y el total del pago
  se deriva de su suma.
- **Registro híbrido**: modos detallado y distribuido, con redondeo `preciso`, `redondeado` y
  `enteros` y residuo al último día.
- **Dashboard v2** calculado localmente sobre Room: KPIs de 30 días e histórico, gráficos
  semanal/mensual/anual y distribución por fuente, con alternativa textual.
- Splits y transacciones con snapshots de alias y tasa.

### Cambiado

- El total del pago deja de enviarse en los requests (evita `422 TOTAL_DESINCRONIZADO`).
- `GET /dashboard/summary` sin `mes`/`anio`; histórico sin serie de tendencia.

### Eliminado

- OCR del comprobante (eliminado también del web en 0.3.0); se conserva el adjunto.

## [0.1.0] - 2026-11-14

Primera base funcional.

### Añadido

- Capa de datos offline-first: Room (entidades, DAOs, base de datos), Retrofit/OkHttp,
  repositorios, cola de sincronización y WorkManager.
- Seguridad de configuración con `EncryptedSharedPreferences`.
- UI mínima en Compose con navegación y las pantallas principales.
