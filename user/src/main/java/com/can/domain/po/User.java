package com.can.domain.po;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("users")
public class User {

  private int id;
  private String username;
  private String password;
  private String email;
  private java.sql.Timestamp createdAt;
  private String power;
  private int  points;




}
