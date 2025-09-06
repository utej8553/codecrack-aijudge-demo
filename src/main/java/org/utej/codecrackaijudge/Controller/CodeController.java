package org.utej.codecrackaijudge.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.utej.codecrackaijudge.Request.ProblemCodeRequest;
import org.utej.codecrackaijudge.Service.AiJudgeService;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class CodeController {
    @Autowired
    private AiJudgeService aiJudgeService;


    @PostMapping("/submit")
    public ResponseEntity<?> submit(@RequestBody ProblemCodeRequest problemCodeRequest) {
        String result = aiJudgeService. processContent(problemCodeRequest);
        return ResponseEntity.ok(result);
    }

}
