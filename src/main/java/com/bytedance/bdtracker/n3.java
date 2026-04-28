package com.bytedance.bdtracker;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.applog.profile.UserProfileCallback;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class n3 implements Runnable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Handler f17817g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f17820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final UserProfileCallback f17821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f17822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f17823f;

    public n3(d dVar, String str, String str2, JSONObject jSONObject, UserProfileCallback userProfileCallback, Context context) {
        this.f17823f = dVar;
        this.f17818a = str;
        this.f17819b = str2;
        this.f17820c = jSONObject;
        this.f17821d = userProfileCallback;
        this.f17822e = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!s4.b(this.f17822e)) {
                f17817g.post(new l3(this, 0));
                return;
            }
            HashMap map = new HashMap();
            map.put(CommonGatewayClient.HEADER_CONTENT_TYPE, "application/json");
            map.put("X-APIKEY", this.f17819b);
            this.f17823f.getNetClient().execute((byte) 1, this.f17818a, this.f17820c, map, (byte) 0, false, 60000);
            f17817g.post(new m3(this));
        } catch (Throwable th) {
            this.f17823f.f17455D.error(9, "Report profile failed", th, new Object[0]);
            f17817g.post(new l3(this, 1));
        }
    }
}
