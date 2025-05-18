package com.can.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.can.domain.po.User;
import com.can.domain.vo.CommonVo;
import org.apache.ibatis.annotations.Update;

public interface UserService extends IService<User> {
    CommonVo login(String name, String password);
    CommonVo register(String name, String password);
    CommonVo wode(int id);

    CommonVo jia3(int id);

}
