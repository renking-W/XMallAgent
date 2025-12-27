package com.renking.xmall.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AiResponse implements Serializable {

    private String prompt;      //给ai的提示词
    private Object data;        // 返回数据

}
