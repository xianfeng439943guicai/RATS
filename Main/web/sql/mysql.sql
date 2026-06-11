create database rats;
use rats;

create table message(
                        id Integer not null auto_increment comment '消息序列',
                        text varchar(1000) not null comment '消息文本',
    patterm Integer not null comment '消息类型',
                       # ip varchar(100) not null comment '消息发送者IP',
    #date datetime not null comment '发送日期',
    primary key (id)
);


#INSERT INTO message(id, text, ip, date) VALUES (null,5173, '192.168.0.0'  ,'2026-01-07 14:52:41');
INSERT INTO message(id, text,patterm) VALUES (null,5173,1);


DELETE from message where patterm='2';

ALTER TABLE message MODIFY text LONGTEXT;







#create table file(
#                     id Integer not null comment '文件序列',
#                     file varchar(1000) not null comment '文件信息',
#                     ip varchar(100) not null comment '文件IP',
#                    location varchar(500) not null comment '文件位置'
#);



drop table message;
#drop table file;