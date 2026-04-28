package com.kwai.network.framework.adRequest.info;

import androidx.annotation.Keep;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.n5;
import com.kwai.network.a.u7;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceInfo implements u7 {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static String f23957G;
    public static String H;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Integer f23958A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public String f23959B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public String f23960C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public String f23961D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public String f23962E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public JSONArray f23963F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public GeoInfo f23964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f23965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f23967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f23968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f23969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f23970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f23971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f23972i;
    public String j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f23973l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f23974m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f23975n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f23976o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f23977p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f23978q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f23979r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Integer f23980s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Integer f23981t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Integer f23982u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Long f23983v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f23984w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Long f23985x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f23986y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Long f23987z;

    @Keep
    public DeviceInfo() {
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.kwai.network.framework.adRequest.info.DeviceInfo a() {
        /*
            Method dump skipped, instruction units count: 976
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.framework.adRequest.info.DeviceInfo.a():com.kwai.network.framework.adRequest.info.DeviceInfo");
    }

    @Override // com.kwai.network.a.u7
    public final void parseJson(JSONObject jSONObject) {
    }

    @Override // com.kwai.network.a.u7
    public final JSONObject toJson() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6 = "";
        JSONObject jSONObject = new JSONObject();
        GeoInfo geoInfo = this.f23964a;
        if (geoInfo != null) {
            C3139f.a(jSONObject, "geo", geoInfo.toJson());
        }
        C3139f.a(jSONObject, "ifa", this.f23965b);
        C3139f.a(jSONObject, "connectionType", this.f23966c);
        C3139f.a(jSONObject, MediaFormat.KEY_LANGUAGE, this.f23967d);
        C3139f.a(jSONObject, "model", this.f23968e);
        C3139f.a(jSONObject, "make", this.f23969f);
        C3139f.a(jSONObject, "vendor", this.f23970g);
        C3139f.a(jSONObject, "deviceNameMd5", this.f23971h);
        C3139f.a(jSONObject, n5.e(), this.f23972i);
        try {
            str = new String(C3139f.d(new String(C3139f.d("WkhCcFpBPT0="))));
        } catch (Exception unused) {
            str = "";
        }
        C3139f.a(jSONObject, str, this.j);
        try {
            str2 = new String(C3139f.d(new String(C3139f.d("WkhCcFpHMWtOUT09"))));
        } catch (Exception unused2) {
            str2 = "";
        }
        C3139f.a(jSONObject, str2, this.k);
        try {
            str3 = new String(C3139f.d(new String(C3139f.d("WkhCcFpITm9ZVEU9"))));
        } catch (Exception unused3) {
            str3 = "";
        }
        C3139f.a(jSONObject, str3, this.f23973l);
        try {
            str4 = new String(C3139f.d(new String(C3139f.d("YldGag=="))));
        } catch (Exception unused4) {
            str4 = "";
        }
        C3139f.a(jSONObject, str4, this.f23974m);
        try {
            str5 = new String(C3139f.d(new String(C3139f.d("YldGamJXUTE="))));
        } catch (Exception unused5) {
            str5 = "";
        }
        C3139f.a(jSONObject, str5, this.f23975n);
        C3139f.a(jSONObject, "os", this.f23976o);
        C3139f.a(jSONObject, "osv", this.f23977p);
        C3139f.a(jSONObject, "ua", this.f23978q);
        try {
            str6 = new String(C3139f.d(new String(C3139f.d("YVhBPQ=="))));
        } catch (Exception unused6) {
        }
        C3139f.a(jSONObject, str6, this.f23979r);
        C3139f.a(jSONObject, "h", this.f23980s);
        C3139f.a(jSONObject, SRStrategy.MEDIAINFO_KEY_WIDTH, this.f23981t);
        C3139f.a(jSONObject, "bright", this.f23982u);
        C3139f.a(jSONObject, IVideoEventLogger.LOG_CALLBCK_RESOLUTION, this.f23984w);
        C3139f.a(jSONObject, "physicalMemoryKBytes", this.f23983v);
        C3139f.a(jSONObject, "hardDiskSizeKBytes", this.f23985x);
        C3139f.a(jSONObject, "timeZone", this.f23986y);
        C3139f.a(jSONObject, "simMobile", this.f23958A);
        C3139f.a(jSONObject, "battery", this.f23987z);
        C3139f.a(jSONObject, "systemBootTimeMilliSec", this.f23960C);
        C3139f.a(jSONObject, "systemUpdateTimeNanoSec", this.f23961D);
        C3139f.a(jSONObject, "mobileClick", this.f23962E);
        C3139f.a(jSONObject, "mobileSlide", f23957G);
        C3139f.a(jSONObject, "mobileDoubleClick", H);
        C3139f.a(jSONObject, "installedPackages", this.f23963F);
        C3139f.a(jSONObject, "enableCoppaMode", C3139f.f22037b.enableCoppaMode);
        if (jSONObject.length() == 0) {
            return null;
        }
        return jSONObject;
    }
}
