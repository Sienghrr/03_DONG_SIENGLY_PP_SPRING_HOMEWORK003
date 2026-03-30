package com.kshrd.eventticketsystem.dto.response;

import lombok.Getter;

import java.util.List;

@Getter
public class PageResponse<T> {
    private final List<T> contents;
    private final long totalElements;
    private final int size;
    private final int number;
    private final int totalPages;

    public PageResponse(List<T> contents,long totalElements, int number, int size){
        this.contents = contents;
        this.totalElements = totalElements;
        this.number = number;
        this.size = size;
        this.totalPages =  size > 0 ? (int) Math.ceil((double) totalElements/size) : 0;

    }
}
