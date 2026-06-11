package com.rats.web.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessagePage {
    private Integer total;
    private List<Message> rows;
    public MessagePage(List<Message> rows) {
        this.rows = rows;
        this.total = rows.size();
    }

}
