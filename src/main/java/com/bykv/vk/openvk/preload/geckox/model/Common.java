package com.bykv.vk.openvk.preload.geckox.model;

import android.os.Build;
import com.bykv.vk.openvk.preload.a.a.b;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: loaded from: classes.dex */
public class Common {

    /* JADX INFO: renamed from: ac, reason: collision with root package name */
    @b(a = "ac")
    public String f17062ac;

    @b(a = TTVideoEngineInterface.PLAY_API_KEY_APPID)
    public long aid;

    @b(a = TTVideoEngineInterface.PLAY_API_KEY_APPNAME)
    public String appName;

    @b(a = "app_version")
    public String appVersion;

    @b(a = "device_id")
    public String deviceId;

    @b(a = "device_model")
    public String deviceModel;

    @b(a = TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM)
    public String devicePlatform;

    @b(a = "os")
    public int os = 0;

    @b(a = TTVideoEngineInterface.PLAY_API_KEY_OSVERSION)
    public String osVersion;

    @b(a = TtmlNode.TAG_REGION)
    public String region;

    @b(a = TextureRenderKeys.KEY_IS_BMF_VQSCORE_SDK_VERSION)
    public String sdkVersion;

    @b(a = "uid")
    public String uid;

    public Common(long j, String str, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Build.VERSION.SDK_INT);
        this.osVersion = sb2.toString();
        this.deviceModel = Build.MODEL;
        this.devicePlatform = "android";
        this.sdkVersion = "2.0.3-rc.9-pangle";
        this.aid = j;
        this.appVersion = str;
        this.deviceId = str2;
        this.appName = str3;
        this.f17062ac = str4;
    }

    public Common(long j, String str, String str2, String str3, String str4, String str5, String str6) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Build.VERSION.SDK_INT);
        this.osVersion = sb2.toString();
        this.deviceModel = Build.MODEL;
        this.devicePlatform = "android";
        this.sdkVersion = "2.0.3-rc.9-pangle";
        this.aid = j;
        this.appVersion = str;
        this.deviceId = str2;
        this.appName = str3;
        this.f17062ac = str4;
        this.uid = str5;
        this.region = str6;
    }
}
