package com.mbridge.msdk.splash.signal;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f27891a = "SplashSignalUtils";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f27892b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f27893c = 1;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CampaignEx f27894a;

        public a(CampaignEx campaignEx) {
            this.f27894a = campaignEx;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                j jVarA = j.a(g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                if (jVarA != null) {
                    if (jVarA.a(this.f27894a.getId())) {
                        jVarA.b(this.f27894a.getId());
                    } else {
                        com.mbridge.msdk.foundation.entity.g gVar = new com.mbridge.msdk.foundation.entity.g();
                        gVar.a(this.f27894a.getId());
                        gVar.b(this.f27894a.getFca());
                        gVar.c(this.f27894a.getFcb());
                        gVar.a(0);
                        gVar.d(1);
                        gVar.a(System.currentTimeMillis());
                        jVarA.b(gVar);
                    }
                }
                c.b(this.f27894a.getCampaignUnitId(), this.f27894a);
            } catch (Throwable th) {
                p0.b(c.f27891a, th.getMessage(), th);
            }
        }
    }

    public static void b(Object obj, JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                a(obj, "data is empty");
                return;
            }
            CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObjectOptJSONObject);
            if (campaignWithBackData == null) {
                a(obj, "data camapign is empty");
            } else {
                a(campaignWithBackData);
                b(obj, "");
            }
        } catch (Throwable th) {
            a(obj, th.getMessage());
        }
    }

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
                p0.a(f27891a, e2.getMessage());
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
                                if (i11 == i9 && !TextUtils.isEmpty(strOptString)) {
                                    JSONObject jSONObject5 = new JSONObject();
                                    m mVarB = com.mbridge.msdk.foundation.db.m.a(g.a(com.mbridge.msdk.foundation.controller.c.m().d())).b(strOptString);
                                    if (mVarB != null) {
                                        jSONArray = jSONArray2;
                                        i7 = length;
                                        p0.a(f27891a, "VideoBean not null");
                                        jSONObject5.put("type", 1);
                                        jSONObject5.put("videoDataLength", mVarB.d());
                                        String strE = mVarB.e();
                                        str = str6;
                                        if (TextUtils.isEmpty(strE)) {
                                            p0.a(f27891a, "VideoPath null");
                                            jSONObject5.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str5);
                                            jSONObject5.put("path4Web", str5);
                                            str2 = str5;
                                        } else {
                                            str2 = str5;
                                            p0.a(f27891a, "VideoPath not null");
                                            jSONObject5.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, strE);
                                            jSONObject5.put("path4Web", strE);
                                        }
                                        if (mVarB.b() == 5) {
                                            jSONObject5.put("downloaded", 1);
                                            z3 = false;
                                        } else {
                                            z3 = false;
                                            jSONObject5.put("downloaded", 0);
                                        }
                                        jSONObject4.put(strOptString, jSONObject5);
                                        jSONArray3.put(jSONObject4);
                                    } else {
                                        str2 = str5;
                                        str = str6;
                                        jSONArray = jSONArray2;
                                        i7 = length;
                                        z3 = false;
                                        p0.a(f27891a, "VideoBean null");
                                    }
                                } else {
                                    str2 = str5;
                                    str = str6;
                                    jSONArray = jSONArray2;
                                    i7 = length;
                                    z3 = false;
                                    if (i11 == 2 && !TextUtils.isEmpty(strOptString)) {
                                        JSONObject jSONObject6 = new JSONObject();
                                        jSONObject6.put("type", 2);
                                        jSONObject6.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, H5DownLoadManager.getInstance().getH5ResAddress(strOptString) == null ? str2 : H5DownLoadManager.getInstance().getH5ResAddress(strOptString));
                                        jSONObject4.put(strOptString, jSONObject6);
                                        jSONArray3.put(jSONObject4);
                                    } else if (i11 == 3 && !TextUtils.isEmpty(strOptString)) {
                                        try {
                                            file = new File(strOptString);
                                        } catch (Throwable th) {
                                            if (MBridgeConstans.DEBUG) {
                                                th.printStackTrace();
                                            }
                                        }
                                        if (file.exists() && file.isFile() && file.canRead()) {
                                            p0.a(f27891a, "getFileInfo Mraid file " + strOptString);
                                            str3 = "file:////" + strOptString;
                                        } else {
                                            str3 = str2;
                                        }
                                        JSONObject jSONObject7 = new JSONObject();
                                        jSONObject7.put("type", 3);
                                        jSONObject7.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str3);
                                        jSONObject4.put(strOptString, jSONObject7);
                                        jSONArray3.put(jSONObject4);
                                    } else if (i11 == 4 && !TextUtils.isEmpty(strOptString)) {
                                        JSONObject jSONObject8 = new JSONObject();
                                        jSONObject8.put("type", 4);
                                        jSONObject8.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, t0.a(strOptString) == null ? str2 : t0.a(strOptString));
                                        jSONObject4.put(strOptString, jSONObject8);
                                        jSONArray3.put(jSONObject4);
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
                            p0.a(f27891a, e10.getMessage());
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
                p0.a(f27891a, e.getMessage());
                r22 = str4;
            }
        } catch (Throwable th5) {
            th = th5;
            jSONObject2.put(Module.ResponseKey.Code, 1);
            jSONObject2.put(r22, th.getLocalizedMessage());
            f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        }
    }

    public static void b(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Module.ResponseKey.Code, f27892b);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str);
            jSONObject.put("data", jSONObject2);
            f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            a(obj, e2.getMessage());
            p0.a(f27891a, e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, CampaignEx campaignEx) {
        if (com.mbridge.msdk.foundation.same.buffer.b.f25514m == null || TextUtils.isEmpty(campaignEx.getId())) {
            return;
        }
        com.mbridge.msdk.foundation.same.buffer.b.a(str, campaignEx, "splash");
    }

    public static String a(int i7) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Module.ResponseKey.Code, i7);
            String string = jSONObject.toString();
            if (!TextUtils.isEmpty(string)) {
                return Base64.encodeToString(string.getBytes(), 2);
            }
        } catch (Throwable unused) {
            p0.b(f27891a, "code to string is error");
        }
        return "";
    }

    public static void a(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Module.ResponseKey.Code, f27893c);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            jSONObject.put("data", new JSONObject());
            f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            p0.a(f27891a, e2.getMessage());
        }
    }

    public static void a(CampaignEx campaignEx) {
        new Thread(new a(campaignEx)).start();
    }

    public static void a(WebView webView, String str, String str2) {
        f.a().a(webView, str, str2);
    }

    public static void a(WebView webView) {
        p0.b(f27891a, "fireOnSignalCommunication");
        f.a().a(webView);
    }
}
