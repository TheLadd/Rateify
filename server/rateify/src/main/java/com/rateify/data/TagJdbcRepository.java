package com.rateify.data;

import com.rateify.data.mappers.TagMapper;
import com.rateify.model.Tag;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class TagJdbcRepository implements TagRepository{

    private final JdbcTemplate jdbcTemplate;

    public TagJdbcRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @Override
    public List<Tag> findAll() {
        final String sql = "select tag_id, name from tag;";

        return jdbcTemplate.query(sql, new TagMapper());
    }

    @Override
    public Tag add(Tag tag) {
        final String sql = "insert into tag (`name`) " +
                "values (?);";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, tag.getName());
            return ps;
        }, keyHolder);

        if (rowsAffected <= 0) return null;

        tag.setTagId(keyHolder.getKey().intValue());
        return tag;
    }

    @Override
    public boolean deleteTagById(int tagId) {
        //delete tag review reference
        jdbcTemplate.update("delete from review_tag where tag_id =?;", tagId);

        //delete tag
        return jdbcTemplate.update("delete from tag where tag_id = ?;", tagId) > 0;
    }
}
