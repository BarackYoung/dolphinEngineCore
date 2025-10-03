package com.atom.dolphin.service.wechat.msgprocessor;

import com.alibaba.fastjson2.JSON;
import com.atom.commonsdk.wechat.anotation.WechatMsgProcessor;
import com.atom.commonsdk.wechat.message.TextMessageBasic;
import com.atom.commonsdk.wechat.msgprocessor.TextMsgProcessor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 处理接收到的文本消息
 *
 * @data: 2025/10/3
 * @author: yang lianhuan
 */
@WechatMsgProcessor
@Service
@Slf4j
public class TextMsgProcessorImpl implements TextMsgProcessor {

    @Override
    public String process(TextMessageBasic message) {
        log.info("TextMsgProcessorImpl.process,message:{}", JSON.toJSONString(message));
        return "";
    }
}
