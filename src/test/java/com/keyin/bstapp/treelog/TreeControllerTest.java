package com.keyin.bstapp.treelog;

import com.keyin.bstapp.BSTApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasKey;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(classes = BSTApplication.class)
@AutoConfigureMockMvc
class TreeControllerTest {

    @Autowired MockMvc mvc;

    @Test
    void processNumbersReturnsRecord() throws Exception {
        mvc.perform(post("/process-numbers")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .content("numbers=2,1,3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.inputNumbers[0]").value("2"))
                .andExpect(jsonPath("$.bst").exists())
                .andExpect(jsonPath("$.balancedBst").exists())
                .andExpect(jsonPath("$", hasKey("recordId")));
    }
}
