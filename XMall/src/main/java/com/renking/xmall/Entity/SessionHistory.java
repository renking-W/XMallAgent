package com.renking.xmall.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SessionHistory extends BaseEntity implements Serializable {

    private Integer id;             // id
    private String sessionId;       // sessionId
    private Integer userId;         // 用户id
    private String content;         // 内容
    private String role;            // 角色

}
