package com.atom.dolphin.wechat;

import org.apache.dubbo.remoting.http12.HttpMethods;
import org.apache.dubbo.remoting.http12.HttpRequest;
import org.apache.dubbo.remoting.http12.rest.Mapping;
import org.apache.dubbo.remoting.http12.rest.Param;
import org.apache.dubbo.remoting.http12.rest.ParamType;

/**
 * 接收微信消息的API
 * 授权事件接收配置：用于接收component_verify_ticket以及授权变更通知推送。
 * 消息与事件接收配置：推送给第三方平台或由第三方平台代收的消息与事件，URL中可以包含“$APPID$”，推送的时候，会将代接收的小程序/公众号等的APPID填充在此。
 *
 * @data: 2025/10/3
 * @author: yang lianhuan
 */
@Mapping(path = "/public/v1/wechat/msg")
public interface WechatMsgAPI {

    /**
     * 用于接收component_verify_ticket以及授权变更通知推送。
     *
     * @param timestamp 时间戳
     * @param nonce 随机字符串
     * @param msgSignature 校验签名
     * @param request 请求
     * @return success
     */
    @Mapping(path = "/info", method = HttpMethods.POST)
    String wechatInfo(@Param(value = "timestamp") String timestamp,
                      @Param(value = "nonce") String nonce,
                      @Param(value = "msg_signature") String msgSignature,
                      HttpRequest request);

    /**
     * 推送给第三方平台或由第三方平台代收的消息与事件，URL中可以包含“$APPID$”，推送的时候，会将代接收的小程序/公众号等的APPID填充在此。
     *
     * @param timestamp 时间戳
     * @param nonce 随机字符串
     * @param msgSignature 校验签名
     * @param request 请求
     * @param appid 商家appid
     * @return 回包消息
     */
    @Mapping(path = "/event/{appid}", method = HttpMethods.POST)
    String wechatMsg(@Param(value = "timestamp") String timestamp,
                     @Param(value = "nonce") String nonce,
                     @Param(value = "msg_signature") String msgSignature,
                     @Param(value = "appid", type = ParamType.PathVariable) String appid,
                     HttpRequest request);

    @Mapping(path = "/test/{appid}", method = HttpMethods.POST)
    String wechatTest(@Param(value = "appid", type = ParamType.PathVariable) String appid);
}
