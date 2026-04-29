package com.server.manager.dto;

import lombok.Data;

import java.util.List;

@Data
public class RouterDTO {
    private String name;
    private String path;
    private String component;
    private String redirect;
    private Meta meta;
    private List<RouterDTO> children;

    @Data
    public static class Meta {
        private String title;
        private String icon;
        private Boolean hidden;
        private Boolean alwaysShow;
        private Boolean cache;
        private List<String> roles;
    }
}
