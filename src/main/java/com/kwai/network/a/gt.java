package com.kwai.network.a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.framework.adCommon.model.AdTrackInfo;
import com.kwai.network.framework.adCommon.model.KNAdInfo;
import com.kwai.network.framework.adCommon.model.KNData;
import com.kwai.network.framework.adCommon.model.KNPackInfo;
import com.kwai.network.library.crash.CrashUploadRateConfig;
import com.kwai.network.library.crash.config.BlockConfig;
import com.kwai.network.library.crash.config.FeatureConfig;
import com.kwai.network.library.crash.config.MonitorConfig;
import com.kwai.network.library.crash.model.CrashRation;
import com.kwai.network.library.crash.model.ExceptionRemoteConfig;
import com.kwai.network.library.crash.model.message.AnrReason;
import com.kwai.network.library.customLogger.intenal.CustomEventRation;
import com.kwai.network.library.datamonitor.bean.CheckPointRuleMap;
import com.kwai.network.library.datamonitor.bean.DataCheckRuleMap;
import com.kwai.network.library.datamonitor.bean.ReportCheckDataRule;
import com.kwai.network.library.datamonitor.bean.VersionRule;
import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogEndResponse;
import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogPrepareResponse;
import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogStartResponse;
import com.kwai.network.library.log.obiwan.obiwan.upload.model.LogUploadTokenResponse;
import com.kwai.network.library.log.obiwan.obiwan.upload.model.StartExtra;
import com.kwai.network.library.log.obiwan.obiwan.upload.retrieve.azeroth.ObiwanConfig;
import com.kwai.network.library.switchconfig.model.AllianceSwitchModel;
import g8.EnumC3521a;

/* JADX INFO: loaded from: classes3.dex */
@qs({EnumC3521a.f32385c, EnumC3521a.f32384b})
public class gt extends ys {
    @Override // com.kwai.network.a.ys
    public int a() {
        return 1002007;
    }

    @Override // com.kwai.network.a.ys
    public String b() {
        return "JsonInitTask";
    }

    @Override // com.kwai.network.a.ys
    public String a(@Nullable Throwable th) {
        StringBuilder sb2 = new StringBuilder("json初始化失败。t = ");
        sb2.append(th != null ? th.toString() : "");
        return sb2.toString();
    }

    @Override // com.kwai.network.a.ys
    public void a(@NonNull Context context) {
        t6.f23292a.put(CrashUploadRateConfig.class, new fq());
        t6.f23292a.put(AnrReason.class, new aq());
        t6.f23292a.put(FeatureConfig.class, new jq());
        t6.f23292a.put(MonitorConfig.class, new sq());
        t6.f23292a.put(CrashRation.class, new eq());
        t6.f23292a.put(BlockConfig.class, new bq());
        t6.f23292a.put(ExceptionRemoteConfig.class, new iq());
        t6.f23292a.put(ObiwanConfig.Task.class, new yq());
        t6.f23292a.put(ObiwanConfig.class, new tq());
        t6.f23292a.put(LogUploadTokenResponse.class, new rq());
        t6.f23292a.put(StartExtra.class, new vq());
        t6.f23292a.put(LogEndResponse.class, new oq());
        t6.f23292a.put(LogPrepareResponse.class, new pq());
        t6.f23292a.put(LogStartResponse.class, new qq());
        t6.f23292a.put(ObiwanConfig.LogConfig.class, new nq());
        t6.f23292a.put(KNPackInfo.VideoInfo.class, new ar());
        t6.f23292a.put(AdTrackInfo.class, new xp());
        t6.f23292a.put(AdTrackInfo.AdTrackUrl.class, new yp());
        t6.f23292a.put(KNData.class, new lq());
        t6.f23292a.put(KNAdInfo.class, new kq());
        t6.f23292a.put(KNPackInfo.VideoInfo.CDN.class, new cq());
        t6.f23292a.put(KNPackInfo.class, new mq());
        t6.f23292a.put(AllianceSwitchModel.class, new zp());
        t6.f23292a.put(AllianceSwitchModel.SwitchItemWrap.class, new xq());
        t6.f23292a.put(AllianceSwitchModel.SwitchItemModel.class, new wq());
        t6.f23292a.put(VersionRule.class, new zq());
        t6.f23292a.put(ReportCheckDataRule.class, new uq());
        t6.f23292a.put(DataCheckRuleMap.class, new hq());
        t6.f23292a.put(CheckPointRuleMap.class, new dq());
        t6.f23292a.put(CustomEventRation.class, new gq());
    }
}
