package com.movieflix.service;

import com.movieflix.entity.Streaming;
import com.movieflix.exception.ExistingNameOrEmailException;
import com.movieflix.repository.StreamingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class StreamingService {

    private final StreamingRepository streamingRepository;

    public void verifyName(String name){
        Optional<Streaming> byName = streamingRepository.findByName(name);
        if (byName.isPresent()){
            throw new ExistingNameOrEmailException("Esse streaming já foi criada");
        }
    }

    public Streaming saveStreaming(Streaming streaming){
        this.verifyName(streaming.getName());
        return streamingRepository.save(streaming);
    }

    public List<Streaming> findAllStreaming(){
        return streamingRepository.findAll();
    }

    public Optional<Streaming> findStreamingById(Long id){
        return streamingRepository.findById(id);
    }

    public Optional<Streaming> updateStreaming(Long id, Streaming streaming){
        Optional<Streaming> streamingById = this.findStreamingById(id);
        if (streamingById.isPresent()){
            Streaming updateStreaming = streamingById.get();
            this.verifyName(streaming.getName());
            updateStreaming.setName(streaming.getName());
            streamingRepository.save(updateStreaming);
            return Optional.of(updateStreaming);
        }
        return Optional.empty();
    }

    public void deleteCategory(Long id){
        streamingRepository.deleteById(id);
    }

}
