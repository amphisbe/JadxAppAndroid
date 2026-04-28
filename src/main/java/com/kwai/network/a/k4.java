package com.kwai.network.a;

import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.kwai.network.sdk.event.AllianceConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class k4 implements p8.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b5 f22487a;

    public k4(b5 rewardData) {
        Intrinsics.checkNotNullParameter(rewardData, "rewardData");
        this.f22487a = rewardData;
    }

    public final void a(int i7, Map<String, String> map) throws JSONException {
        c5 c5Var = c5.f21857a;
        b5 b5Var = this.f22487a;
        c5Var.a(b5Var.f21773b, Long.valueOf(b5Var.f21775d.creativeId), i7, this.f22487a.f21775d.adTrackInfo, map);
    }

    public void sendBidLose(String str, String str2) throws JSONException {
        a5.f21715a.b(this.f22487a.f21773b, "sendBidLose");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null || str.length() == 0) {
            str = PerfUtils.NATIVE_SECURITY_SESSION_ID;
        }
        linkedHashMap.put(AllianceConstants.Report.PARAM_KEY_AUCTION_LOSS, str);
        if (str2 == null || str2.length() == 0) {
            str2 = PerfUtils.NATIVE_SECURITY_SESSION_ID;
        }
        linkedHashMap.put(AllianceConstants.Report.PARAM_KEY_AUCTION_PRICE, str2);
        a(1302, linkedHashMap);
    }

    public void sendBidWin(String str) throws JSONException {
        a5.f21715a.b(this.f22487a.f21773b, "sendBidWin");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null || str.length() == 0) {
            str = PerfUtils.NATIVE_SECURITY_SESSION_ID;
        }
        linkedHashMap.put(AllianceConstants.Report.PARAM_KEY_AUCTION_MIN_TO_WIN, str);
        a(1301, linkedHashMap);
    }
}
