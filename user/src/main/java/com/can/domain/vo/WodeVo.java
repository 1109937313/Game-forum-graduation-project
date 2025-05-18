package com.can.domain.vo;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WodeVo {

    private int id;
    private String username;
    private String email;
    private String createdAt;
    private String power;
    private int  points;

}


