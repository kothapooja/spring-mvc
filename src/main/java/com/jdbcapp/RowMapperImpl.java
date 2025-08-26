package com.jdbcapp;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;  // correct import

public class RowMapperImpl implements RowMapper<Teacher> {

    @Override
    public Teacher mapRow(ResultSet rs, int rowNum) throws SQLException {
        Teacher teacher = new Teacher();
        teacher.setId(rs.getInt("id"));
        teacher.setName(rs.getString("name"));
        teacher.setEmail(rs.getString("email"));
        teacher.setSubject(rs.getString("subject"));
        teacher.setCity(rs.getString("city"));
        teacher.setCountry(rs.getString("country"));
        return teacher;
    }
}