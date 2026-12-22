package com.socialmedia.postservice.mapper;

import com.socialmedia.postservice.dto.PostResponseDTO;
import com.socialmedia.postservice.model.Post;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PostMapper {

    PostResponseDTO toDto(Post post);
}
