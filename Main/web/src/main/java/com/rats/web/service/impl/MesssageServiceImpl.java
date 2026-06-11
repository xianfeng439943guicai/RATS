package com.rats.web.service.impl;
import com.rats.web.domain.Message;
import com.rats.web.domain.MessagePage;
import com.rats.web.mapper.MessageMapper;
import com.rats.web.service.MessageService;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;






@Service
public class MesssageServiceImpl implements MessageService {

    @Autowired
    private MessageMapper messageMapper;


    @Override
    public List<Message> selectAll() {
        List<Message>list=messageMapper.SelectAll();


        return list;
    }

    @Override
    public void insert(Message message) {
        messageMapper.insert(message);
    }

    @Transactional
    @Override
    public void delete(Integer id) {
Message message =messageMapper.find(id);


        messageMapper.delete(id);

        if(message.getPatterm()==2)
        {
            Path path = Paths.get("C:\\Users\\21743\\Desktop\\"+message.getText());
            try {



                Files.delete(path);
                System.out.println("文件删除成功");
            } catch (IOException e) {
                System.out.println("文件删除失败：" + e.getMessage());
            }

        }


    }












    @Override
    public void upload(MultipartFile file) throws IOException {
        String oldName = file.getOriginalFilename();
        String suffix = oldName.substring(oldName.lastIndexOf("."));
        String newName = UUID.randomUUID().toString();
        file.transferTo(new File("C:\\Users\\21743\\Desktop\\" + oldName ));
        Message message = new Message();
        message.setText(oldName);
        message.setPatterm(2);
        messageMapper.upload(message);
        message=null;
        System.gc();
    }

    @Override
    public ResponseEntity<Resource> download(Integer id) throws IOException {

        String uploadfileName = messageMapper.download(id);
        System.out.println(uploadfileName);
        String fileName = "C:\\Users\\21743\\Desktop\\" + uploadfileName;

        File file = new File(fileName);


        InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
        org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
        headers.add(org.springframework.http.HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=example.txt");
        headers.add(org.springframework.http.HttpHeaders.CACHE_CONTROL, "no-cache, no-store, must-revalidate");
        headers.add(org.springframework.http.HttpHeaders.PRAGMA, "no-cache");
        headers.add(HttpHeaders.EXPIRES, "0");

        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }
}



