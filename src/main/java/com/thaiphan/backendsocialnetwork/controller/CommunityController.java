package com.thaiphan.backendsocialnetwork.controller;

import com.thaiphan.backendsocialnetwork.dto.ApiResponse;
import com.thaiphan.backendsocialnetwork.dto.PageResponse;
import com.thaiphan.backendsocialnetwork.dto.request.ImageRequest;
import com.thaiphan.backendsocialnetwork.dto.request.MessageRequest;
import com.thaiphan.backendsocialnetwork.dto.response.ImageResponse;
import com.thaiphan.backendsocialnetwork.dto.response.MessageResponse;
import com.thaiphan.backendsocialnetwork.service.CommunityService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/v1/community")
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class CommunityController {

    CommunityService communityService;

    @GetMapping("/messages")
    public ApiResponse<PageResponse<MessageResponse>> getCommunityMessages(
            @RequestParam(value = "page", defaultValue = "0") int page) {
        return ApiResponse.<PageResponse<MessageResponse>>builder()
                .result(communityService.getCommunityMessages(page))
                .build();
    }

    @GetMapping("/images")
    public ResponseEntity<List<ImageResponse>> getCommunityImages() {

        return null;
    }

    @PostMapping("/messages")
    public ApiResponse<MessageResponse> postMessage(@RequestBody MessageRequest request) {
        return ApiResponse.<MessageResponse>builder()
                .result(communityService.postMessage(request))
                .build();
    }

    @PostMapping("/images")
    public ApiResponse<ImageResponse> postImage(@RequestParam MultipartFile file,
                                                   @RequestParam(value = "title") String title) {
        return ApiResponse.<ImageResponse>builder()
                .result(communityService.postImage(file,title))
                .build();
    }
}
