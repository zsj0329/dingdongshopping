package com.dingdong.gateway.filter;

import com.dingdong.common.utils.CollUtils;
import com.dingdong.gateway.config.AuthProperties;
import com.dingdong.gateway.utils.JwtTool;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;

import org.springframework.core.Ordered;

import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;

import org.springframework.util.AntPathMatcher;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@RequiredArgsConstructor
public class MyGlobalFilter implements GlobalFilter, Ordered {
    private final AuthProperties authProperties;
    private final JwtTool jwtTool;
    private final AntPathMatcher antPathMatcher=new AntPathMatcher();
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain)
    {   //1.获取请求
         ServerHttpRequest request = exchange.getRequest();
         //2.检查是否需要放行
         if (isExclude( request.getPath().toString())){
             return chain.filter(exchange);
         }

        //3.获取token
        List<String> headers = request.getHeaders().get("authorization");
         String token = null;
         Long userId =null;
        //4.校验token
        if (!CollUtils.isEmpty(headers)) {
            token = headers.get(0);
        }

        try {
           userId = jwtTool.parseToken(token);
        }
        catch (Exception e) {
            e.printStackTrace();
            ServerHttpResponse response = exchange.getResponse();
            response.setStatusCode(org.springframework.http.HttpStatus.UNAUTHORIZED);
            return response.setComplete();
        }

       //传递用户信息
        String userInfo=userId.toString();
        ServerWebExchange swe=exchange.mutate()
                .request(builder -> builder.header("user-info",userInfo))
                .build();
         //放行
         return chain.filter(swe);
    }

    @Override
    public int getOrder() {
        return 0;
    }

    private boolean isExclude(String path) {
//        for (String excludePath : authProperties.getExcludePaths()) {
//            if (path.startsWith(excludePath)){
//                return true;
//            }
//        }
//        return false;
//    }

        for (String excludePath : authProperties.getExcludePaths()) {
             if(antPathMatcher.match(excludePath,path))
                 return true;

        }
        return false;

    }

}
