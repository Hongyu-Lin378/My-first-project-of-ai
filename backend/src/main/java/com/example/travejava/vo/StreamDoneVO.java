package com.example.travejava.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
//@AllArgsConstructor
public class StreamDoneVO {
    private Boolean done = true;
    public static StreamDoneVO of() {
        return new StreamDoneVO();
    }
}
