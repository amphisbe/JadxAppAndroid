package com.bytedance.sdk.shortplay.a;

import Pb.X;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.applog.game.GameReportHelper;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.shortplay.a.k;
import com.bytedance.sdk.shortplay.a.n;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicBoolean f18981a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CopyOnWriteArrayList<PSSDK.ActionResultListener> f18982b = new CopyOnWriteArrayList<>();

    public static void a() {
        String strA = j.a("ac_token", "");
        long jA = j.a("ac_token_et");
        if (TextUtils.isEmpty(strA) || jA - SignalManager.TWENTY_FOUR_HOURS_MILLIS < System.currentTimeMillis() || !l.b().appId.equals(j.a("appid", ""))) {
            j.b("ac_token", "");
            a(true, null);
        }
    }

    public static String b() {
        return j.a("ac_token", "");
    }

    private static boolean c() {
        return !TextUtils.isEmpty(j.a("ac_token", "")) && j.a("ac_token_et") > System.currentTimeMillis();
    }

    public static void a(@Nullable PSSDK.ActionResultListener actionResultListener) {
        a(false, actionResultListener);
    }

    public static /* synthetic */ void b(PSSDK.ActionResultListener actionResultListener) {
        if (!f18981a.compareAndSet(false, true)) {
            if (actionResultListener != null) {
                f18982b.add(actionResultListener);
                return;
            }
            return;
        }
        if (actionResultListener != null) {
            f18982b.add(actionResultListener);
        }
        String strA = g.a();
        if (TextUtils.isEmpty(strA)) {
            strA = UUID.randomUUID().toString();
        }
        String strB = h.b();
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        String strA2 = h.a(strB, l.b().securityKey, strValueOf, strA);
        JSONObject jSONObjectA = f.a();
        try {
            jSONObjectA.put("nonce", strB);
            jSONObjectA.put(CampaignEx.JSON_KEY_TIMESTAMP, strValueOf);
            jSONObjectA.put("uuid", strA);
            jSONObjectA.put(InAppPurchaseMetaData.KEY_SIGNATURE, strA2);
        } catch (Exception unused) {
        }
        k.a().a("/ps/access_token/register", jSONObjectA, new k.a() { // from class: com.bytedance.sdk.shortplay.a.o.1
            @Override // com.bytedance.sdk.shortplay.a.k.b
            public final void a(IOException iOException) {
                o.a(new PSSDK.ErrorInfo(-1, iOException.getMessage()));
            }

            @Override // com.bytedance.sdk.shortplay.a.k.b
            public final /* bridge */ /* synthetic */ boolean a(X x3, JSONObject jSONObject) {
                return a2(x3, jSONObject);
            }

            /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method */
            private static boolean a2(X x3, JSONObject jSONObject) {
                int i7;
                String strOptString;
                try {
                    i7 = jSONObject.getInt(Module.ResponseKey.Code);
                    strOptString = jSONObject.optString(PglCryptUtils.KEY_MESSAGE);
                    e.a("req.reqId = ", jSONObject.optString("req_id"));
                } catch (Exception e2) {
                    o.a(new PSSDK.ErrorInfo(-1, e2.getMessage()));
                }
                if (i7 != 0) {
                    o.a(new PSSDK.ErrorInfo(i7, strOptString));
                    d.a(x3, i7, strOptString);
                    return false;
                }
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                String string = jSONObject2.getString("access_token");
                long j = jSONObject2.getLong("expire");
                j.b("ac_token", string);
                long jCurrentTimeMillis = System.currentTimeMillis() + j;
                SharedPreferences sharedPreferencesA = j.a();
                if (sharedPreferencesA != null) {
                    sharedPreferencesA.edit().putLong("ac_token_et", jCurrentTimeMillis).apply();
                }
                j.b("appid", l.b().appId);
                o.a((PSSDK.ErrorInfo) null);
                return false;
            }
        }, null);
    }

    public static /* synthetic */ void a(PSSDK.ErrorInfo errorInfo) {
        f18981a.set(false);
        for (PSSDK.ActionResultListener actionResultListener : f18982b) {
            if (errorInfo != null) {
                actionResultListener.onFail(errorInfo);
            } else {
                actionResultListener.onSuccess();
            }
        }
        f18982b.clear();
    }

    private static void a(boolean z3, @Nullable final PSSDK.ActionResultListener actionResultListener) {
        if (z3 || !c()) {
            n.a(new n.a(GameReportHelper.REGISTER) { // from class: com.bytedance.sdk.shortplay.a.o.2
                @Override // java.lang.Runnable
                public final void run() {
                    o.b(actionResultListener);
                }
            });
        } else if (actionResultListener != null) {
            actionResultListener.onSuccess();
        }
    }
}
