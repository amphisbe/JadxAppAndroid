package com.bytedance.sdk.openadsdk.ZAy;

import android.text.TextUtils;
import com.applovin.impl.N;
import com.bytedance.sdk.component.CjQ.CjQ;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.PAGErrorCode;
import com.bytedance.sdk.openadsdk.api.PAGLoadListener;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.core.bzE;
import com.bytedance.sdk.openadsdk.core.settings.JEb;
import com.bytedance.sdk.openadsdk.uLe.JXf;
import com.bytedance.sdk.openadsdk.uLe.pc;
import com.bytedance.sdk.openadsdk.utils.Dvk;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.Constants;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static boolean ZAy(PAGLoadListener pAGLoadListener) {
        if (JEb.ZAy()) {
            return false;
        }
        if (pAGLoadListener == null) {
            return true;
        }
        pAGLoadListener.onError(1000, "Ad request is temporarily paused, Please contact your AM");
        return true;
    }

    public static void ZAy(final CjQ cjQ, final PAGLoadListener pAGLoadListener, final AdSlot adSlot) {
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.ZAy.ZAy.1
            @Override // java.lang.Runnable
            public void run() {
                if (!bzE.ys()) {
                    PAGLoadListener pAGLoadListener2 = pAGLoadListener;
                    if (pAGLoadListener2 != null) {
                        pAGLoadListener2.onError(10000, "Please exec TTAdSdk.init before load ad");
                        return;
                    }
                    return;
                }
                if (!com.bytedance.sdk.openadsdk.core.JEb.ed().QgL()) {
                    JXf.ZAy(new pc() { // from class: com.bytedance.sdk.openadsdk.ZAy.ZAy.1.1
                        @Override // com.bytedance.sdk.openadsdk.uLe.pc
                        public com.bytedance.sdk.openadsdk.uLe.ed.ZAy generatorModel() {
                            com.bytedance.sdk.openadsdk.uLe.ed.ZAy zAyE = N.e(Constants.LOAD_AD);
                            zAyE.JXf(adSlot.getCodeId());
                            zAyE.pc(pOH.JXf(adSlot.getDurationSlotType()));
                            zAyE.ZAy(BuildConfig.VERSION_NAME);
                            zAyE.qQ(pOH.ZAy(adSlot).toString());
                            return zAyE;
                        }
                    });
                    Dvk.pc(cjQ);
                } else {
                    PAGLoadListener pAGLoadListener3 = pAGLoadListener;
                    if (pAGLoadListener3 != null) {
                        pAGLoadListener3.onError(10004, com.bytedance.sdk.openadsdk.core.CjQ.ZAy(10004));
                    }
                }
            }
        };
        if (bzE.ys()) {
            runnable.run();
        } else {
            bzE.ed().post(runnable);
        }
    }

    public static void ZAy(AdSlot.Builder builder, PAGRequest pAGRequest) {
        Map<String, Object> extraInfo;
        if (!bzE.ys() || pAGRequest == null || builder == null || (extraInfo = pAGRequest.getExtraInfo()) == null) {
            return;
        }
        if (extraInfo.containsKey("ad_id") && extraInfo.get("ad_id") != null) {
            builder.setAdId(extraInfo.get("ad_id").toString());
        }
        if (extraInfo.containsKey(CampaignEx.JSON_KEY_CREATIVE_ID) && extraInfo.get(CampaignEx.JSON_KEY_CREATIVE_ID) != null) {
            builder.setCreativeId(extraInfo.get(CampaignEx.JSON_KEY_CREATIVE_ID).toString());
        }
        if (extraInfo.containsKey("ext") && extraInfo.get("ext") != null) {
            builder.setExt(extraInfo.get("ext").toString());
        }
        if (!extraInfo.containsKey("media_extra") || extraInfo.get("media_extra") == null) {
            return;
        }
        builder.setMediaExtra(extraInfo.get("media_extra").toString());
    }

    public static boolean ZAy(String str, PAGRequest pAGRequest, PAGLoadListener pAGLoadListener) {
        if (TextUtils.isEmpty(str) && pAGLoadListener != null) {
            pAGLoadListener.onError(1, PAGErrorCode.PAGAdErrorCodeSlotIdNULLMsg);
            return true;
        }
        if (pAGRequest != null || pAGLoadListener == null) {
            return false;
        }
        pAGLoadListener.onError(2, PAGErrorCode.PAGAdErrorCodeRequestNULLMsg);
        return true;
    }
}
