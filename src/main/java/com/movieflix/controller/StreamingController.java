package com.movieflix.controller;


import com.movieflix.dto.mapper.StreamingMapper;
import com.movieflix.dto.request.StreamingRequest;
import com.movieflix.dto.response.StreamingResponse;
import com.movieflix.entity.Streaming;
import com.movieflix.service.StreamingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequiredArgsConstructor
@RestController
@RequestMapping("/movieflix/streaming")
public class StreamingController {

    private final StreamingService streamingService;

    @PostMapping
    public ResponseEntity<StreamingResponse> createStreaming(@Valid @RequestBody StreamingRequest request){
        Streaming streaming = streamingService.saveStreaming(StreamingMapper.toStreaming(request));
        return ResponseEntity.status(HttpStatus.CREATED).body(StreamingMapper.toStreamingResponse(streaming));
    }

    @GetMapping
    public  ResponseEntity<List<StreamingResponse>> getAllStreaming(){
        List<Streaming> allStreaming = streamingService.findAllStreaming();
        List<StreamingResponse> list = allStreaming
                .stream()
                .map(StreamingMapper::toStreamingResponse)
                .toList();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StreamingResponse> getStreamingById(@PathVariable Long id){
        return streamingService.findStreamingById(id)
                .map(streaming -> ResponseEntity.ok(StreamingMapper.toStreamingResponse(streaming)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<StreamingResponse> updateStreaming(@PathVariable Long id, @Valid @RequestBody StreamingRequest request){
        return streamingService.updateStreaming(id, StreamingMapper.toStreaming(request))
                .map(streaming -> ResponseEntity.ok(StreamingMapper.toStreamingResponse(streaming)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStreaming(@PathVariable Long id){
        streamingService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }

}
