package com.can.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class postcommonvo<T> {
    private int state;
    private String msg;
    private T data;
}
