# Graph Report - abys-gestion  (2026-12-18)

## Corpus Check
- 373 files · ~353,564 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 22 file(s) not represented in the graph (top: .xml 8, (none) 4, .properties 4)

## Summary
- 3102 nodes · 9807 edges · 216 communities (79 shown, 137 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 368 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `f3297284`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- RegistrarScreen.kt
- context.Context
- RegistrarPage.tsx
- github.com/gin-gonic/gin.Context
- WeeklyChart.tsx
- SplitsPage.tsx
- router.go
- EditarPagoDialog.tsx
- useHistorial.ts
- PagoDao
- forms-audit.cjs
- RegistrarViewModel.kt
- DashboardService
- AppResult
- react
- historial-audit.cjs
- Money
- SplitDao
- ModoCalculo
- Setup
- Percent
- testing.T
- AbysApi
- DashboardViewModel
- audit.cjs
- CuentaDao
- DataModule.kt
- IngresosViewModel
- AbysNavHost.kt
- format.ts
- api-errors.ts
- Pago
- CuentaDetalleDialog.tsx
- SplitsViewModel
- Charts.kt
- DateFormats.kt
- EditarPagoDialog
- ConfiguracionViewModel
- FuentesTab.tsx
- AbysApi.kt
- aa-audit.cjs
- FuenteDao
- opencode.json
- RegistrarViewModel
- PushProcessor.kt
- PushProcessor
- hooks.ts
- compilerOptions
- Theme.kt
- DashboardRepositoryImplTest
- components.json
- AbysDatabase
- FuenteRepo
- package.json
- compilerOptions
- AbysApiProvider
- SyncScheduler
- Pago
- dependencies
- HealthScreen.kt
- SettingsRepositoryImpl.kt
- uiStore.ts
- SecureStore
- Routes.kt
- DashboardDtos.kt
- 000001_create_schema.up.sql
- ref
- ComprobanteDropzone.tsx
- PagoRepositoryImpl.kt
- PagoRepositoryImplTest
- computeIndicator
- chartLogic.ts
- DashboardViewModelTest
- audit-baseline.cjs
- DashboardDao
- MonthlyYearlyCharts.tsx
- probe-ac2.cjs
- PullProcessor
- deploy.sh
- tsconfig.json
- .actualizarFuente
- scripts
- HealthRepository
- stop.sh
- vite-env.d.ts
- IngresosScreen.kt
- 000005_add_split_config.up.sql
- status.sh
- AbysDatabase.kt
- Relations.kt
- abys

## God Nodes (most connected - your core abstractions)
1. `AppResult` - 76 edges
2. `SyncState` - 70 edges
3. `AbysApi` - 63 edges
4. `Money` - 54 edges
5. `react` - 53 edges
6. `ConfiguracionViewModel` - 52 edges
7. `SplitDao` - 49 edges
8. `Button()` - 49 edges
9. `ApiEnvelope` - 47 edges
10. `responderError()` - 47 edges

## Surprising Connections (you probably didn't know these)
- `Error` --references--> `AppError`  [EXTRACTED]
  app/src/main/java/com/mikylab/abys/data/sync/PushProcessor.kt → app/src/main/java/com/mikylab/abys/core/result/AppResult.kt
- `TestSummaryUsaRangoDe30Dias()` --calls--> `NewDashboardService()`  [INFERRED]
  Abys/backend/internal/service/dashboard_service_test.go → Abys/backend/internal/service/dashboard_service.go
- `TestValidacionCuentaInputInvalido()` --calls--> `NewCuentaHandler()`  [INFERRED]
  Abys/backend/internal/handler/validacion_entrada_test.go → Abys/backend/internal/handler/cuenta_handler.go
- `TestResponderErrorConservaDetails()` --calls--> `responderError()`  [INFERRED]
  Abys/backend/internal/handler/validacion_entrada_test.go → Abys/backend/internal/handler/errors.go
- `AbysApp()` --calls--> `RegistrarScreen()`  [EXTRACTED]
  app/src/main/java/com/mikylab/abys/presentation/navigation/AbysNavHost.kt → app/src/main/java/com/mikylab/abys/presentation/registrar/RegistrarScreen.kt

## Import Cycles
- 2-file cycle: `Abys/backend/internal/handler/settings_handler_test.go -> Abys/backend/internal/router/router.go -> Abys/backend/internal/handler/settings_handler_test.go`
- 3-file cycle: `Abys/backend/internal/handler/settings_handler_test.go -> Abys/backend/internal/router/integration_test.go -> Abys/backend/internal/router/router.go -> Abys/backend/internal/handler/settings_handler_test.go`

## Communities (216 total, 137 thin omitted)

### Community 0 - "RegistrarScreen.kt"
Cohesion: 0.07
Nodes (7): Miniatura(), CalendarioMes(), HerramientasCalendario(), LeyendaCalendario(), PuntoCalendario(), RegistrarScreen(), widthMonto()

### Community 1 - "context.Context"
Cohesion: 0.06
Nodes (34): NewConflict(), NewImmutable(), NewNotFound(), NewUnprocessable(), NewValidation(), scanCuenta(), mapPagoErr(), recalcularTotalPago() (+26 more)

### Community 2 - "RegistrarPage.tsx"
Cohesion: 0.13
Nodes (27): Campo, IDS_Campos, Obligatorio(), aplicarModo(), distribuir(), modos, esMetodoPago(), esModoRedondeo() (+19 more)

### Community 3 - "github.com/gin-gonic/gin.Context"
Cohesion: 0.08
Nodes (25): NewInternal(), mesAnio(), badRequest(), responderError(), NewFuenteHandler(), hoyLaPaz(), diasAInput(), NewPagoHandler() (+17 more)

### Community 4 - "WeeklyChart.tsx"
Cohesion: 0.21
Nodes (20): ChartLegend(), Swatch(), claveFuente(), filasApiladas(), filasDistribucion(), fuentesUnicas(), idPatron(), patronFill() (+12 more)

### Community 5 - "SplitsPage.tsx"
Cohesion: 0.14
Nodes (36): FiltrosRango(), PRESETS, SeccionAnio(), Card(), CardContent(), CardDescription(), CardHeader(), CardTitle() (+28 more)

### Community 6 - "router.go"
Cohesion: 0.13
Nodes (12): AddDiaRequest, CreatePagoRequest, CuentaRequest, DiaInput, FuenteRequest, GenerarSplitRequest, RegistrarSettingsRequest, SplitSettingsRequest (+4 more)

### Community 7 - "EditarPagoDialog.tsx"
Cohesion: 0.08
Nodes (75): ErrorSummary(), ItemError, Props, FieldError(), Props, Button(), Dialog(), DialogContent() (+67 more)

### Community 8 - "useHistorial.ts"
Cohesion: 0.07
Nodes (58): HistorialAgrupado(), HistorialAgrupadoProps, SeccionAnioProps, IngresosPage(), useFiltrosHistorial(), UseFiltrosHistorialResultado, AnioConDatos, filtrosDeAnio() (+50 more)

### Community 9 - "PagoDao"
Cohesion: 0.14
Nodes (3): PagoDao, DiaTrabajadoEntity, PagoEntity

### Community 10 - "forms-audit.cjs"
Cohesion: 0.06
Nodes (67): ac1(), ac2(), ac3(), ac4(), ac5(), ac6(), ac7(), ac8_ac9_ac10() (+59 more)

### Community 11 - "RegistrarViewModel.kt"
Cohesion: 0.14
Nodes (9): ModoCalculo, ENTEROS, PRECISO, REDONDEADO, PagoRepository, ConfiguracionUiState, PruebaConexion, HealthUiState (+1 more)

### Community 12 - "DashboardService"
Cohesion: 0.05
Nodes (39): NewDashboardHandler(), bloquesDelMes(), fuentesNoNulas(), rangoSemana(), rangoUltimos30(), sumarFuentes(), TestBloquesDelMes(), TestRangoSemana() (+31 more)

### Community 13 - "AppResult"
Cohesion: 0.11
Nodes (12): AppError, AppResult, Failure, Success, map(), onFailure(), onSuccess(), CuentaRepositoryImpl (+4 more)

### Community 14 - "react"
Cohesion: 0.09
Nodes (31): ErrorPage(), ErrorPageProps, PageLoader(), Alert(), AlertDescription(), AlertTitle(), alertVariants, badgeVariants (+23 more)

### Community 15 - "historial-audit.cjs"
Cohesion: 0.07
Nodes (57): ac1(), ac10(), ac2(), ac3(), ac4_ac5(), ac6(), ac7(), ac8() (+49 more)

### Community 16 - "Money"
Cohesion: 0.15
Nodes (10): Money, FilaDiaFuente, DashboardRepositoryImpl, BarraDia, BarraMes, BloqueMes, Distribucion, FuenteTotal (+2 more)

### Community 17 - "SplitDao"
Cohesion: 0.10
Nodes (10): SplitDao, SplitEntity, TransaccionEntity, SyncState, FAILED, PENDING_CREATE, PENDING_DELETE, PENDING_UPDATE (+2 more)

### Community 18 - "ModoCalculo"
Cohesion: 0.17
Nodes (7): SplitCalculator, CalculoException, ResultadoRecalculo, TasaCuenta, TransaccionCalculada, TransaccionRecalculo, SplitCalculatorTest

### Community 19 - "Setup"
Cohesion: 0.08
Nodes (47): main(), getEnv(), Load(), Connect(), NewCuentaHandler(), NewHealthHandler(), NewSettingsHandler(), TestSettingsRegistrarEndpoints() (+39 more)

### Community 20 - "Percent"
Cohesion: 0.05
Nodes (15): ArchivosLocales, Resultado, Error, Ok, ModoDistribucion, ENTEROS, PRECISO, REDONDEADO (+7 more)

### Community 21 - "testing.T"
Cohesion: 0.09
Nodes (41): leerMigracion(), TestMigration000006Backfill(), assertErrorValidacion(), contextoJSON(), TestResponderErrorConservaDetails(), TestValidacionCuentaDatosValidosYLegacy(), TestValidacionCuentaInputInvalido(), servirCORS() (+33 more)

### Community 22 - "AbysApi"
Cohesion: 0.13
Nodes (3): AbysApi, ApiEnvelope, EliminadoResponse

### Community 23 - "DashboardViewModel"
Cohesion: 0.12
Nodes (6): DashboardUiState, DashboardViewModel, Servidor, inicioDeSemana(), RangoHistorial, Seleccion

### Community 24 - "audit.cjs"
Cohesion: 0.08
Nodes (36): checkStaticCss(), { chromium }, BASELINE, compactCase(), compactFocus(), compactResults(), compareDesktopLayout(), countCategories() (+28 more)

### Community 25 - "CuentaDao"
Cohesion: 0.14
Nodes (4): CuentaDao, CuentaEntity, HistorialTasaEntity, GeneralRateHelper

### Community 26 - "DataModule.kt"
Cohesion: 0.12
Nodes (6): RepositoryModule, RoomTransactionRunner, TransactionRunner, SyncStatusRepositoryImpl, SyncEstado, SyncStatusRepository

### Community 27 - "IngresosViewModel"
Cohesion: 0.10
Nodes (5): FiltroPagos, FilaPago(), IngresosScreen(), IngresosUiState, IngresosViewModel

### Community 29 - "format.ts"
Cohesion: 0.11
Nodes (27): ListarDias(), CalendarioDias(), ColorSwatch(), Herramienta, HERRAMIENTAS, Props, valueToDate(), bpsToPercentNum() (+19 more)

### Community 30 - "api-errors.ts"
Cohesion: 0.09
Nodes (28): CampoCuenta, CampoEditarPago, CampoFuente, CampoGenerarSplit, CampoRegistrar, CampoTasa, ConfigErroresApi, ErrorApiLike (+20 more)

### Community 31 - "Pago"
Cohesion: 0.29
Nodes (9): aliasDe(), colorValido(), construirFuentesPorDia(), esColorHex(), FuenteDelDia, fuentesParaLeyenda(), FuentesPorDia, top3Fuentes() (+1 more)

### Community 32 - "CuentaDetalleDialog.tsx"
Cohesion: 0.15
Nodes (19): Checkbox(), idsParaReintento(), puedeRealizar(), textoConfirmacion(), CuentaDetalleDialog(), fechaEs(), Paso, Props (+11 more)

### Community 33 - "SplitsViewModel"
Cohesion: 0.08
Nodes (12): Percent, SplitRepositoryImpl, Split, Transaccion, SplitRepository, FilaTransaccion(), SplitsScreen(), CuentaConQr (+4 more)

### Community 34 - "Charts.kt"
Cohesion: 0.10
Nodes (15): DateFormats, BarChart(), DistributionPieChart(), etiquetaMes(), FilaApilada, LineChart(), StackedBarChart(), TextoVacioChart() (+7 more)

### Community 36 - "EditarPagoDialog"
Cohesion: 0.11
Nodes (10): centsToEditableBs(), formatBs(), parseBsToCents(), formatTasaBps(), centsToTexto(), DiaEditable, EditarPagoDialog(), parsearFecha() (+2 more)

### Community 37 - "ConfiguracionViewModel"
Cohesion: 0.06
Nodes (9): BaseUrlStore, Cuenta, DialogoCuenta(), DialogoEliminar(), DialogoFuente(), DialogoHistorial(), DialogoTasa(), ConfiguracionScreen() (+1 more)

### Community 38 - "FuentesTab.tsx"
Cohesion: 0.11
Nodes (53): ConfirmarDescarteDialog(), Props, AlertDialog(), AlertDialogAction(), AlertDialogCancel(), AlertDialogContent(), AlertDialogDescription(), AlertDialogFooter() (+45 more)

### Community 39 - "AbysApi.kt"
Cohesion: 0.21
Nodes (20): ApiErrorBody, ApiErrorEnvelope, CambioTasaResponse, CrearPagoResponse, CuentaDto, DiaTrabajadoDto, FuenteDto, HealthInfoDto (+12 more)

### Community 40 - "aa-audit.cjs"
Cohesion: 0.10
Nodes (17): { chromium }, fs, OUT, path, { chromium }, fs, OUT, path (+9 more)

### Community 42 - "opencode.json"
Cohesion: 0.07
Nodes (26): agents, android, android-deep, description, mode, model, permissions, system (+18 more)

### Community 43 - "RegistrarViewModel"
Cohesion: 0.06
Nodes (10): DiaTrabajadoDraft, ValidarPagoUseCase, HerramientaCalendario, PAGO, QUITAR, TRABAJO, RegistrarUiState, RegistrarViewModel (+2 more)

### Community 44 - "PushProcessor.kt"
Cohesion: 0.16
Nodes (11): ActualizarPagoRequest, AgregarDiaRequest, CambiarTasaRequest, CrearCuentaRequest, CrearFuenteRequest, CrearPagoRequest, DiaInputRequest, GenerarSplitRequest (+3 more)

### Community 45 - "PushProcessor"
Cohesion: 0.32
Nodes (9): PendingOperationEntity, PushProcessor, CallResult, Error, Ok, OpResult, Done, Fatal (+1 more)

### Community 46 - "hooks.ts"
Cohesion: 0.07
Nodes (49): FiltrosRangoProps, DashboardPage(), MES_TITULO(), tablaDistribucion(), tablaHistoricoRango(), TablaDatos(), TablaDatosFila, TablaDatosProps (+41 more)

### Community 47 - "compilerOptions"
Cohesion: 0.09
Nodes (22): compilerOptions, allowImportingTsExtensions, baseUrl, erasableSyntaxOnly, jsx, lib, module, moduleDetection (+14 more)

### Community 48 - "Theme.kt"
Cohesion: 0.10
Nodes (3): MainActivity, AbysColors, AbysTheme()

### Community 50 - "components.json"
Cohesion: 0.09
Nodes (21): aliases, components, hooks, lib, ui, utils, iconLibrary, menuAccent (+13 more)

### Community 51 - "AbysDatabase"
Cohesion: 0.06
Nodes (15): DatabaseModule, AbysDatabase, PendingOperationDao, SettingDao, SyncStateDao, AppSettingEntity, SyncStateEntity, SyncOutcome (+7 more)

### Community 52 - "FuenteRepo"
Cohesion: 0.18
Nodes (6): scanFuente(), NewFuenteService(), validarSplitAuto(), Fuente, FuenteRepo, FuenteService

### Community 53 - "package.json"
Cohesion: 0.11
Nodes (24): devDependencies, tailwindcss@^4.1.4, @tailwindcss/vite@^4.1.4, tw-animate-css@^1.2.5, @types/node@^22.13.10, @types/react@^19.0.10, @types/react-dom@^19.0.4, typescript@~5.8.2 (+16 more)

### Community 54 - "compilerOptions"
Cohesion: 0.11
Nodes (18): compilerOptions, allowImportingTsExtensions, erasableSyntaxOnly, lib, module, moduleDetection, moduleResolution, noEmit (+10 more)

### Community 55 - "AbysApiProvider"
Cohesion: 0.15
Nodes (4): ApiErrorParser, ParsedError, AbysApiProvider, safeApiCall()

### Community 56 - "SyncScheduler"
Cohesion: 0.07
Nodes (4): AbysApplication, ConnectivityMonitor, NetworkCallback, SyncScheduler

### Community 57 - "Pago"
Cohesion: 0.13
Nodes (13): DomainMappers, DiaTrabajado, Fuente, HistorialTasa, Pago, PagoDraft, MetodoPago, EFECTIVO (+5 more)

### Community 58 - "dependencies"
Cohesion: 0.08
Nodes (24): dependencies, class-variance-authority@^0.7.1, cn@^0.2.6, date-fns@^4.1.0, @fontsource-variable/inter@^5.2.5, lucide-react@^0.474.0, radix-ui@^1.6.7, react@^19.1.0 (+16 more)

### Community 59 - "HealthScreen.kt"
Cohesion: 0.13
Nodes (6): ErrorState(), EstadoVacio(), KpiCard(), LoadingState(), SyncStatusChip(), HealthScreen()

### Community 60 - "SettingsRepositoryImpl.kt"
Cohesion: 0.16
Nodes (7): SettingsRepositoryImpl, RegistrarSettings, SplitSettings, ModoRegistro, DETALLADO, DISTRIBUIDO, SettingsRepository

### Community 62 - "uiStore.ts"
Cohesion: 0.08
Nodes (36): App(), AppErrorBoundary, AppErrorBoundaryProps, AppErrorBoundaryState, AppLayout(), BotonNav(), NavContenido(), TopBarMovil() (+28 more)

### Community 63 - "SecureStore"
Cohesion: 0.08
Nodes (4): CoreModule, AuthInterceptor, SecureStore, TokenStore

### Community 64 - "Routes.kt"
Cohesion: 0.13
Nodes (8): BottomDestination, CONFIGURACION, DASHBOARD, HEALTH, INGRESOS, REGISTRAR, SPLITS, Routes

### Community 65 - "DashboardDtos.kt"
Cohesion: 0.41
Nodes (12): DashboardBloqueDto, DashboardDiaDto, DashboardHistoryDto, DashboardMesDto, DashboardMonthlyDto, DashboardPuntoDto, DashboardSummaryDto, DashboardWeeklyDto (+4 more)

### Community 66 - "000001_create_schema.up.sql"
Cohesion: 0.27
Nodes (13): cuentas, dias_trabajados, fuentes, historial_tasas, idx_dias_fecha, idx_historial_cuenta, idx_pagos_fecha, idx_pagos_fuente (+5 more)

### Community 67 - "ref"
Cohesion: 0.14
Nodes (7): { chromium }, { chromium }, { chromium }, { chromium }, fs, path, results

### Community 69 - "ComprobanteDropzone.tsx"
Cohesion: 0.29
Nodes (7): ACCEPT_UPLOAD, ArchivoSeleccionado, MAX_UPLOAD_BYTES, MAX_UPLOAD_MB, TipoPermitido, TIPOS_PERMITIDOS, validarArchivo()

### Community 72 - "computeIndicator"
Cohesion: 0.20
Nodes (11): clamp01(), composite(), computeIndicator(), effBgFromChain(), luminance(), oklabToRgb(), parseColor(), parseShadowLayers() (+3 more)

### Community 73 - "chartLogic.ts"
Cohesion: 0.17
Nodes (15): ChartLegendProps, etiquetaBloque(), etiquetaMes(), FilaBloque, FilaDistribucion, FilaHistorial, FilaMes, filasBloques() (+7 more)

### Community 74 - "DashboardViewModelTest"
Cohesion: 0.22
Nodes (3): DashboardSummary, PuntoHistorial, DashboardViewModelTest

### Community 77 - "audit-baseline.cjs"
Cohesion: 0.25
Nodes (5): { chromium }, fs, routes, themes, viewports

### Community 78 - "DashboardDao"
Cohesion: 0.22
Nodes (3): LaPaz, DashboardDao, FilaMesHistorial

### Community 79 - "MonthlyYearlyCharts.tsx"
Cohesion: 0.24
Nodes (12): recharts@^3.10.1, filasHistorial(), ChartPatterns(), ChartTooltip(), Props, HistoryChart(), EjesY(), MonthlyChart() (+4 more)

### Community 80 - "probe-ac2.cjs"
Cohesion: 0.57
Nodes (6): { chromium }, probeBackForward(), probeCanonAndHarnessFlow(), probeNoParamCanon(), state(), waitTab()

### Community 81 - "PullProcessor"
Cohesion: 0.20
Nodes (3): RemoteMappers, PullProcessor, SplitTransactionsSync

### Community 82 - "deploy.sh"
Cohesion: 0.60
Nodes (5): as_root(), die(), log(), deploy.sh script, warn()

### Community 83 - "tsconfig.json"
Cohesion: 0.33
Nodes (5): compilerOptions, baseUrl, paths, files, references

### Community 84 - ".actualizarFuente"
Cohesion: 0.29
Nodes (3): ActualizadoResponse, AgregarDiaResponse, HealthDbResponse

### Community 85 - "scripts"
Cohesion: 0.40
Nodes (5): scripts, build, dev, preview, test

### Community 86 - "HealthRepository"
Cohesion: 0.26
Nodes (5): AppErrorException, HealthRepositoryImpl, HealthInfo, TablaInfo, HealthRepository

### Community 90 - "IngresosScreen.kt"
Cohesion: 0.10
Nodes (8): CuentaDetalleDialog(), DatoCuenta(), GenerarSplitDialog(), PasoRealizar, CONFIRMAR, SELECCION, RealizarTransaccionDialog(), ResultadoMasivo

### Community 186 - "Relations.kt"
Cohesion: 0.73
Nodes (3): CuentaConHistorial, PagoConDetalle, SplitConTransacciones

## Knowledge Gaps
- **34 isolated node(s):** `TRABAJO`, `PAGO`, `QUITAR`, `Error`, `Error` (+29 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 657 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **137 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `SyncState` connect `SplitDao` to `SplitsViewModel`, `PagoRepositoryImplTest.kt`, `ConfiguracionViewModel`, `PagoRepositoryImpl.kt`, `PagoRepositoryImplTest`, `AbysApi.kt`, `PagoDao`, `FuenteDao`, `RegistrarViewModel.kt`, `PushProcessor.kt`, `PullProcessor`, `AbysDatabase`, `AbysDatabase.kt`, `CuentaDao`, `SettingsRepositoryImpl.kt`, `Pago`?**
  _High betweenness centrality (0.023) - this node is a cross-community bridge._
- **What connects `TRABAJO`, `PAGO`, `QUITAR` to the rest of the system?**
  _34 weakly-connected nodes found - possible missing edges._
- **Should `RegistrarScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.06954887218045112 - nodes in this community are weakly interconnected._
- **Why does `AppResult` connect `AppResult` to `SplitsViewModel`, `PagoRepositoryImplTest.kt`, `PagoRepositoryImpl.kt`, `PagoRepositoryImplTest`, `DashboardViewModelTest`, `RegistrarViewModel.kt`, `DashboardViewModelTest.kt`, `Money`, `DashboardRepositoryImplTest`, `SplitDao`, `DashboardViewModel`, `HealthRepository`, `AbysApiProvider`, `Pago`, `IngresosViewModel`, `SettingsRepositoryImpl.kt`?**
  _High betweenness centrality (0.022) - this node is a cross-community bridge._
- **Should `context.Context` be split into smaller, more focused modules?**
  _Cohesion score 0.05673758865248227 - nodes in this community are weakly interconnected._
- **Why does `AbysApi` connect `AbysApi` to `PagoRepositoryImplTest.kt`, `ConfiguracionViewModel`, `AbysApi.kt`, `FuenteDao`, `PagoDao`, `POST`, `PushProcessor.kt`, `PushProcessor`, `DashboardRepositoryImplTest`, `PullProcessor`, `.actualizarFuente`, `AbysApiProvider`, `CuentaDao`?**
  _High betweenness centrality (0.022) - this node is a cross-community bridge._
- **Should `RegistrarPage.tsx` be split into smaller, more focused modules?**
  _Cohesion score 0.13333333333333333 - nodes in this community are weakly interconnected._