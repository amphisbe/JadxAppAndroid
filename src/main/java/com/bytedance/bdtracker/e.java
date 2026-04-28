package com.bytedance.bdtracker;

import android.text.TextUtils;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.event.AutoTrackEventType;
import com.bytedance.applog.exception.AppCrashType;
import com.bytedance.applog.log.EventBus;
import com.bytedance.bdtracker.l0;
import com.bytedance.mpaas.IEncryptor;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e implements EventBus.DataFetcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InitConfig f17513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f17514b;

    public e(d dVar, InitConfig initConfig) {
        this.f17514b = dVar;
        this.f17513a = initConfig;
    }

    @Override // com.bytedance.applog.log.EventBus.DataFetcher
    public Object fetch() {
        String strJoin;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appId", this.f17513a.getAid());
            jSONObject.put("channel", this.f17513a.getChannel());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("AppLog版本号", "6.15.5");
            jSONObject2.put("AppLog版本地区", "海外");
            jSONObject2.put("接口加密开关", this.f17514b.f17456E);
            if (this.f17514b.f17456E) {
                IEncryptor encryptor = this.f17513a.getEncryptor();
                jSONObject2.put("是否配置了自定义加密", encryptor == null ? "未配置" : "客户端已配置");
                String strEncryptorType = "默认加密类型";
                if ((encryptor instanceof z) && !"a".equals(((z) encryptor).encryptorType())) {
                    strEncryptorType = ((z) encryptor).encryptorType();
                }
                jSONObject2.put("自定义加密类型", strEncryptorType);
            }
            jSONObject2.put("日志开关", this.f17513a.isLogEnable());
            jSONObject2.put("自定义日志打印", this.f17513a.getLogger() != null);
            jSONObject2.put("AB实验开关", this.f17513a.isAbEnable());
            jSONObject2.put("自动启动图开关", this.f17513a.autoStart());
            jSONObject2.put("自动激活开关", this.f17513a.isAutoActive());
            jSONObject2.put("H5打通开关", this.f17513a.isH5BridgeEnable());
            jSONObject2.put("H5全埋点注入", this.f17513a.isH5CollectEnable());
            if (this.f17513a.getH5BridgeAllowlist() != null && !this.f17513a.getH5BridgeAllowlist().isEmpty()) {
                jSONObject2.put("H5域名白名单", TextUtils.join("、", this.f17513a.getH5BridgeAllowlist()));
            }
            jSONObject2.put("不过滤H5域名开关", this.f17513a.isH5BridgeAllowAll());
            jSONObject2.put("全埋点开关", this.f17513a.isAutoTrackEnabled());
            ArrayList arrayList = new ArrayList();
            if (AutoTrackEventType.a(this.f17513a.getAutoTrackEventType(), 4)) {
                arrayList.add("点击事件");
            }
            if (AutoTrackEventType.a(this.f17513a.getAutoTrackEventType(), 2)) {
                arrayList.add("页面事件");
            }
            if (AutoTrackEventType.a(this.f17513a.getAutoTrackEventType(), 8)) {
                arrayList.add("页面离开事件");
            }
            if (!arrayList.isEmpty()) {
                jSONObject.put("全埋点类型", TextUtils.join("、", arrayList));
            }
            jSONObject2.put("视图曝光开关", this.f17513a.isExposureEnabled());
            jSONObject2.put("内部监控开关", this.f17513a.isMonitorEnabled());
            jSONObject2.put("采集屏幕方向开关", this.f17513a.isScreenOrientationEnabled());
            jSONObject2.put("初始化UUID", this.f17513a.getUserUniqueId());
            jSONObject2.put("初始化UUID类型", this.f17513a.getUserUniqueIdType());
            jSONObject2.put("采集OAID开关", this.f17513a.isOaidEnabled());
            jSONObject2.put("补偿OAID开关", this.f17513a.isReportOaidEnable());
            jSONObject2.put("采集ANDROID ID开关", this.f17513a.isAndroidIdEnabled());
            jSONObject2.put("采集运营商信息开关", this.f17513a.isOperatorInfoEnabled());
            jSONObject2.put("采集ICCID开关", this.f17513a.isIccIdEnabled());
            jSONObject2.put("采集SerialNumber开关", this.f17513a.isSerialNumberEnable());
            jSONObject2.put("自动采集FRAGMENT开关", this.f17513a.isAutoTrackFragmentEnabled());
            jSONObject2.put("后台静默开关", this.f17513a.isSilenceInBackground());
            jSONObject2.put("鸿蒙设备采集开关", this.f17513a.isHarmonyEnabled());
            jSONObject2.put("隐私模式开关", this.f17514b.f17481x);
            jSONObject2.put("禁止采集详细信息开关", !this.f17514b.reportPhoneDetailInfo());
            jSONObject2.put("采集Crash", AppCrashType.hasCrashType(this.f17513a.getTrackCrashType(), 1) ? "JAVA" : "不采集");
            jSONObject2.put("ALINK监听", this.f17514b.f17483z != null);
            jSONObject2.put("自定义激活参数", this.f17514b.f17452A != null);
            jSONObject2.put("延迟深度链接开关", this.f17513a.isDeferredALinkEnabled());
            jSONObject2.put("缓存文件名称", this.f17513a.getSpName());
            jSONObject2.put("数据库文件名称", this.f17513a.getDbName());
            jSONObject2.put("监听生命周期", this.f17513a.isHandleLifeCycle());
            jSONObject2.put("小版本号", this.f17513a.getVersionMinor());
            jSONObject2.put("版本号编码", String.valueOf(this.f17513a.getVersionCode()));
            jSONObject2.put("版本号", this.f17513a.getVersion());
            jSONObject2.put("应用名称", this.f17513a.getAppName());
            jSONObject2.put("圈选配置", this.f17513a.getPicker() != null);
            jSONObject2.put("当前进程", this.f17514b.f17472o.h() ? "主进程" : "子进程");
            jSONObject2.put("地区", this.f17513a.getRegion());
            jSONObject2.put("语言", this.f17513a.getLanguage());
            jSONObject2.put("PLAY开关", this.f17513a.isPlayEnable());
            jSONObject2.put("Gaid开关", this.f17513a.isGaidEnabled());
            if (this.f17513a.isGaidEnabled()) {
                jSONObject2.put("GAID 获取超时时间", this.f17513a.getGaidTimeOutMilliSeconds());
            }
            jSONObject2.put("PageMeta接口注解开关", this.f17513a.isPageMetaAnnotationEnable());
            if (this.f17513a.getUriConfig() != null) {
                ArrayList arrayList2 = new ArrayList();
                if (this.f17513a.getUriConfig().getSendUris() != null) {
                    arrayList2.addAll(Arrays.asList(this.f17513a.getUriConfig().getSendUris()));
                }
                if (l0.b.d(this.f17513a.getUriConfig().getRegisterUri())) {
                    arrayList2.add(this.f17513a.getUriConfig().getRegisterUri());
                }
                if (l0.b.d(this.f17513a.getUriConfig().getSettingUri())) {
                    arrayList2.add(this.f17513a.getUriConfig().getSettingUri());
                }
                if (l0.b.d(this.f17513a.getUriConfig().getAbUri())) {
                    arrayList2.add(this.f17513a.getUriConfig().getAbUri());
                }
                if (l0.b.d(this.f17513a.getUriConfig().getActiveUri())) {
                    arrayList2.add(this.f17513a.getUriConfig().getActiveUri());
                }
                if (l0.b.d(this.f17513a.getUriConfig().getSettingUri())) {
                    arrayList2.add(this.f17513a.getUriConfig().getSettingUri());
                }
                if (l0.b.d(this.f17513a.getUriConfig().getBusinessUri())) {
                    arrayList2.add(this.f17513a.getUriConfig().getBusinessUri());
                }
                if (l0.b.d(this.f17513a.getUriConfig().getProfileUri())) {
                    arrayList2.add(this.f17513a.getUriConfig().getProfileUri());
                }
                if (l0.b.d(this.f17513a.getUriConfig().getReportOaidUri())) {
                    arrayList2.add(this.f17513a.getUriConfig().getReportOaidUri());
                }
                if (l0.b.d(this.f17513a.getUriConfig().getAlinkAttributionUri())) {
                    arrayList2.add(this.f17513a.getUriConfig().getAlinkAttributionUri());
                }
                if (l0.b.d(this.f17513a.getUriConfig().getAlinkQueryUri())) {
                    arrayList2.add(this.f17513a.getUriConfig().getAlinkQueryUri());
                }
                strJoin = TextUtils.join("、", arrayList2);
            } else {
                strJoin = "SaaS默认";
            }
            jSONObject2.put("服务域名配置", strJoin);
            jSONObject.put("config", jSONObject2);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
