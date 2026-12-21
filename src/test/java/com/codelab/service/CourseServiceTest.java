package com.codelab.service;

import com.codelab.model.Course;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class CourseServiceTest {

    private CourseService service;

    @BeforeEach
    void setUp() {
        service = new CourseService();
    }

    // ---------- findAll ----------

    @Test
    @DisplayName("findAll devuelve todos los cursos del catálogo")
    void findAll_devuelveTodosLosCursos() {
        List<Course> all = service.findAll();
        assertEquals(4, all.size(), "El catálogo base debe tener 4 cursos");
    }

    @Test
    @DisplayName("findAll devuelve una copia (no expone la lista interna)")
    void findAll_devuelveCopiaDefensiva() {
        List<Course> primera = service.findAll();
        primera.clear();
        List<Course> segunda = service.findAll();
        assertEquals(4, segunda.size(), "Modificar la lista devuelta no debe afectar al catálogo");
    }

    // ---------- search: particiones y valores límite de query ----------

    @Test
    @DisplayName("search sin filtros (vacíos) devuelve todo el catálogo ordenado por nombre")
    void search_sinFiltros_devuelveTodoOrdenadoPorNombre() {
        List<Course> result = service.search("", ""); // valor límite: cadena vacía
        assertEquals(4, result.size());
        assertEquals("Java desde cero", result.get(0).getNombre());
        assertEquals("Selenium E2E para web apps", result.get(1).getNombre());
        assertEquals("Spring Boot Web", result.get(2).getNombre());
        assertEquals("Testing automatizado con Java", result.get(3).getNombre());
    }

    @Test
    @DisplayName("search con query y nivel nulos no falla y devuelve todo")
    void search_queryYNivelNulos_noFallaYDevuelveTodo() {
        List<Course> result = service.search(null, null); // valor límite: null
        assertEquals(4, result.size());
    }

    @Test
    @DisplayName("search con espacios en blanco se comporta como sin filtro")
    void search_queryConEspacios_filtraComoVacio() {
        List<Course> result = service.search("   ", "   "); // valor límite: solo espacios
        assertEquals(4, result.size());
    }

    @Test
    @DisplayName("search por nombre sin importar mayúsculas/minúsculas")
    void search_porNombreSinImportarMayusculas() {
        List<Course> result = service.search("java", ""); // partición: coincide por nombre
        assertFalse(result.isEmpty());
        assertTrue(result.stream().allMatch(c -> c.getNombre().toLowerCase().contains("java")));
    }

    @Test
    @DisplayName("search por texto que aparece en la descripción (camino descripción)")
    void search_porDescripcion_encuentraCurso() {
        List<Course> result = service.search("thymeleaf", ""); // camino: coincide por descripción
        assertEquals(1, result.size());
        assertEquals("Spring Boot Web", result.get(0).getNombre());
    }

    @Test
    @DisplayName("search por texto que aparece en el instructor (camino instructor)")
    void search_porInstructor_encuentraCurso() {
        List<Course> result = service.search("Marta", ""); // camino: coincide por instructor
        assertEquals(1, result.size());
        assertEquals("Testing automatizado con Java", result.get(0).getNombre());
    }

    @Test
    @DisplayName("search sin coincidencias devuelve lista vacía")
    void search_sinCoincidencias_devuelveListaVacia() {
        List<Course> result = service.search("python", ""); // partición: texto sin coincidencia
        assertTrue(result.isEmpty());
    }

    // ---------- search: particiones y valores límite de nivel ----------

    @Test
    @DisplayName("search filtra por nivel exacto")
    void search_porNivelExacto() {
        List<Course> result = service.search("", "Inicial"); // partición: nivel existente
        assertEquals(1, result.size());
        assertEquals("Inicial", result.get(0).getNivel());
    }

    @Test
    @DisplayName("search por nivel ignora mayúsculas/minúsculas")
    void search_porNivelIgnoraMayusculas() {
        List<Course> result = service.search("", "intermedio"); // valor límite/formato
        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(c -> c.getNivel().equalsIgnoreCase("Intermedio")));
    }

    @Test
    @DisplayName("search con nivel inexistente devuelve lista vacía")
    void search_nivelInexistente_devuelveVacio() {
        List<Course> result = service.search("", "Experto"); // partición: nivel no existente
        assertTrue(result.isEmpty());
    }

    // ---------- search: caminos (combinaciones) ----------

    @Test
    @DisplayName("search combina query y nivel y devuelve solo los que cumplen ambos")
    void search_combinaQueryYNivel() {
        List<Course> result = service.search("java", "Intermedio"); // camino: ambos filtros activos
        assertEquals(1, result.size());
        assertEquals("Testing automatizado con Java", result.get(0).getNombre());
    }

    @Test
    @DisplayName("search combina query y nivel sin resultados cuando no hay intersección")
    void search_combinaQueryYNivel_sinResultados() {
        List<Course> result = service.search("selenium", "Inicial"); // camino: sin intersección
        assertTrue(result.isEmpty());
    }

    // ---------- findBySlug: particiones y valores límite ----------

    @Test
    @DisplayName("findBySlug con slug existente devuelve el curso")
    void findBySlug_existente_devuelveCurso() {
        Optional<Course> course = service.findBySlug("spring-boot-web"); // partición: slug válido
        assertTrue(course.isPresent());
        assertEquals("Spring Boot Web", course.get().getNombre());
    }

    @Test
    @DisplayName("findBySlug con slug inexistente devuelve vacío")
    void findBySlug_inexistente_devuelveVacio() {
        Optional<Course> course = service.findBySlug("curso-que-no-existe"); // partición: no existente
        assertTrue(course.isEmpty());
    }

    @Test
    @DisplayName("findBySlug con null devuelve vacío (no lanza error)")
    void findBySlug_nulo_devuelveVacio() {
        Optional<Course> course = service.findBySlug(null); // valor límite: null
        assertTrue(course.isEmpty());
    }

    @Test
    @DisplayName("findBySlug con cadena vacía devuelve vacío")
    void findBySlug_vacio_devuelveVacio() {
        Optional<Course> course = service.findBySlug(""); // valor límite: cadena vacía
        assertTrue(course.isEmpty());
    }

    // ---------- niveles ----------

    @Test
    @DisplayName("niveles devuelve los niveles sin duplicados y ordenados")
    void niveles_devuelveSinDuplicadosYOrdenados() {
        List<String> niveles = service.niveles();
        assertEquals(List.of("Avanzado", "Inicial", "Intermedio"), niveles);
    }
}
