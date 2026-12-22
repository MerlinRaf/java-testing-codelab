package com.codelab.service;

import com.codelab.model.ContactForm;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class ContactRepository {
    private final JdbcTemplate jdbc;

    public ContactRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public int save(ContactForm form) {
        return jdbc.update("INSERT INTO contactos(nombre, correo, mensaje) VALUES (?,?,?)",
                form.getNombre(), form.getCorreo(), form.getMensaje());
    }

    public int count() {
        Integer n = jdbc.queryForObject("SELECT COUNT(*) FROM contactos", Integer.class);
        return n == null ? 0 : n;
    }

    public List<Map<String, Object>> findAll() {
        return jdbc.queryForList("SELECT id, nombre, correo, mensaje, creado_en FROM contactos ORDER BY id DESC");
    }

    public void deleteAll() {
        jdbc.update("DELETE FROM contactos");
    }
}
