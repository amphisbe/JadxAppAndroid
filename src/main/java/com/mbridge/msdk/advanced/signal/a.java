package com.mbridge.msdk.advanced.signal;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbsignalcommon.communication.d;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.ss.texturerender.TextureRenderKeys;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f24385a = "NativeAdvancedJsUtils";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, org.json.JSONObject] */
    public static void a(Object obj, JSONObject jSONObject) {
        ?? r22;
        String str;
        String str2;
        JSONArray jSONArray;
        int i7;
        boolean z3;
        String str3;
        File file;
        String str4;
        String str5 = "";
        ?? jSONObject2 = new JSONObject();
        String str6 = PglCryptUtils.KEY_MESSAGE;
        int i9 = 1;
        if (jSONObject == null) {
            try {
                jSONObject2.put(Module.ResponseKey.Code, 1);
                jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "params is null");
                f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                return;
            } catch (JSONException e2) {
                p0.a(f24385a, e2.getMessage());
                return;
            }
        }
        try {
            jSONObject2.put(Module.ResponseKey.Code, 0);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "");
            JSONArray jSONArray2 = jSONObject.getJSONArray("resource");
            try {
                if (jSONArray2 != null) {
                    try {
                        if (jSONArray2.length() > 0) {
                            ?? jSONArray3 = new JSONArray();
                            int length = jSONArray2.length();
                            int i10 = 0;
                            while (i10 < length) {
                                JSONObject jSONObject3 = jSONArray2.getJSONObject(i10);
                                String strOptString = jSONObject3.optString("ref", str5);
                                int i11 = jSONObject3.getInt("type");
                                ?? jSONObject4 = new JSONObject();
                                if (i11 != i9 || TextUtils.isEmpty(strOptString)) {
                                    str2 = str5;
                                    str = str6;
                                    jSONArray = jSONArray2;
                                    i7 = length;
                                    z3 = false;
                                    if (i11 == 2 && !TextUtils.isEmpty(strOptString)) {
                                        JSONObject jSONObject5 = new JSONObject();
                                        jSONObject5.put("type", 2);
                                        jSONObject5.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, H5DownLoadManager.getInstance().getH5ResAddress(strOptString) == null ? str2 : H5DownLoadManager.getInstance().getH5ResAddress(strOptString));
                                        jSONObject4.put(strOptString, jSONObject5);
                                        jSONArray3.put(jSONObject4);
                                    } else if (i11 == 3 && !TextUtils.isEmpty(strOptString)) {
                                        try {
                                            file = new File(strOptString);
                                        } catch (Throwable th) {
                                            p0.b(f24385a, th.getMessage());
                                        }
                                        if (file.exists() && file.isFile() && file.canRead()) {
                                            p0.a(f24385a, "getFileInfo Mraid file " + strOptString);
                                            str3 = "file:////" + strOptString;
                                        } else {
                                            str3 = str2;
                                        }
                                        JSONObject jSONObject6 = new JSONObject();
                                        jSONObject6.put("type", 3);
                                        jSONObject6.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str3);
                                        jSONObject4.put(strOptString, jSONObject6);
                                        jSONArray3.put(jSONObject4);
                                    } else if (i11 == 4 && !TextUtils.isEmpty(strOptString)) {
                                        JSONObject jSONObject7 = new JSONObject();
                                        jSONObject7.put("type", 4);
                                        jSONObject7.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, t0.a(strOptString) == null ? str2 : t0.a(strOptString));
                                        jSONObject4.put(strOptString, jSONObject7);
                                        jSONArray3.put(jSONObject4);
                                    }
                                } else {
                                    JSONObject jSONObject8 = new JSONObject();
                                    m mVarB = com.mbridge.msdk.foundation.db.m.a(g.a(c.m().d())).b(strOptString);
                                    if (mVarB != null) {
                                        jSONArray = jSONArray2;
                                        i7 = length;
                                        p0.a(f24385a, "VideoBean not null");
                                        jSONObject8.put("type", 1);
                                        jSONObject8.put("videoDataLength", mVarB.d());
                                        String strE = mVarB.e();
                                        str = str6;
                                        if (TextUtils.isEmpty(strE)) {
                                            p0.a(f24385a, "VideoPath null");
                                            jSONObject8.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str5);
                                            jSONObject8.put("path4Web", str5);
                                            str2 = str5;
                                        } else {
                                            str2 = str5;
                                            p0.a(f24385a, "VideoPath not null");
                                            jSONObject8.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, strE);
                                            jSONObject8.put("path4Web", strE);
                                        }
                                        if (mVarB.b() == 5) {
                                            jSONObject8.put("downloaded", 1);
                                            z3 = false;
                                        } else {
                                            z3 = false;
                                            jSONObject8.put("downloaded", 0);
                                        }
                                        jSONObject4.put(strOptString, jSONObject8);
                                        jSONArray3.put(jSONObject4);
                                    } else {
                                        str2 = str5;
                                        str = str6;
                                        jSONArray = jSONArray2;
                                        i7 = length;
                                        z3 = false;
                                        p0.a(f24385a, "VideoBean null");
                                    }
                                }
                                i10++;
                                jSONArray2 = jSONArray;
                                length = i7;
                                str6 = str;
                                str5 = str2;
                                i9 = 1;
                            }
                            jSONObject2.put("resource", jSONArray3);
                            f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str = str6;
                        r22 = str;
                        try {
                            jSONObject2.put(Module.ResponseKey.Code, 1);
                            jSONObject2.put(r22, th.getLocalizedMessage());
                            f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                        } catch (JSONException e10) {
                            p0.a(f24385a, e10.getMessage());
                            return;
                        }
                    }
                }
                r22 = 1;
            } catch (Throwable th3) {
                th = th3;
                r22 = str;
                jSONObject2.put(Module.ResponseKey.Code, 1);
                jSONObject2.put(r22, th.getLocalizedMessage());
                f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            }
        } catch (Throwable th4) {
            th = th4;
            r22 = PglCryptUtils.KEY_MESSAGE;
        }
        try {
            try {
                jSONObject2.put(Module.ResponseKey.Code, 1);
                str4 = PglCryptUtils.KEY_MESSAGE;
            } catch (JSONException e11) {
                e = e11;
                str4 = PglCryptUtils.KEY_MESSAGE;
            }
            try {
                jSONObject2.put(str4, "resource is null");
                f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                r22 = str4;
            } catch (JSONException e12) {
                e = e12;
                p0.a(f24385a, e.getMessage());
                r22 = str4;
            }
        } catch (Throwable th5) {
            th = th5;
            jSONObject2.put(Module.ResponseKey.Code, 1);
            jSONObject2.put(r22, th.getLocalizedMessage());
            f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        }
    }

    public static void a(WebView webView, String str, String str2) {
        f.a().a(webView, str, str2);
    }

    public static void a(WebView webView, String str, String str2, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sq", 1);
            jSONObject.put(TextureRenderKeys.KEY_IS_ACTION, str);
            if (!TextUtils.isEmpty(str2)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(str2, obj);
                jSONObject.put(MetricsSQLiteCacheKt.METRICS_PARAMS, jSONObject2);
            }
            if (TextUtils.isEmpty(str2) && obj != null) {
                jSONObject.put(MetricsSQLiteCacheKt.METRICS_PARAMS, obj);
            }
            f.a().a(webView, "thirdPartyCalled", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (JSONException e2) {
            p0.b(f24385a, e2.getMessage());
        }
    }

    public static void a(WebView webView) {
        p0.b(f24385a, "fireOnJSBridgeConnected");
        f.a().a(webView);
    }

    public static void a(Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Module.ResponseKey.Code, d.f26665b);
            f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            p0.a(f24385a, e2.getMessage());
        }
    }
}
