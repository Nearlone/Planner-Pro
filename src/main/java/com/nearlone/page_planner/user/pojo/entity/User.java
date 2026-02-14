package com.nearlone.page_planner.user.pojo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("users") // 指定对应的数据库表名
public class User {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String username;

    // 重点：告诉 MyBatis-Plus，Java 里的 password 对应数据库里的 password_hash
    @TableField("password_hash")
    private String password;

    private String nickname;

    private String email;

    private String role;

    @TableField("is_public")
    private Integer isPublic; // 注意不要用 boolean，用 Integer 或 Boolean 对象包装类

    @TableField("created_at")
    private LocalDateTime createdAt;

    @TableField("updated_at")
    private LocalDateTime updatedAt;
}