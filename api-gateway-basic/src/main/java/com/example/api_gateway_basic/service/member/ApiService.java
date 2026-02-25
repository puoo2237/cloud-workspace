package com.example.api_gateway_basic.service.member;

import com.example.api_gateway_basic.dto.member.MemberAllDto;
import com.example.api_gateway_basic.dto.member.MemberDto;
import com.example.api_gateway_basic.dto.member.MemberRegDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class ApiService {
    String serverURL;
    WebClient webClient;

    @Autowired
    private WebClient.Builder webClientBuilder;

    public ApiService() {
        serverURL = "http://SERVER-BASIC/server";
//        serverURL = "http://localhost:30000/server";
//        webClient = WebClient.create();
    }

    public List<MemberDto> getList() {
        return webClientBuilder
                .build()
                .get()
                .uri(serverURL + "/members")
                .retrieve()
//                .bodyToMono(List.class)
                .bodyToMono(new ParameterizedTypeReference<List<MemberDto>>() {
                })
                .block();
    }

    public MemberDto getOne(String username) {
        return webClientBuilder
                .build()
                .get()
                .uri(serverURL + "/members/" + username)
                .retrieve()
                .bodyToMono(MemberDto.class)
                .block();
    }

    public void register(MemberRegDto memberRegDto) {
        webClientBuilder
                .build()
                .post()
                .uri(serverURL + "/members")
                .bodyValue(memberRegDto)
                .retrieve()
                .bodyToMono(Void.class)
                .block();
    }

    public void delete(Long id) {
        webClientBuilder
                .build()
                .delete()
                .uri(serverURL + "/members/" + id)
                .retrieve()
                .bodyToMono(Void.class)
                .block();
    }

    public MemberAllDto modify(Long id, MemberAllDto memberAllDto){
        return webClient
                .put()
                .uri(serverURL + "/members/" + id)
                .bodyValue(memberAllDto)
                .retrieve()
                .bodyToMono(MemberAllDto.class)
                .block();
    }

}
