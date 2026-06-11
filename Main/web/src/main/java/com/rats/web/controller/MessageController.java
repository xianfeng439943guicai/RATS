package com.rats.web.controller;


import com.rats.web.domain.Message;
import com.rats.web.domain.MessagePage;
import com.rats.web.domain.Result;
import com.rats.web.service.MessageService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.UUID;


@Slf4j
@RestController
@RequestMapping(value="/message",produces="application/json")
@CrossOrigin(origins="http://localhost:5173")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @GetMapping(value="/selectAll",produces="application/json")
    public List<Message>selectAll()
    {
        List<Message> message = messageService.selectAll();
        //System.out.println("Message:");
        //System.out.println(page);

        //return Result.success(message);
        return message;
    }

    @PostMapping(value="/insert",produces="application/json")
    public Result insert(@RequestBody Message message)
    {
        System.out.println(message.getText());
        System.out.println(message.getPatterm());
        if(message.getPatterm()==1)
        {messageService.insert(message);}
        else{

        }
        return Result.success();
    }

    @DeleteMapping(value="/delete/{id}")
    public Result delete(@PathVariable Integer id)
    {
        System.out.println(id);
        messageService.delete(id);

        return Result.success();
    }


    @PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException
    {
        messageService.upload(file);
        return Result.success(null);
    }

    @GetMapping("/download/{id}")
    public ResponseEntity<Resource> download(@PathVariable Integer id) throws IOException {
System.out.println(id);
return messageService.download(id);


    }

    @GetMapping(value="/Hello",produces="application/json")
    public String Hello()
    {
        return "Hello World,亲爱的人！";
    }

    @GetMapping(value="/download",produces="application/json")
    public ResponseEntity<Resource> downloadFile() throws Exception {
        File file = new File("example.txt");
        if (!file.exists()) {
            try (var writer = new java.io.FileWriter(file)) {
                writer.write("这是修复HttpMessageNotWritableException后的示例文件内容。\n下载功能现在可以正常使用！");
            }
        }

        InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=example.txt");
        headers.add(HttpHeaders.CACHE_CONTROL, "no-cache, no-store, must-revalidate");
        headers.add(HttpHeaders.PRAGMA, "no-cache");
        headers.add(HttpHeaders.EXPIRES, "0");

        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }


}
