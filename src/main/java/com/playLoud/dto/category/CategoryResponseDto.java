package com.playLoud.dto.category;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CategoryResponseDto(Integer id,
                                  String title) {
    public CategoryResponseDto of(Integer id, String title) {
        return new CategoryResponseDto(id, title);
    }
}
