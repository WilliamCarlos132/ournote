package org.vofe812v.ournote.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Net {
    private Long id;
    private String name;
    private String meetWay;
    private String adder;
    private List<String> related;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}