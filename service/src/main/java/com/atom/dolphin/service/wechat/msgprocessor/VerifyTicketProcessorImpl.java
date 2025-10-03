package com.atom.dolphin.service.wechat.msgprocessor;

import com.atom.commonsdk.wechat.anotation.WechatMsgProcessor;
import com.atom.commonsdk.wechat.message.VerifyTicketMessage;
import com.atom.commonsdk.wechat.msgprocessor.VerifyTicketProcessor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 授权事件接收配置：用于接收component_verify_ticket
 *
 * @data: 2025/10/3
 * @author: yang lianhuan
 */
@WechatMsgProcessor
@Service
@Slf4j
public class VerifyTicketProcessorImpl implements VerifyTicketProcessor {

    @Override
    public String process(VerifyTicketMessage message) {
        log.info("VerifyTicketProcessorImpl.process,message:{}", message);
        return "success";
    }
}
