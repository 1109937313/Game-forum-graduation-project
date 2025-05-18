package com.can.Service;

import com.can.domain.vo.GameStoreVo;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;


public interface GameStoreService {
    GameStoreVo GetAllGames();

    GameStoreVo GetGamedetail(int id);
    GameStoreVo SearchGame(String name) throws IOException;

    GameStoreVo deleteGameById(int postid);


    GameStoreVo addGame(int userId,String title,String content,MultipartFile file);
}
