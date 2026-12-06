package id.gibun.bukugibun.books.dtos;

import id.gibun.bukugibun.lib.ResponseDto;

public class BookResponseDto<T> extends ResponseDto<T> {
    public BookResponseDto(String status, String message, T data) {
        super(status, message, data);
    }
}
