package com.thaiphan.backendsocialnetwork.service;

import com.thaiphan.backendsocialnetwork.dto.PageResponse;
import com.thaiphan.backendsocialnetwork.dto.request.MessageRequest;
import com.thaiphan.backendsocialnetwork.dto.response.ImageResponse;
import com.thaiphan.backendsocialnetwork.dto.response.MessageResponse;
import com.thaiphan.backendsocialnetwork.entity.Message;
import com.thaiphan.backendsocialnetwork.repository.FileRepository;
import com.thaiphan.backendsocialnetwork.repository.ImageRepository;
import com.thaiphan.backendsocialnetwork.repository.MessageRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CommunityService {

    MessageRepository messageRepository;
    ImageRepository imageRepository;

    public PageResponse<MessageResponse> getCommunityMessages(int page) {

        Sort sort = Sort.by("createDate").descending();

        Pageable pageable = PageRequest.of(page,5,sort);

        var pageData = messageRepository.findAll(pageable);
        var messageList = pageData.getContent()
                .stream()
                .map(message -> MessageResponse.builder()
                        .id(message.getId())
                        .content(message.getContent())
                        .build())
                .toList();
        return PageResponse.<MessageResponse>builder()
                .currentPage(page)
                .pageSize(pageData.getSize())
                .totalPages(pageData.getTotalPages())
                .totalElements(pageData.getTotalElements())
                .data(messageList)
                .build();
    }

    public List<ImageResponse> getCommunityImages(int page) {
        return null;
    }

    public MessageResponse postMessage(MessageRequest request) {
        var message = messageRepository.save(
                Message.builder()
                    .content(request.getContent())
                    .build()
        );
        return MessageResponse.builder()
                .id(message.getId())
                .content(message.getContent())
                .build();
    }

    public ImageResponse postImage(MultipartFile file, String title) {
        // store file


        // save image with metadata from disk to db


        return null;
    }
}
