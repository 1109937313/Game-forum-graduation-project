package com.can.Service;

import com.can.domain.po.Game;
import com.can.domain.vo.GameStoreVo;





public interface EsService {
    GameStoreVo addGameDoc(Game game);

    GameStoreVo deleteGameDocById(int id);
    GameStoreVo SearchGame(String name);
    boolean queryGameDocById(int id);


//    Gamewithtime

}