package com.dingdong.api.client;



import com.dingdong.api.client.fallback.ItemClientFallbackFactory;
import com.dingdong.api.dto.ItemDTO;
import com.dingdong.api.dto.OrderDetailDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Collection;
import java.util.List;

@FeignClient(value = "item-service",fallbackFactory = ItemClientFallbackFactory.class)
public interface ItemClient {
    @GetMapping("/items")
    List<ItemDTO> queryItemsByIds(@RequestParam("ids") Collection<Long> ids);



    @PutMapping("/items/stock/deduct")
    public void deductStock(@RequestBody Collection<OrderDetailDTO> items);


}
