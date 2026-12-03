package com.example.travejava.controller;

import com.example.travejava.dto.ChatRequestDTO;
import com.example.travejava.dto.TravelRequestDTO;
import com.example.travejava.service.TravelService;
import com.example.travejava.vo.Result;
import com.example.travejava.vo.TravelRecommendVo;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RequestMapping("/api/travel")
@RestController
@RequiredArgsConstructor
public class TravalController {

    private final TravelService travelService;

    @GetMapping("/test")
    public Result<String> test() {
        return Result.error("error","error");
    }
    @PostMapping("/recommend")
    public Result<TravelRecommendVo> recommend(@Valid @RequestBody TravelRequestDTO travelRequestDTO) {
        System.out.println(travelRequestDTO.getCity());
        System.out.println(travelRequestDTO.getDays());
        System.out.println(travelRequestDTO.getBudget());
        TravelRecommendVo travelRecommendVo = travelService.recommend(travelRequestDTO.getCity(), travelRequestDTO.getDays(), travelRequestDTO.getBudget());
        return Result.ok(travelRecommendVo);
    }
    @PostMapping(value="/chat",produces="text/event-stream")
    public SseEmitter chat(@Valid @RequestBody ChatRequestDTO chatRequestDTO) {
        return travelService.chat(chatRequestDTO.getMessage());
        }
}
