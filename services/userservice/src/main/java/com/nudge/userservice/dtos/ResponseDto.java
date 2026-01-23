package com.nudge.userservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data@AllArgsConstructor
@Getter@Setter
public class ResponseDto {
    public String statusCode;
    public String message;
}
