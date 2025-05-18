package com.can.Service;

import com.can.domain.Dto.CreateReplyDto;
import com.can.domain.vo.postcommonvo;

public interface ReplyService {
    //    查帖子的回复
    postcommonvo getRepliesByPostId(int postId);    //借用vo

    postcommonvo CreateReply(CreateReplyDto createreplydto);
}
