package com.codelab.service;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CourseServiceNGTest {

    private CourseService service;

    @BeforeMethod
    public void setUp() {
        service = new CourseService();
    }

    @DataProvider(name = "busquedas")
    public Object[][] busquedas() {
        return new Object[][]{
                {"java", "Inicial", 1},
                {"spring", "", 1},
                {"testing", null, 1},
                {"", "Intermedio", 2},
                {"no-existe", "", 0}
        };
    }

    @Test(dataProvider = "busquedas")
    public void search_devuelveCantidadEsperada(String q, String nivel, int esperado) {
        int actual = service.search(q, nivel).size();
        Assert.assertEquals(actual, esperado, "Cantidad inesperada para q=" + q + " nivel=" + nivel);
    }

    @DataProvider(name = "slugs")
    public Object[][] slugs() {
        return new Object[][]{
                {"java-desde-cero", true},
                {"spring-boot-web", true},
                {"testing-automatizado", true},
                {"inexistente", false}
        };
    }

    @Test(dataProvider = "slugs")
    public void findBySlug_respetaExistencia(String slug, boolean existe) {
        Assert.assertEquals(service.findBySlug(slug).isPresent(), existe);
    }

    @DataProvider(name = "invalidos")
    public Object[][] invalidos() {
        return new Object[][]{
                {""},
                {"   "},
                {null}
        };
    }

    @Test(dataProvider = "invalidos")
    public void findBySlug_invalido_devuelveVacio(String slug) {
        Assert.assertTrue(service.findBySlug(slug).isEmpty());
    }

    @Test
    public void niveles_devuelveTresNiveles() {
        Assert.assertEquals(service.niveles().size(), 3);
    }
}
