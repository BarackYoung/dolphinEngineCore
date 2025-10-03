package com.atom.dolphin.impl.wechat;

import com.atom.commonsdk.exception.BusinessException;
import com.atom.commonsdk.model.ResultCode;
import com.atom.commonsdk.wechat.WechatMsgService;
import com.atom.commonsdk.wechat.bean.WechatMsg;
import com.atom.commonsdk.wechat.enums.CryptType;
import com.atom.dolphin.wechat.WechatMsgAPI;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;
import org.apache.dubbo.remoting.http12.HttpRequest;
import org.apache.dubbo.remoting.http12.HttpResponse;
import org.apache.dubbo.rpc.RpcContext;
import org.springframework.beans.factory.annotation.Value;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/**
 * WechatMsgImpl
 *
 * @data: 2025/10/3
 * @author: yang lianhuan
 */
@DubboService
@Slf4j
public class WechatMsgImpl implements WechatMsgAPI {

    @Resource
    private WechatMsgService wechatMsgService;

    @Value("${wechat.third.token}")
    private String token;

    @Override
    public String wechatInfo(String timestamp, String nonce, String msgSignature, HttpRequest request) {
        String postData = null;
        try (InputStream inputStream = request.inputStream()) {
            postData = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            log.error("WechatMsgImpl.wechatConfig", e);
            throw new BusinessException(ResultCode.SYSTEM_ERROR);
        }
        log.info("PublicAccountMsgImpl.wechatInfo.postData:{}", postData);
        WechatMsg wechatMsg = new WechatMsg();
        wechatMsg.setMsgSignature(msgSignature);
        wechatMsg.setNonce(nonce);
        wechatMsg.setToken(token);
        wechatMsg.setTimestamp(timestamp);
        wechatMsg.setCryptType(CryptType.ENCODED);
        wechatMsg.setXmlMsgContent(postData);
        String result = wechatMsgService.process(wechatMsg);
        HttpResponse response = RpcContext.getServiceContext().getResponse(HttpResponse.class);
        try (OutputStream outputStream = response.outputStream()) {
            outputStream.write(result.getBytes(StandardCharsets.UTF_8));
            response.commit();
        } catch (Exception e) {
            log.error("PublicAccountMsgImpl.wechatInfo.write.error", e);
            throw new BusinessException(ResultCode.SYSTEM_ERROR);
        }
        return result;
    }

    @Override
    public String wechatMsg(String timestamp, String nonce, String msgSignature, String appid, HttpRequest request) {
        String postData = null;
        try (InputStream inputStream = request.inputStream()) {
            postData = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            log.error("WechatMsgImpl.wechatMsg", e);
            throw new BusinessException(ResultCode.SYSTEM_ERROR);
        }
        log.info("PublicAccountMsgImpl.wechatMsg.postData:{}", postData);
        WechatMsg wechatMsg = new WechatMsg();
        wechatMsg.setMsgSignature(msgSignature);
        wechatMsg.setNonce(nonce);
        wechatMsg.setAppid(appid);
        wechatMsg.setToken(token);
        wechatMsg.setTimestamp(timestamp);
        wechatMsg.setCryptType(CryptType.ENCODED);
        wechatMsg.setXmlMsgContent(postData);
        String result = wechatMsgService.process(wechatMsg);
        HttpResponse response = RpcContext.getServiceContext().getResponse(HttpResponse.class);
        try (OutputStream outputStream = response.outputStream()) {
            outputStream.write(result.getBytes(StandardCharsets.UTF_8));
            response.commit();
        } catch (Exception e) {
            log.error("PublicAccountMsgImpl.wechatMsg.write.error", e);
            throw new BusinessException(ResultCode.SYSTEM_ERROR);
        }
        return result;
    }

    @Override
    public String wechatTest(String appid) {
        return appid;
    }
}
