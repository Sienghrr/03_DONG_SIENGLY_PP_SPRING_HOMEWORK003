package com.kshrd.eventticketsystem.utils;

import com.kshrd.eventticketsystem.dto.response.PageResponse;
import com.kshrd.eventticketsystem.dto.response.PaginationDTO;

public class PaginationMapper {
    public static PaginationDTO toPaginationDTO(PageResponse<?> pageResponse) {
        return PaginationDTO.builder()
                .pageSize(pageResponse.getSize())
                .pageNumber(pageResponse.getNumber())
                .totalPages(pageResponse.getTotalPages())
                .totalElements(pageResponse.getTotalElements())
                .numberOfElements(pageResponse.getContents().size())
                .first(pageResponse.getNumber() == 1)
                .last(pageResponse.getNumber() >= pageResponse.getTotalPages())
                .empty(pageResponse.getContents().isEmpty())
                .build();
    }
}