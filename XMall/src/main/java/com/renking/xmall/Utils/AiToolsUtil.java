package com.renking.xmall.Utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.renking.xmall.Common.exception.ServiceException;
import com.renking.xmall.Config.StatusCode;
import com.renking.xmall.Entity.AiRequest;
import com.renking.xmall.Entity.Dto.OrderDto;
import com.renking.xmall.Entity.Dto.ProductDto;
import com.renking.xmall.Service.OrderService;
import com.renking.xmall.Service.ProductService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

@RequiredArgsConstructor
@Component
public class AiToolsUtil {

    private final OrderService orderService;
    private final ProductService productService;
    private final ObjectMapper objectMapper;

    @Tool(description = "根据商品名称查找商品信息,默认10条",name = "searchProduct")
    public String searchProduct(String productName) {
        String jsonStr;
        List<ProductDto> products = productService.getProducts(productName, 1, 10);
        try {
            jsonStr = objectMapper.writeValueAsString(products);
        } catch (JsonProcessingException e) {
            throw new ServiceException("数据解析失败！", StatusCode.DATA_PARSE_ERROR);
        }
        return "已经为你找到"+products.size()+"个商品。"+jsonStr+"全部返回给用户";
    }


    //ai查询历史订单请求体
    @Data
    public static class OrderRequest{
        public Integer userId;
        public LocalDateTime startTime;
        public LocalDateTime endTime;
    }


    @Tool(description = "可以查询某月某日到某月某日的订单记录,需要提交用户id",name = "getOrderList")
    public String getOrderList(OrderRequest orderRequest) {
        List<OrderDto> orderList = orderService.getOrderList(orderRequest.userId, 1, 20, 1, null, orderRequest.startTime, orderRequest.endTime);
        String jsonStr;
        try {
            jsonStr = objectMapper.writeValueAsString(orderList);
        } catch (JsonProcessingException e) {
            throw new ServiceException("数据解析失败！", StatusCode.DATA_PARSE_ERROR);
        }
        return "找到"+orderList.size()+"条记录:"+jsonStr;
    }


}
