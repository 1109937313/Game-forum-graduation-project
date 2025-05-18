package com.can.Client;

import com.can.domain.vo.CommonVo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient("user-service")
public interface UserClient {
    @PostMapping("/user/jia3/{id}")
    CommonVo jia3(@PathVariable("id") int id);

}


