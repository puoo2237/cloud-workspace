package com.example.api_gateway_basic.dto.member;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemberAllDto {
    private Long id;
    private String username, password, name;
}