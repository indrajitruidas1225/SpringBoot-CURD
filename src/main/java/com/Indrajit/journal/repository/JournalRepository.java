package com.Indrajit.journal.repository;

import com.Indrajit.journal.entity.JournalEntry;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JournalRepository {
    private final JdbcTemplate jdbcTemplate;

    JournalRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<JournalEntry> rowMapper = (rs, rowNum) -> {
        JournalEntry journalEntry = new JournalEntry();
        journalEntry.setId(rs.getInt("id"));
        journalEntry.setContent(rs.getString("content"));
        journalEntry.setTitle(rs.getString("title"));

        return journalEntry;
    };

    public List<JournalEntry> findAll() {
        return jdbcTemplate.query("SELECT * FROM contents", rowMapper);
    }

    public JournalEntry findById(Long id) {
        return jdbcTemplate.queryForObject("SELECT * FROM contents WHERE id = ?", rowMapper, id);
    }

    public Long save(JournalEntry journalEntry){
        jdbcTemplate.update("INSERT INTO contents (title, content) VALUES (?, ?)",
        journalEntry.getTitle(), journalEntry.getContent());

        JournalEntry latestEntry = jdbcTemplate.queryForObject("SELECT * FROM contents WHERE id = (SELECT MAX(id) FROM contents)", rowMapper);
        return latestEntry.getId();
    }

    public int update(JournalEntry journalEntry) {
        return jdbcTemplate.update("UPDATE contents SET title = ?, content = ? WHERE id = ?",
                journalEntry.getTitle(), journalEntry.getContent(), journalEntry.getId());
    }

    public int delete(Long id) {
        return jdbcTemplate.update("DELETE FROM contents WHERE id = ?", id);
    }
}
