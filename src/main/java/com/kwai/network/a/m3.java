package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l3 f22684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o3 f22685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f22686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n3 f22687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final JSONObject f22688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final JSONObject f22689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f22690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f22691i = System.currentTimeMillis();
    public final long j;
    public final float k;

    public static class a {
        public static long k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static long f22692l;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f22693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public l3 f22694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public o3 f22695c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f22696d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public n3 f22697e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public JSONObject f22698f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public JSONObject f22699g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f22700h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f22701i;
        public float j = 1.0f;

        public a(@NonNull String str) {
            this.f22693a = str;
        }

        public m3 a() {
            if (k3.a().f22485d) {
                if (TextUtils.isEmpty(this.f22693a) || TextUtils.isEmpty(this.f22696d) || TextUtils.isEmpty(this.f22700h)) {
                    throw new IllegalArgumentException("param is error, please check it");
                }
                if (k3.a().f22486e) {
                    String str = this.f22700h;
                    if (!(TextUtils.isEmpty(str) ? false : Pattern.matches("^[a-zA-Z0-9_]{1,64}$", str))) {
                        throw new IllegalArgumentException("event_id format error, please check it");
                    }
                }
            } else {
                if (TextUtils.isEmpty(this.f22693a) || TextUtils.isEmpty(this.f22696d) || TextUtils.isEmpty(this.f22700h)) {
                    return null;
                }
                if (k3.a().f22486e) {
                    String str2 = this.f22700h;
                    if (!(TextUtils.isEmpty(str2) ? false : Pattern.matches("^[a-zA-Z0-9_]{1,64}$", str2))) {
                        return null;
                    }
                }
            }
            if (k3.a().f22484c != null) {
                this.f22699g = k3.a().f22484c;
            }
            return new m3(this);
        }
    }

    public m3(a aVar) {
        this.f22683a = aVar.f22693a;
        this.f22684b = aVar.f22694b;
        this.f22685c = aVar.f22695c;
        this.f22686d = aVar.f22696d;
        this.f22687e = aVar.f22697e;
        this.f22688f = aVar.f22698f;
        this.f22689g = aVar.f22699g;
        this.f22690h = aVar.f22700h;
        this.j = aVar.f22701i;
        this.k = aVar.j;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        C3139f.a(jSONObject, TextureRenderKeys.KEY_IS_INDEX, this.j);
        C3139f.a(jSONObject, "event_id", this.f22690h);
        try {
            jSONObject.put("ratio", this.k);
        } catch (Throwable unused) {
        }
        C3139f.a(jSONObject, "client_time", this.f22691i);
        l3 l3Var = this.f22684b;
        if (l3Var != null) {
            C3139f.a(jSONObject, "biz", l3Var.f22578a);
        }
        o3 o3Var = this.f22685c;
        if (o3Var != null) {
            C3139f.a(jSONObject, "sub_biz", o3Var.f22899a);
        }
        C3139f.a(jSONObject, ITTVideoEngineEventSource.KEY_TAG, this.f22686d);
        n3 n3Var = this.f22687e;
        if (n3Var != null) {
            C3139f.a(jSONObject, "type", n3Var.f22786a);
        }
        JSONObject jSONObject2 = this.f22688f;
        if (jSONObject2 != null) {
            C3139f.a(jSONObject, "msg", jSONObject2);
        }
        JSONObject jSONObject3 = this.f22689g;
        if (jSONObject3 != null) {
            C3139f.a(jSONObject, "extra_param", jSONObject3);
        }
        return jSONObject.toString();
    }
}
