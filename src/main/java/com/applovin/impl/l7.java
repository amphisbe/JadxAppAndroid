package com.applovin.impl;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import java.util.concurrent.TimeUnit;
import m.AbstractC3879d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class l7 implements d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f14667e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14668f = -1;

    private l7() {
    }

    public static l7 a(c8 c8Var, f7 f7Var, com.applovin.impl.sdk.k kVar) {
        List<String> listExplode;
        int size;
        long seconds;
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            String strD = c8Var.d();
            if (TextUtils.isEmpty(strD)) {
                kVar.O();
                if (com.applovin.impl.sdk.o.a()) {
                    kVar.O().b("VastTracker", "Unable to create tracker. Could not find URL.");
                }
                return null;
            }
            l7 l7Var = new l7();
            l7Var.f14665c = strD;
            l7Var.f14663a = (String) c8Var.a().get("id");
            l7Var.f14664b = (String) c8Var.a().get(NotificationCompat.CATEGORY_EVENT);
            l7Var.f14666d = ((Boolean) kVar.a(l4.f14339K4)).booleanValue();
            if (f7Var != null) {
                l7Var.f14666d = JsonUtils.getBoolean(f7Var.b(), "vast_fire_trackers_from_webview", Boolean.valueOf(l7Var.f14666d)).booleanValue();
            }
            l7Var.f14668f = a(l7Var.b(), f7Var);
            String str = (String) c8Var.a().get("offset");
            if (StringUtils.isValidString(str)) {
                String strTrim = str.trim();
                if (strTrim.contains("%")) {
                    l7Var.f14668f = StringUtils.parseInt(strTrim.substring(0, strTrim.length() - 1));
                } else if (strTrim.contains(":") && (size = (listExplode = CollectionUtils.explode(strTrim, ":")).size()) > 0) {
                    int i7 = size - 1;
                    long j = 0;
                    for (int i9 = i7; i9 >= 0; i9--) {
                        String str2 = listExplode.get(i9);
                        if (StringUtils.isNumeric(str2)) {
                            int i10 = Integer.parseInt(str2);
                            if (i9 == i7) {
                                seconds = i10;
                            } else if (i9 == size - 2) {
                                seconds = TimeUnit.MINUTES.toSeconds(i10);
                            } else if (i9 == size - 3) {
                                seconds = TimeUnit.HOURS.toSeconds(i10);
                            }
                            j += seconds;
                        }
                    }
                    l7Var.f14667e = j;
                    l7Var.f14668f = -1;
                }
            }
            return l7Var;
        } catch (Throwable th) {
            kVar.O();
            if (com.applovin.impl.sdk.o.a()) {
                kVar.O().a("VastTracker", "Error occurred while initializing", th);
            }
            kVar.E().a("VastTracker", th);
            return null;
        }
    }

    public String b() {
        return this.f14664b;
    }

    public String c() {
        return this.f14665c;
    }

    public boolean d() {
        return this.f14666d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l7)) {
            return false;
        }
        l7 l7Var = (l7) obj;
        if (this.f14667e != l7Var.f14667e || this.f14668f != l7Var.f14668f) {
            return false;
        }
        String str = this.f14663a;
        if (str == null ? l7Var.f14663a != null : !str.equals(l7Var.f14663a)) {
            return false;
        }
        String str2 = this.f14664b;
        if (str2 == null ? l7Var.f14664b == null : str2.equals(l7Var.f14664b)) {
            return this.f14665c.equals(l7Var.f14665c);
        }
        return false;
    }

    public int hashCode() {
        String str = this.f14663a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f14664b;
        int iF = AbstractC3879d.f((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f14665c);
        long j = this.f14667e;
        return ((iF + ((int) (j ^ (j >>> 32)))) * 31) + this.f14668f;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("VastTracker{identifier='");
        sb2.append(this.f14663a);
        sb2.append("', event='");
        sb2.append(this.f14664b);
        sb2.append("', uriString='");
        sb2.append(this.f14665c);
        sb2.append("', offsetSeconds=");
        sb2.append(this.f14667e);
        sb2.append(", offsetPercent=");
        return com.mbridge.msdk.video.bt.component.e.h(sb2, this.f14668f, '}');
    }

    public boolean a(long j, int i7) {
        long j9 = this.f14667e;
        boolean z3 = j9 >= 0;
        boolean z7 = j >= j9;
        int i9 = this.f14668f;
        return (z3 && z7) || ((i9 >= 0) && (i7 >= i9));
    }

    private static int a(String str, f7 f7Var) {
        if ("start".equalsIgnoreCase(str)) {
            return 0;
        }
        if ("firstQuartile".equalsIgnoreCase(str)) {
            return 25;
        }
        if (CampaignEx.JSON_NATIVE_VIDEO_MIDPOINT.equalsIgnoreCase(str)) {
            return 50;
        }
        if ("thirdQuartile".equalsIgnoreCase(str)) {
            return 75;
        }
        if (!CampaignEx.JSON_NATIVE_VIDEO_COMPLETE.equalsIgnoreCase(str)) {
            return -1;
        }
        if (f7Var != null) {
            return f7Var.g();
        }
        return 95;
    }

    public static l7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            return null;
        }
        l7 l7Var = new l7();
        String string = JsonUtils.getString(jSONObject, "uri_string", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        l7Var.f14665c = string;
        l7Var.f14663a = JsonUtils.getString(jSONObject, "identifier", "");
        l7Var.f14664b = JsonUtils.getString(jSONObject, NotificationCompat.CATEGORY_EVENT, "");
        l7Var.f14667e = JsonUtils.getLong(jSONObject, "offset_seconds", -1L);
        l7Var.f14668f = JsonUtils.getInt(jSONObject, "offset_percent", -1);
        return l7Var;
    }

    @Override // com.applovin.impl.d4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "identifier", this.f14663a);
        JsonUtils.putString(jSONObject, NotificationCompat.CATEGORY_EVENT, this.f14664b);
        JsonUtils.putString(jSONObject, "uri_string", this.f14665c);
        JsonUtils.putLong(jSONObject, "offset_seconds", this.f14667e);
        JsonUtils.putInt(jSONObject, "offset_percent", this.f14668f);
        return jSONObject;
    }
}
