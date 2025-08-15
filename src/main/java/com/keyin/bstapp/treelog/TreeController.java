package com.keyin.bstapp.treelog;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class TreeController {

    private final BstService bstService;
    private final TreeLogRepo repo;
    private final ObjectMapper mapper = new ObjectMapper();

    public TreeController(BstService bstService, TreeLogRepo repo) {
        this.bstService = bstService;
        this.repo = repo;
    }

    @GetMapping("/enter-numbers")
    public String enterNumbers(Model model) {
        model.addAttribute("defaultNumbers", "8,3,10,1,6,14,4,7,13");
        return "enter-numbers";
    }

    @PostMapping(value = "/process-numbers",
            consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ProcessResponse processForm(@RequestParam("numbers") String numbers) {
        return handleProcess(numbers);
    }

    @PostMapping(value = "/process-numbers",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public ProcessResponse processJson(@RequestBody String body) throws Exception {
        String numbers = mapper.readTree(body).path("numbers").asText("");
        return handleProcess(numbers);
    }

    private ProcessResponse handleProcess(String rawNumbers) {
        List<Integer> nums;
        try {
            nums = bstService.parseNumbers(rawNumbers);
        } catch (NumberFormatException nfe) {
            throw new BadRequestException("Only integers are allowed. Separators: commas, spaces, ';' or '|'.");
        }

        BstNode bst = bstService.buildBst(nums);
        String bstJson = bstService.toJson(bst);

        var sorted = bstService.inorder(bst);
        BstNode balanced = bstService.buildBalancedFromSorted(sorted);
        String balancedJson = bstService.toJson(balanced);

        TreeLog rec = new TreeLog();
        rec.setInputNumbersCsv(bstService.toCsv(nums));
        rec.setBstJson(bstJson);
        rec.setBalancedBstJson(balancedJson);
        repo.save(rec);

        ProcessResponse res = new ProcessResponse();
        res.recordId = rec.getId();
        res.inputNumbers = rec.getInputNumbersCsv().split(",");
        try {
            res.bst = mapper.readValue(bstJson, Object.class);
            res.balancedBst = mapper.readValue(balancedJson, Object.class);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return res;
    }

    @GetMapping("/previous-trees")
    public String previousTrees(Model model) {
        model.addAttribute("records", repo.findAll());
        return "previous-trees";
    }

    @GetMapping(value="/api/previous-trees", produces=MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Object previousTreesApi() { return repo.findAll(); }

    @ResponseStatus(HttpStatus.BAD_REQUEST)
    static class BadRequestException extends RuntimeException {
        BadRequestException(String msg) { super(msg); }
    }
}