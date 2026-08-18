package com.movieflix.dto.mapper;

import com.movieflix.dto.request.StreamingRequest;
import com.movieflix.dto.response.StreamingResponse;
import com.movieflix.entity.Streaming;
import jdk.jfr.Unsigned;

@Unsigned
public class StreamingMapper {

    public static Streaming toStreaming(StreamingRequest request){
        return Streaming
                .builder()
                .name(request.name())
                .build();
    }

    public static StreamingResponse toStreamingResponse(Streaming streaming){
        return StreamingResponse
                .builder()
                .id(streaming.getId())
                .name(streaming.getName())
                .build();
    }

}
