package com.can.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Controller;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GameStoreVo<T> {
    private int state;
    private String msg;
    private T data;
}
