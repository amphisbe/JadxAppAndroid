package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class p7 implements d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uri f15210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Uri f15211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f15212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f15213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f15216g;

    public enum a {
        Progressive,
        Streaming
    }

    private p7() {
    }

    public static p7 a(c8 c8Var, com.applovin.impl.sdk.k kVar) {
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            String strD = c8Var.d();
            if (!URLUtil.isValidUrl(strD)) {
                kVar.O();
                if (!com.applovin.impl.sdk.o.a()) {
                    return null;
                }
                kVar.O().b("VastVideoFile", "Unable to create video file. Could not find URL.");
                return null;
            }
            Uri uri = Uri.parse(strD);
            p7 p7Var = new p7();
            p7Var.f15210a = uri;
            p7Var.f15211b = uri;
            p7Var.f15216g = a(c8Var);
            p7Var.f15212c = a((String) c8Var.a().get("delivery"));
            p7Var.f15215f = StringUtils.parseInt((String) c8Var.a().get("height"));
            p7Var.f15214e = StringUtils.parseInt((String) c8Var.a().get("width"));
            p7Var.f15213d = ((String) c8Var.a().get("type")).toLowerCase(Locale.ENGLISH);
            return p7Var;
        } catch (Throwable th) {
            kVar.O();
            if (com.applovin.impl.sdk.o.a()) {
                kVar.O().a("VastVideoFile", "Error occurred while initializing", th);
            }
            kVar.E().a("VastVideoFile", th);
            return null;
        }
    }

    public long b() {
        return this.f15216g;
    }

    public String c() {
        return this.f15213d;
    }

    public Uri d() {
        return this.f15210a;
    }

    public Uri e() {
        return this.f15211b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p7)) {
            return false;
        }
        p7 p7Var = (p7) obj;
        if (this.f15214e != p7Var.f15214e || this.f15215f != p7Var.f15215f || this.f15216g != p7Var.f15216g) {
            return false;
        }
        Uri uri = this.f15210a;
        if (uri == null ? p7Var.f15210a != null : !uri.equals(p7Var.f15210a)) {
            return false;
        }
        Uri uri2 = this.f15211b;
        if (uri2 == null ? p7Var.f15211b != null : !uri2.equals(p7Var.f15211b)) {
            return false;
        }
        if (this.f15212c != p7Var.f15212c) {
            return false;
        }
        String str = this.f15213d;
        String str2 = p7Var.f15213d;
        return str != null ? str.equals(str2) : str2 == null;
    }

    public int hashCode() {
        Uri uri = this.f15210a;
        int iHashCode = (uri != null ? uri.hashCode() : 0) * 31;
        Uri uri2 = this.f15211b;
        int iHashCode2 = (iHashCode + (uri2 != null ? uri2.hashCode() : 0)) * 31;
        a aVar = this.f15212c;
        int iHashCode3 = (iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        String str = this.f15213d;
        return Long.valueOf(this.f15216g).hashCode() + ((((((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.f15214e) * 31) + this.f15215f) * 31);
    }

    public String toString() {
        return "VastVideoFile{sourceVideoUri=" + this.f15210a + ", videoUri=" + this.f15211b + ", deliveryType=" + this.f15212c + ", fileType='" + this.f15213d + "', width=" + this.f15214e + ", height=" + this.f15215f + ", bitrate=" + this.f15216g + '}';
    }

    private static a a(String str) {
        if (StringUtils.isValidString(str)) {
            if ("progressive".equalsIgnoreCase(str)) {
                return a.Progressive;
            }
            if ("streaming".equalsIgnoreCase(str)) {
                return a.Streaming;
            }
        }
        return a.Progressive;
    }

    private static long a(c8 c8Var) {
        Map mapA = c8Var.a();
        long j = StringUtils.parseLong((String) mapA.get("bitrate"), 0L);
        if (j != 0) {
            return j;
        }
        return (StringUtils.parseLong((String) mapA.get("maxBitrate"), 0L) + StringUtils.parseLong((String) mapA.get("minBitrate"), 0L)) / 2;
    }

    public void a(Uri uri) {
        this.f15211b = uri;
    }

    public static p7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, "source_video_uri", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        Uri uri = Uri.parse(string);
        if (TextUtils.isEmpty(JsonUtils.getString(jSONObject, "video_uri", null))) {
            return null;
        }
        Uri uri2 = Uri.parse(string);
        String string2 = JsonUtils.getString(jSONObject, "file_type", null);
        if (TextUtils.isEmpty(string2)) {
            return null;
        }
        a aVarValueOf = a.valueOf(JsonUtils.getString(jSONObject, "delivery_type", a.Progressive.toString()));
        int i7 = JsonUtils.getInt(jSONObject, "width", 0);
        int i9 = JsonUtils.getInt(jSONObject, "height", 0);
        int i10 = JsonUtils.getInt(jSONObject, "bitrate", 0);
        p7 p7Var = new p7();
        p7Var.f15210a = uri;
        p7Var.f15211b = uri2;
        p7Var.f15212c = aVarValueOf;
        p7Var.f15213d = string2;
        p7Var.f15214e = i7;
        p7Var.f15215f = i9;
        p7Var.f15216g = i10;
        return p7Var;
    }

    @Override // com.applovin.impl.d4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        Uri uri = this.f15210a;
        if (uri != null) {
            JsonUtils.putString(jSONObject, "source_video_uri", uri.toString());
        }
        Uri uri2 = this.f15211b;
        if (uri2 != null) {
            JsonUtils.putString(jSONObject, "video_uri", uri2.toString());
        }
        a aVar = this.f15212c;
        JsonUtils.putString(jSONObject, "delivery_type", aVar == null ? null : aVar.toString());
        JsonUtils.putString(jSONObject, "file_type", this.f15213d);
        JsonUtils.putInt(jSONObject, "width", this.f15214e);
        JsonUtils.putInt(jSONObject, "height", this.f15215f);
        JsonUtils.putLong(jSONObject, "bitrate", this.f15216g);
        return jSONObject;
    }
}
