package com.mikylab.abys.presentation.registrar

import com.mikylab.abys.domain.model.RegistrarSettings
import com.mikylab.abys.domain.model.SplitSettings
import com.mikylab.abys.domain.repository.FuenteRepository
import com.mikylab.abys.domain.repository.PagoRepository
import com.mikylab.abys.domain.repository.SettingsRepository
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.time.LocalDate

/**
 * Herramientas del calendario de Registrar (Trabajo / Pago / Quitar), espejo de
 * `CalendarioDias` y `marcarDia` del web.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class RegistrarViewModelTest {

    private val dispatcher = UnconfinedTestDispatcher()

    private lateinit var viewModel: RegistrarViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)

        val pagoRepository = mockk<PagoRepository>()
        val fuenteRepository = mockk<FuenteRepository>(relaxed = true)
        val settingsRepository = mockk<SettingsRepository>(relaxed = true)

        every { pagoRepository.observePagos(any()) } returns flowOf(emptyList())
        every { fuenteRepository.observeFuentes() } returns flowOf(emptyList())
        every { settingsRepository.observeRegistrarSettings() } returns flowOf(RegistrarSettings())
        every { settingsRepository.observeSplitSettings() } returns flowOf(SplitSettings())

        viewModel = RegistrarViewModel(pagoRepository, fuenteRepository, settingsRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `por defecto la herramienta es Trabajo y el toque alterna el dia`() {
        val fecha = LocalDate.of(2026, 11, 27)
        assertEquals(HerramientaCalendario.TRABAJO, viewModel.uiState.value.herramienta)

        viewModel.tocarDia(fecha)
        assertTrue(fecha in viewModel.uiState.value.diasTrabajados)

        viewModel.tocarDia(fecha)
        assertFalse(fecha in viewModel.uiState.value.diasTrabajados)
    }

    @Test
    fun `herramienta Pago fija la fecha de pago sin marcar el dia`() {
        val fecha = LocalDate.of(2026, 11, 20)
        viewModel.seleccionarHerramienta(HerramientaCalendario.PAGO)

        viewModel.tocarDia(fecha)

        assertEquals(fecha, viewModel.uiState.value.fechaPago)
        assertFalse(fecha in viewModel.uiState.value.diasTrabajados)
    }

    @Test
    fun `herramienta Quitar elimina el dia y limpia la fecha de pago si coincidia`() {
        val fecha = LocalDate.of(2026, 11, 20)
        viewModel.tocarDia(fecha)
        viewModel.seleccionarHerramienta(HerramientaCalendario.PAGO)
        viewModel.tocarDia(fecha)

        viewModel.seleccionarHerramienta(HerramientaCalendario.QUITAR)
        viewModel.tocarDia(fecha)

        val estado = viewModel.uiState.value
        assertFalse(fecha in estado.diasTrabajados)
        assertEquals(LocalDate.MIN, estado.fechaPago)
    }

    @Test
    fun `seleccionar herramienta no modifica el formulario`() {
        val antes = viewModel.uiState.value

        viewModel.seleccionarHerramienta(HerramientaCalendario.QUITAR)

        val despues = viewModel.uiState.value
        assertEquals(HerramientaCalendario.QUITAR, despues.herramienta)
        assertEquals(antes.diasTrabajados, despues.diasTrabajados)
        assertEquals(antes.fechaPago, despues.fechaPago)
    }
}
