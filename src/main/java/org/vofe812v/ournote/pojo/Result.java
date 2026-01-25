package org.vofe812v.ournote.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result {
    private Integer code;   // 必须有这个字段
    private String msg;     // 必须有这个字段
    private Object data;    // 必须有这个字段

    // 静态方法
    public static Result success(Object data) {
        return new Result(200, "success", data);
    }

    public static Result success() {
        return new Result(200, "success", null);
    }

    public static Result error(String msg) {
        return new Result(400, msg, null);
    }
}