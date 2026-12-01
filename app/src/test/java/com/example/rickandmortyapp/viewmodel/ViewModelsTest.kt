package com.example.rickandmortyapp.viewmodel

import com.example.rickandmortyapp.data.estadisticasDemo
import com.example.rickandmortyapp.data.opcionesPerfilDemo
import com.example.rickandmortyapp.data.productosDemo
import com.example.rickandmortyapp.data.usuarioDemo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Test

class ViewModelsTest {

    @Test
    fun productos_estadoInicial_cargaTodosLosProductos() {
        val estado = ProductosViewModel().uiState.value
        assertFalse(estado.estaCargando)
        assertNull(estado.error)
        assertEquals(productosDemo, estado.productosFiltrados)
        assertEquals(0, estado.cantidadCarrito)
    }

    @Test
    fun productos_busqueda_filtraPorNombreYEspecieSinMayusculas() {
        val vm = ProductosViewModel()

        vm.onTextoBusquedaChange("morty")
        assertEquals("morty", vm.uiState.value.textoBusqueda)
        assertEquals(listOf("Morty Smith"), vm.uiState.value.productosFiltrados.map { it.nombre })

        vm.onTextoBusquedaChange("ARTIFICIAL")
        assertEquals(listOf("Mr. Meeseeks"), vm.uiState.value.productosFiltrados.map { it.nombre })

        vm.onTextoBusquedaChange("")
        assertEquals(productosDemo, vm.uiState.value.productosFiltrados)
    }

    @Test
    fun productos_agregar_incrementaCarrito() {
        val vm = ProductosViewModel()
        vm.onAgregarProducto(productosDemo[0])
        vm.onAgregarProducto(productosDemo[1])
        assertEquals(2, vm.uiState.value.cantidadCarrito)
    }

    @Test
    fun productos_agregar_cuentaVecesPorPersonaje() {
        val vm = ProductosViewModel()
        val rick = productosDemo[0]
        val morty = productosDemo[1]

        vm.onAgregarProducto(rick)
        vm.onAgregarProducto(rick)
        vm.onAgregarProducto(rick)
        vm.onAgregarProducto(morty)

        val estado = vm.uiState.value
        assertEquals(3, estado.cantidadesPorProducto[rick.nombre])
        assertEquals(1, estado.cantidadesPorProducto[morty.nombre])
        assertNull(estado.cantidadesPorProducto[productosDemo[2].nombre])
        assertEquals(4, estado.cantidadCarrito)
    }

    @Test
    fun productos_busqueda_noBorraCantidades() {
        val vm = ProductosViewModel()
        vm.onAgregarProducto(productosDemo[0])
        vm.onTextoBusquedaChange("summer")
        assertEquals(1, vm.uiState.value.cantidadesPorProducto[productosDemo[0].nombre])
    }

    @Test
    fun home_estadoInicial_tieneTextosDePortada() {
        val estado = HomeViewModel().uiState.value
        assertEquals("Rick\nand Morty", estado.titulo)
        assertEquals("Viaja entre dimensiones", estado.subtitulo)
        assertEquals("Comenzar", estado.textoBoton)
    }

    @Test
    fun perfil_estadoInicial_exponeDatosDelUsuario() {
        val estado = PerfilViewModel().uiState.value
        assertEquals(usuarioDemo, estado.usuario)
        assertEquals(estadisticasDemo, estado.estadisticas)
        assertEquals(opcionesPerfilDemo, estado.opciones)
    }
}
