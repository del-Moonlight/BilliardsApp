package com.billiards.app.controller;

import com.billiards.app.dto.ApiResponse;
import com.billiards.app.entity.MatchInfo;
import com.billiards.app.repository.MatchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/matches")
public class MatchController {

    @Autowired
    private MatchRepository matchRepository;

    @GetMapping
    public ApiResponse<List<MatchInfo>> getAll() {
        return ApiResponse.success(matchRepository.findAll());
    }

    @PostMapping
    public ApiResponse<MatchInfo> publish(@RequestBody MatchInfo match) {
        match.setCreateTime(LocalDateTime.now());
        return ApiResponse.success(matchRepository.save(match));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        matchRepository.deleteById(id);
        return ApiResponse.success(null);
    }
}