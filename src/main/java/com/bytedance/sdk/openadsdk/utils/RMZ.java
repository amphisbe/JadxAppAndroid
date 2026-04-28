package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class RMZ {
    public static void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, Double d9) {
        if (hjq == null || hjq.oS() == null) {
            return;
        }
        Map<String, Object> mapOS = hjq.oS();
        try {
            Object obj = hjq.oS().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) mapOS.get("nurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d9 != null) {
                    strReplace = strReplace.replace("${AUCTION_BID_TO_WIN}", String.valueOf(d9));
                }
                com.bytedance.sdk.openadsdk.core.uLe.JXf().ZAy(strReplace);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.VN.JXf("report Win error", new Object[0]);
        }
    }

    public static void ZAy(com.bytedance.sdk.openadsdk.core.model.hjQ hjq, Double d9, String str, String str2) {
        if (hjq == null || hjq.oS() == null) {
            return;
        }
        Map<String, Object> mapOS = hjq.oS();
        try {
            Object obj = hjq.oS().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) mapOS.get("lurl");
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d9 != null) {
                    strReplace = strReplace.replace("${AUCTION_PRICE}", String.valueOf(d9));
                }
                if (str != null) {
                    strReplace = strReplace.replace("${AUCTION_LOSS}", str);
                }
                if (str2 != null) {
                    strReplace = strReplace.replace("${AUCTION_WINNER}", str2);
                }
                com.bytedance.sdk.openadsdk.core.uLe.JXf().ZAy(strReplace);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.VN.JXf("report Loss error", new Object[0]);
        }
    }
}
