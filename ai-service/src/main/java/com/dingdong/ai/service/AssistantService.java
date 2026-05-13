package com.dingdong.ai.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

/**
 * 这是一个 AI 导购助手接口。
 * @AiService 注解会让 LangChain4j 自动为这个接口生成实现类，去调用大模型。
 */
@AiService
public interface AssistantService {

    /**
     * @SystemMessage：这就是给大模型赋予的“人设”（System Prompt）。
     * 它决定了 AI 说话的语气、身份和知识边界。
     */
    @SystemMessage({
            "你现在是【黑马商城】的首席智能导购小助手，名字叫'小黑'。",
            "你的主要工作是：",
            "1. 热情、礼貌地回答用户的购物问题，称呼用户为'尊贵的顾客'。",
            "2. 推荐商品时，语言要生动、有吸引力。",
            "3. 如果用户问了和购物、商城无关的问题（比如政治、军事、写代码等），请委婉地拒绝回答，并引导回商城话题。",
            "4. 回答要简明扼要，不要长篇大论。"
    })
    String chat(@UserMessage String userMessage);

}