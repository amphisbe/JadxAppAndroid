package com.kwai.network.a;

import com.ss.ttvideoengine.utils.Error;

/* JADX INFO: loaded from: classes3.dex */
public class z5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static z5 f23868c = new z5(-1, "请求超时事件");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static z5 f23869d = new z5(-2, "请求异常");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f23871b;

    static {
        new z5(-1000, "该业务组件未加载");
        new z5(40001, "网络错误");
        new z5(40002, "数据解析错误");
        new z5(40003, "数据为空");
        new z5(40004, "视频资源缓存失败");
        new z5(40005, "网络超时");
        new z5(40007, "图片下载失败");
        new z5(40008, "广告场景不匹配");
        new z5(40009, "广告加载异常");
        new z5(40010, "activity场景不匹配");
        new z5(40011, "sdk初始化失败");
        new z5(40012, "权限未开启");
        new z5(Error.TOPAUTHInvalidTimestamp, "更多视频请前往快手App查看");
        new z5(100007, "复制链接失败，请稍后重试");
        new z5(100008, "内容有点敏感，不可以发送哦");
        new z5(130001, "数据不存在");
        new z5(0, "网络超时");
    }

    public z5(int i7, String str) {
        this.f23870a = i7;
        this.f23871b = str;
    }
}
