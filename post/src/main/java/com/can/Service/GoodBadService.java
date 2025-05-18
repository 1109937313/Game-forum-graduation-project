package com.can.Service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.can.Mapper.GoodBadMapper;
import com.can.domain.po.Goodbad;
import com.can.domain.vo.postcommonvo;



public interface GoodBadService extends IService<Goodbad> {
    postcommonvo getAllGoodBad();
    postcommonvo goodById(int id);
    postcommonvo badById(int id);
}
