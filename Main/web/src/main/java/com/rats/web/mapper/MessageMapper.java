package com.rats.web.mapper;


import com.rats.web.domain.Message;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface MessageMapper {
    @Select("select * from message;")
    List<Message> SelectAll();

    //@Insert("INSERT into message(id,text,ip,date) VALUES (null,#{text},#{ip},#{date})")
    @Insert("INSERT into message(id,text,patterm) VALUES (null,#{text},#{patterm})")
    void insert(Message message);
    @Insert("INSERT into message(id,text,patterm) VALUES (null,#{text},#{patterm})")
    void upload(Message message);
    @Delete("DELETE FROM message WHERE id=#{id}")
    void delete(Integer id);

    @Select("SELECT text from message WHERE id=#{id}")
    String download(Integer id);

    @Select("SELECT * from message WHERE id=#{id}")
    Message find(Integer id);

}
