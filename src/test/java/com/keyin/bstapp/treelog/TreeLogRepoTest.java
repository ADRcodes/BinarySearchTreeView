package com.keyin.bstapp.treelog;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TreeLogRepoTest {

    @Autowired TreeLogRepo repo;

    @Test
    void saveAndFind() {
        var rec = new TreeLog();
        rec.setInputNumbersCsv("1,2,3");
        rec.setBstJson("{\"value\":2}");
        rec.setBalancedBstJson("{\"value\":2}");
        var saved = repo.save(rec);
        assertNotNull(saved.getId());
        assertTrue(repo.findById(saved.getId()).isPresent());
    }
}