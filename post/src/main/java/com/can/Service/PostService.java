package com.can.Service;


import com.can.domain.Dto.CreatePostDto;
import com.can.domain.vo.postcommonvo;


public interface PostService {
     postcommonvo getPostsBySectionId(int secionid);
     postcommonvo deletePosById(int id);
     postcommonvo createPost(int userId, CreatePostDto releasedto);
     postcommonvo getPostByPostId(int postId);

}
