package com.atom.dolphin.service.wechat.msgprocessor;

import com.atom.commonsdk.wechat.anotation.WechatMsgProcessor;
import com.atom.commonsdk.wechat.message.AuthorizationInfoMessage;
import com.atom.commonsdk.wechat.msgprocessor.AuthorizationInfoProcessor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 授权事件接收配置：用于接收授权变更通知推送。
 *
 * @data: 2025/10/3
 * @author: yang lianhuan
 */
@Service
@WechatMsgProcessor
@Slf4j
public class AuthorizationInfoProcessorImpl implements AuthorizationInfoProcessor {

    @Override
    public String process(AuthorizationInfoMessage message) {
        log.info("AuthorizationInfoProcessorImpl.process,message:{}", message);
        return "success";
    }
}
