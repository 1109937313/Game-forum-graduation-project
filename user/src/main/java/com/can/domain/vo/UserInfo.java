package com.can.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserInfo {
    private int id;       // 用户 ID
    private String power; // 用户权限
    private String token; // 用户 Token
}
//这个类包装到loginVo里
