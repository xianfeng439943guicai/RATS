package com.rats.web.service;


import com.rats.web.domain.Message;
import com.rats.web.domain.MessagePage;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

public interface MessageService {
    List<Message> selectAll();
    void insert(Message message);
    void delete(Integer id);
    void upload(MultipartFile file) throws IOException;
    ResponseEntity<Resource> download(Integer id) throws IOException;
}
