package com.codelab.service;

import com.codelab.model.ContactForm;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ContactRepositoryTest {

    @Autowired
    private ContactRepository repository;

    @Autowired
    private JdbcTemplate jdbc;

    @BeforeEach
    void clean() {
        repository.deleteAll();
    }

    @Test
    @DisplayName("CRUD: guarda y lista contactos")
    void saveAndFindAll() {
        ContactForm form = new ContactForm();
        form.setNombre("Ana");
        form.setCorreo("ana@correo.com");
        form.setMensaje("Hola quiero información");
        int rows = repository.save(form);

        assertEquals(1, rows);
        assertEquals(1, repository.count());
        List<Map<String, Object>> all = repository.findAll();
        assertEquals("Ana", all.get(0).get("NOMBRE"));
        assertEquals("ana@correo.com", all.get(0).get("CORREO"));
    }

    @Test
    @DisplayName("Restricción: nombre nulo falla (NOT NULL)")
    void nombreNulo_falla() {
        assertThrows(DataIntegrityViolationException.class, () ->
                jdbc.update("INSERT INTO contactos(nombre, correo, mensaje) VALUES (?,?,?)", null, "a@a.com", "mensaje"));
    }

    @Test
    @DisplayName("Consulta SQL: filtra por correo")
    void consultaPorCorreo() {
        jdbc.update("INSERT INTO contactos(nombre, correo, mensaje) VALUES (?,?,?)", "Ana", "ana@correo.com", "Hola 12345");
        jdbc.update("INSERT INTO contactos(nombre, correo, mensaje) VALUES (?,?,?)", "Luis", "luis@correo.com", "Hola 12345");

        List<Map<String, Object>> rows = jdbc.queryForList("SELECT nombre FROM contactos WHERE correo = ?", "ana@correo.com");
        assertEquals(1, rows.size());
        assertEquals("Ana", rows.get(0).get("NOMBRE"));
    }
}
