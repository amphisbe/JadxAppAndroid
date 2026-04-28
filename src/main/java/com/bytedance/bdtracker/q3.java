package com.bytedance.bdtracker;

import android.app.Application;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.applog.IExtraParams;
import com.bytedance.applog.Level;
import com.bytedance.applog.util.SensitiveUtils;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class q3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a[] f17897c = {new a(TTVideoEngineInterface.PLAY_API_KEY_APPID, TTVideoEngineInterface.PLAY_API_KEY_APPID, String.class), new a("google_aid", "google_aid", String.class), new a("carrier", "carrier", String.class), new a("mcc_mnc", "mcc_mnc", String.class), new a("sim_region", "sim_region", String.class), new a("device_id", "device_id", String.class), new a("bd_did", "bd_did", String.class), new a("install_id", "iid", String.class), new a("clientudid", "clientudid", String.class), new a(TTVideoEngineInterface.PLAY_API_KEY_APPNAME, TTVideoEngineInterface.PLAY_API_KEY_APPNAME, String.class), new a("app_version", "version_name", String.class), new a(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, Integer.class), new a("manifest_version_code", "manifest_version_code", Integer.class), new a(TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE, TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE, Integer.class), new a("sdk_version_code", "sdk_version_code", Integer.class)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile IExtraParams f17898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f17899b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f17900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f17901b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Class f17902c;

        public a(String str, String str2, Class cls) {
            this.f17900a = str;
            this.f17901b = str2;
            this.f17902c = cls;
        }
    }

    public q3(d dVar) {
        this.f17899b = dVar;
    }

    public String a(JSONObject jSONObject, String str, boolean z3, Level level) {
        if (this.f17899b.f17471n == null || TextUtils.isEmpty(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderBuildUpon = uri.buildUpon();
        HashMap map = new HashMap();
        a(jSONObject, z3, map, level);
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (!queryParameterNames.contains(str2) && !TextUtils.isEmpty(str3)) {
                builderBuildUpon.appendQueryParameter(str2, (String) entry.getValue());
            }
        }
        return builderBuildUpon.build().toString();
    }

    public void a(JSONObject jSONObject, boolean z3, Map<String, String> map, Level level) {
        HashMap<String, String> extraParams;
        Application application = this.f17899b.f17471n;
        if (application == null || map == null || level == null) {
            return;
        }
        map.put("_rticket", String.valueOf(System.currentTimeMillis()));
        map.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM, "android");
        if (z3) {
            map.put("ssmix", "a");
        }
        if (TextUtils.isEmpty(a5.f17401a)) {
            DisplayMetrics displayMetrics = application.getResources().getDisplayMetrics();
            int i7 = displayMetrics == null ? 0 : displayMetrics.widthPixels;
            DisplayMetrics displayMetrics2 = application.getResources().getDisplayMetrics();
            int i9 = displayMetrics2 == null ? 0 : displayMetrics2.heightPixels;
            if (i7 > 0 && i9 > 0) {
                a5.f17401a = i7 + "*" + i9;
            }
        }
        String str = a5.f17401a;
        if (!TextUtils.isEmpty(str)) {
            map.put(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, str);
        }
        if (a5.f17402b == -1) {
            a5.f17402b = application.getApplicationContext().getResources().getDisplayMetrics().densityDpi;
        }
        int i10 = a5.f17402b;
        if (i10 > 0) {
            map.put("dpi", String.valueOf(i10));
        }
        map.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICETYPE, Build.MODEL);
        map.put("device_brand", Build.BRAND);
        map.put(MediaFormat.KEY_LANGUAGE, application.getResources().getConfiguration().locale.getLanguage());
        map.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        String strSubstring = Build.VERSION.RELEASE;
        if (strSubstring != null && strSubstring.length() > 10) {
            strSubstring = strSubstring.substring(0, 10);
        }
        map.put(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, strSubstring);
        String strA = s4.a(application, false);
        if (!TextUtils.isEmpty(strA)) {
            map.put("ac", strA);
        }
        int i11 = 0;
        while (true) {
            a[] aVarArr = f17897c;
            extraParams = null;
            if (i11 >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i11];
            Object objA = a(jSONObject, aVar.f17900a, (Object) null, (Class<Object>) aVar.f17902c);
            if (objA != null) {
                map.put(aVar.f17901b, objA.toString());
            }
            i11++;
        }
        String str2 = (String) a(jSONObject, "tweaked_channel", "", (Class<String>) String.class);
        if (TextUtils.isEmpty(str2)) {
            str2 = (String) a(jSONObject, "channel", "", (Class<String>) String.class);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("channel", str2);
        }
        String str3 = (String) a(jSONObject, "cdid", (Object) null, (Class<Object>) String.class);
        if (!TextUtils.isEmpty(str3)) {
            map.put("cdid", str3);
        }
        v4.a();
        SensitiveUtils.appendSensitiveParams(this, jSONObject, map, true, level);
        if (level == Level.L0) {
            String str4 = (String) a(jSONObject, "openudid", (Object) null, (Class<Object>) String.class);
            if (!TextUtils.isEmpty(str4)) {
                map.put("openudid", str4);
            }
        }
        this.f17899b.getAppContext();
        try {
            if (this.f17898a != null) {
                extraParams = this.f17898a.getExtraParams(level);
            }
            if (extraParams == null || extraParams.isEmpty()) {
                return;
            }
            for (Map.Entry<String, String> entry : extraParams.entrySet()) {
                if (entry != null) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value) && !map.containsKey(key)) {
                        map.put(key, value);
                    }
                }
            }
        } catch (Throwable th) {
            this.f17899b.f17455D.error(11, "Add extra params failed.", th, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String[] a(com.bytedance.bdtracker.e0 r8, org.json.JSONObject r9, int r10) {
        /*
            r7 = this;
            com.bytedance.applog.UriConfig r8 = r8.e()
            r0 = 0
            r1 = 1
            if (r10 == 0) goto L21
            if (r10 == r1) goto Ld
            java.lang.String[] r8 = new java.lang.String[r0]
            goto L25
        Ld:
            java.lang.String r10 = r8.getBusinessUri()
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 != 0) goto L21
            java.lang.String[] r10 = new java.lang.String[r1]
            java.lang.String r8 = r8.getBusinessUri()
            r10[r0] = r8
            r8 = r10
            goto L25
        L21:
            java.lang.String[] r8 = r8.getSendUris()
        L25:
            int r10 = r8.length
            java.lang.String[] r2 = new java.lang.String[r10]
            com.bytedance.bdtracker.d r3 = r7.f17899b
            boolean r3 = r3.f17456E
        L2c:
            if (r0 >= r10) goto L58
            r4 = r8[r0]
            r2[r0] = r4
            if (r3 == 0) goto L43
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = r2[r0]
            java.lang.String r6 = "?tt_data=a"
            java.lang.String r4 = com.mbridge.msdk.video.bt.component.e.i(r4, r5, r6)
            r2[r0] = r4
        L43:
            r4 = r2[r0]
            com.bytedance.applog.Level r5 = com.bytedance.applog.Level.L1
            java.lang.String r4 = r7.a(r9, r4, r1, r5)
            r2[r0] = r4
            java.lang.String[] r5 = com.bytedance.bdtracker.o4.f17860c
            java.lang.String r4 = com.bytedance.bdtracker.o3.a(r4, r5)
            r2[r0] = r4
            int r0 = r0 + 1
            goto L2c
        L58:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.q3.a(com.bytedance.bdtracker.e0, org.json.JSONObject, int):java.lang.String[]");
    }

    public <T> T a(JSONObject jSONObject, String str, T t10, Class<T> cls) {
        T tCast;
        if (jSONObject == null) {
            return (T) this.f17899b.getHeaderValue(str, t10, cls);
        }
        Object objOpt = jSONObject.opt(str);
        if (objOpt == null || cls == null) {
            tCast = null;
        } else {
            try {
                tCast = cls.cast(objOpt);
            } catch (Throwable th) {
                this.f17899b.f17455D.error(11, "Cast type failed.", th, new Object[0]);
                tCast = null;
            }
        }
        return tCast == null ? t10 : tCast;
    }
}
