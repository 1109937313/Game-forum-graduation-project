package com.can.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.can.domain.vo.RepliesVo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Replies {

  private int id;
  @TableField("post_id")
  private int postId;
  @TableField("user_id")
  private int userId;

  private Integer parent_reply_id;
  private String content;
  private String username;
//  private java.sql.Timestamp createdAt;

  private   String createdAt;
}
