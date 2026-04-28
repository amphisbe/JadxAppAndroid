package com.kwai.network.a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.b0;
import com.kwai.network.a.j5;
import com.kwai.network.a.l;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ip implements b0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Context f22372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public String f22373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f22374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22375d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public l f22377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public b0.a.e f22378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public b0.a.b f22379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public b0.a.InterfaceC0194a f22380i;

    @Nullable
    public b0.a.f j;

    @Nullable
    public b0.a.g k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public b0.a.c f22381l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public b0.a.d f22382m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public b0.a.h f22383n;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22376e = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f22384o = 0;

    public ip(@NonNull Context context) {
        this.f22372a = context;
    }

    public boolean a(int i7, int i9) {
        kp.a(jp.f22461c.f22463a, "播放失败，what: " + i7 + ", extra: " + i9);
        String str = this.f22373b;
        int iHashCode = hashCode();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", str);
            jSONObject.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, i7);
            jSONObject.put("error_message", "播放失败");
            jSONObject.put("hash_code", iHashCode);
        } catch (JSONException e2) {
            gc.d("ks_ad_video_log", "媒体播放器埋点上报失败，e: " + e2.getMessage());
        }
        ((d9) c9.f21866f).a("alliance_media_player_error", jSONObject);
        b0.a.c cVar = this.f22381l;
        return cVar != null && cVar.a(this, i7, i9);
    }

    @Override // com.kwai.network.a.b0.a
    public void d() {
        if (this.f22377f == null) {
            kp.a(jp.f22460b.f22463a, "MediaSource is null");
            int i7 = jp.f22460b.f22463a;
            a(i7, i7);
            throw new IllegalStateException("MediaSource is null");
        }
        this.f22384o = SystemClock.elapsedRealtime();
        l lVar = this.f22377f;
        l.b bVar = lVar.f22550a;
        String str = bVar == l.b.URL ? lVar.f22551b : lVar.f22552c;
        if (bVar == l.b.MANIFEST) {
            ArrayList arrayList = (ArrayList) kp.a(str);
            str = !arrayList.isEmpty() ? (String) arrayList.get(0) : null;
        }
        int iHashCode = hashCode();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", str);
            jSONObject.put("hash_code", iHashCode);
        } catch (JSONException e2) {
            gc.d("ks_ad_video_log", "媒体播放器埋点上报失败，e: " + e2.getMessage());
        }
        ((d9) c9.f21866f).a("alliance_media_player_prepare", jSONObject);
        if (TextUtils.isEmpty(str)) {
            kp.a(jp.f22460b.f22463a, "MediaSource url is null");
            throw new IllegalStateException("MediaSource url is null");
        }
        this.f22373b = str;
        this.f22374c = str;
    }

    public void h() {
        ji jiVar;
        ti tiVar;
        gc.d("ks_ad_video_log", "notifyOnFirstFrame");
        long jElapsedRealtime = this.f22384o > 0 ? SystemClock.elapsedRealtime() - this.f22384o : 0L;
        String str = this.f22373b;
        int iHashCode = hashCode();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", str);
            jSONObject.put("duration_ms", jElapsedRealtime);
            jSONObject.put("hash_code", iHashCode);
        } catch (JSONException e2) {
            gc.d("ks_ad_video_log", "媒体播放器埋点上报失败，e: " + e2.getMessage());
        }
        ((d9) c9.f21866f).a("alliance_media_player_first_frame", jSONObject);
        b0.a.h hVar = this.f22383n;
        if (hVar == null || (tiVar = (jiVar = (ji) ((j5.a) hVar).f22415a).f22449a) == null) {
            return;
        }
        tiVar.a(3);
        Iterator<ui> it = jiVar.f22450b.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }

    public final void i() {
        gc.d("ks_ad_video_log", "notifyOnPrepared");
        long jElapsedRealtime = this.f22384o > 0 ? SystemClock.elapsedRealtime() - this.f22384o : 0L;
        String str = this.f22373b;
        int iHashCode = hashCode();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", str);
            jSONObject.put("duration_ms", jElapsedRealtime);
            jSONObject.put("hash_code", iHashCode);
        } catch (JSONException e2) {
            gc.d("ks_ad_video_log", "媒体播放器埋点上报失败，e: " + e2.getMessage());
        }
        ((d9) c9.f21866f).a("alliance_media_player_prepared", jSONObject);
        this.f22375d = true;
        b0.a.e eVar = this.f22378g;
        if (eVar != null) {
            eVar.a(this);
        }
        if (this.f22376e) {
            start();
        }
    }

    public void j() {
        this.f22384o = 0L;
        this.f22378g = null;
        this.f22379h = null;
        this.j = null;
        this.f22380i = null;
        this.k = null;
        this.f22382m = null;
        this.f22381l = null;
    }
}
