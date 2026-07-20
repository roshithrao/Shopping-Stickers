package com.example.dto;


public record LoginResponseDto(String message, UserDto user, String jwtToken) {
}