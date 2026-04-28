package com.mbridge.msdk.mbbanner.common.communication;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.applovin.impl.N;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.t;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.mbsignalcommon.communication.c;
import com.mbridge.msdk.mbsignalcommon.communication.d;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.l;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class b extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakReference<Context> f26185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<CampaignEx> f26186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f26187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f26188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f26189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.mbbanner.common.listener.a f26190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BannerExpandDialog f26191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f26192i = false;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f26193a;

        public a(ArrayList arrayList) {
            this.f26193a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                j jVarA = j.a(g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                Iterator it = this.f26193a.iterator();
                while (it.hasNext()) {
                    jVarA.b((String) it.next());
                }
            } catch (Exception e2) {
                p0.b("BannerSignalCommunicationImpl", e2.getMessage());
            }
        }
    }

    public b(Context context, String str, String str2) {
        this.f26187d = str;
        this.f26188e = str2;
        this.f26185b = new WeakReference<>(context);
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.a aVar) {
        if (aVar != null) {
            this.f26190g = aVar;
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.b
    public void click(Object obj, String str) {
        p0.b("BannerSignalCommunicationImpl", CampaignEx.JSON_NATIVE_VIDEO_CLICK);
        try {
            List<CampaignEx> list = this.f26186c;
            if (list == null) {
                return;
            }
            CampaignEx campaignEx = list.size() > 0 ? this.f26186c.get(0) : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObjectCampaignToJsonObject = CampaignEx.campaignToJsonObject(campaignEx);
                JSONObject jSONObject = new JSONObject(str).getJSONObject("pt");
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectCampaignToJsonObject.put(next, jSONObject.getString(next));
                }
                CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObjectCampaignToJsonObject);
                String strOptString = jSONObjectCampaignToJsonObject.optString("unitId");
                if (!TextUtils.isEmpty(strOptString)) {
                    campaignWithBackData.setCampaignUnitId(strOptString);
                }
                campaignEx = campaignWithBackData;
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            com.mbridge.msdk.mbbanner.common.listener.a aVar = this.f26190g;
            if (aVar != null) {
                aVar.a(campaignEx);
            }
        } catch (Throwable th) {
            p0.b("BannerSignalCommunicationImpl", CampaignEx.JSON_NATIVE_VIDEO_CLICK, th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public void close() {
        p0.b("BannerSignalCommunicationImpl", "close");
        try {
            com.mbridge.msdk.mbbanner.common.listener.a aVar = this.f26190g;
            if (aVar != null) {
                aVar.close();
            }
        } catch (Throwable th) {
            p0.b("BannerSignalCommunicationImpl", "close", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.b
    public void d(Object obj, String str) {
        N.C("sendImpressions:", str, "BannerSignalCommunicationImpl");
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                String string = jSONArray.getString(i7);
                for (CampaignEx campaignEx : this.f26186c) {
                    if (campaignEx.getId().equals(string)) {
                        com.mbridge.msdk.foundation.same.buffer.b.a(this.f26188e, campaignEx, "banner");
                        arrayList.add(string);
                    }
                }
            }
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new a(arrayList));
        } catch (Throwable th) {
            p0.b("BannerSignalCommunicationImpl", "sendImpressions", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public void expand(String str, boolean z3) {
        Context context;
        String bannerUrl;
        try {
            String str2 = "";
            if (getMraidCampaign() != null) {
                if (TextUtils.isEmpty(getMraidCampaign().getBannerHtml())) {
                    bannerUrl = getMraidCampaign().getBannerUrl();
                } else {
                    bannerUrl = "file:////" + getMraidCampaign().getBannerHtml();
                }
                str2 = bannerUrl;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(str)) {
                str2 = str;
            }
            bundle.putString("url", str2);
            bundle.putBoolean("shouldUseCustomClose", z3);
            WeakReference<Context> weakReference = this.f26185b;
            if (weakReference != null && (context = weakReference.get()) != null) {
                BannerExpandDialog bannerExpandDialog = this.f26191h;
                if (bannerExpandDialog != null && bannerExpandDialog.isShowing()) {
                    return;
                }
                BannerExpandDialog bannerExpandDialog2 = new BannerExpandDialog(context, bundle, this.f26190g);
                this.f26191h = bannerExpandDialog2;
                bannerExpandDialog2.setCampaignList(this.f26188e, this.f26186c);
                this.f26191h.show();
            }
            com.mbridge.msdk.mbbanner.common.listener.a aVar = this.f26190g;
            if (aVar != null) {
                aVar.a(true);
            }
            com.mbridge.msdk.mbbanner.common.report.a.a(this.f26188e, getMraidCampaign(), str);
        } catch (Throwable th) {
            p0.b("BannerSignalCommunicationImpl", "expand", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.b
    public void getFileInfo(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            d.a(obj, "params is empty");
            return;
        }
        try {
            a(obj, new JSONObject(str));
        } catch (Throwable th) {
            p0.a("BannerSignalCommunicationImpl", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public CampaignEx getMraidCampaign() {
        List<CampaignEx> list = this.f26186c;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.f26186c.get(0);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.b
    public void init(Object obj, String str) {
        p0.b("BannerSignalCommunicationImpl", "BANNER INIT INVOKE");
        try {
            JSONObject jSONObject = new JSONObject();
            t tVar = new t(com.mbridge.msdk.foundation.controller.c.m().d());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("dev_close_state", this.f26189f);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put("device", tVar.a());
            jSONObject.put("campaignList", CampaignEx.parseCamplistToJson(this.f26186c));
            l lVarE = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), this.f26188e);
            if (lVarE == null) {
                lVarE = l.i(this.f26188e);
            }
            if (!TextUtils.isEmpty(this.f26187d)) {
                lVarE.d(this.f26187d);
            }
            jSONObject.put("unitSetting", lVarE.M());
            String strE = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b());
            if (!TextUtils.isEmpty(strE)) {
                jSONObject.put("appSetting", new JSONObject(strE));
            }
            jSONObject.put("sdk_info", com.mbridge.msdk.mbsignalcommon.base.d.f26604a);
            p0.b("BannerSignalCommunicationImpl", "init" + jSONObject.toString());
            f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            p0.b("BannerSignalCommunicationImpl", "init", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public void open(String str) {
        p0.b("BannerSignalCommunicationImpl", MRAIDPresenter.OPEN);
        try {
            p0.b("BannerSignalCommunicationImpl", str);
            if (this.f26186c.size() > 1) {
                com.mbridge.msdk.foundation.controller.c.m().d().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                str = null;
            }
            com.mbridge.msdk.mbbanner.common.listener.a aVar = this.f26190g;
            if (aVar != null) {
                aVar.a(true, str);
            }
        } catch (Throwable th) {
            p0.b("BannerSignalCommunicationImpl", MRAIDPresenter.OPEN, th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.b
    public void readyStatus(Object obj, String str) {
        if (obj != null) {
            try {
                int iOptInt = new JSONObject(str).optInt("isReady", 1);
                f.a().b(obj, d.a(0));
                com.mbridge.msdk.mbbanner.common.listener.a aVar = this.f26190g;
                if (aVar != null) {
                    aVar.readyStatus(iOptInt);
                }
            } catch (Throwable th) {
                p0.b("BannerSignalCommunicationImpl", "readyStatus", th);
            }
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.b
    public void reportUrls(Object obj, String str) {
        p0.a("BannerSignalCommunicationImpl", "reportUrls:" + str);
        if (TextUtils.isEmpty(str)) {
            d.a(obj, "params is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i7);
                int iOptInt = jSONObject.optInt("type");
                String strA = u0.a(jSONObject.optString("url"), "&tun=", l0.y() + "");
                int iOptInt2 = jSONObject.optInt("report");
                if (iOptInt2 == 0) {
                    Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                    List<CampaignEx> list = this.f26186c;
                    com.mbridge.msdk.click.a.a(contextD, list != null ? list.get(0) : null, "", strA, false, iOptInt != 0);
                } else {
                    Context contextD2 = com.mbridge.msdk.foundation.controller.c.m().d();
                    List<CampaignEx> list2 = this.f26186c;
                    com.mbridge.msdk.click.a.a(contextD2, list2 != null ? list2.get(0) : null, "", strA, false, iOptInt != 0, iOptInt2);
                }
            }
            f.a().b(obj, d.a(0));
        } catch (Throwable th) {
            p0.b("BannerSignalCommunicationImpl", "reportUrls", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.b
    public void toggleCloseBtn(Object obj, String str) {
        p0.b("BannerSignalCommunicationImpl", "toggleCloseBtn");
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("state");
            com.mbridge.msdk.mbbanner.common.listener.a aVar = this.f26190g;
            if (aVar != null) {
                aVar.toggleCloseBtn(iOptInt);
            }
        } catch (Throwable th) {
            p0.b("BannerSignalCommunicationImpl", "toggleCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.b
    public void triggerCloseBtn(Object obj, String str) {
        p0.b("BannerSignalCommunicationImpl", "triggerCloseBtn");
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String strOptString = new JSONObject(str).optString("state");
            com.mbridge.msdk.mbbanner.common.listener.a aVar = this.f26190g;
            if (aVar != null) {
                aVar.triggerCloseBtn(strOptString);
            }
            f.a().b(obj, d.a(0));
        } catch (Throwable th) {
            p0.b("BannerSignalCommunicationImpl", "triggerCloseBtn", th);
            f.a().b(obj, d.a(-1));
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public void unload() {
        close();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.b
    public void useCustomClose(boolean z3) {
        int i7 = z3 ? 2 : 1;
        try {
            com.mbridge.msdk.mbbanner.common.listener.a aVar = this.f26190g;
            if (aVar != null) {
                aVar.toggleCloseBtn(i7);
            }
        } catch (Throwable th) {
            p0.b("BannerSignalCommunicationImpl", "useCustomClose", th);
        }
    }

    public void a(List<CampaignEx> list) {
        this.f26186c = list;
    }

    public void a(int i7) {
        this.f26189f = i7;
    }

    public void a() {
        if (this.f26190g != null) {
            this.f26190g = null;
        }
        if (this.f26191h != null) {
            this.f26191h = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [org.json.JSONObject] */
    public static void a(Object obj, JSONObject jSONObject) {
        ?? r32;
        String str;
        String str2;
        String str3;
        int i7;
        boolean z3;
        String str4;
        File file;
        String str5;
        ?? jSONObject2 = new JSONObject();
        String str6 = PglCryptUtils.KEY_MESSAGE;
        String str7 = Module.ResponseKey.Code;
        int i9 = 1;
        if (jSONObject == null) {
            try {
                jSONObject2.put(Module.ResponseKey.Code, 1);
                jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "params is null");
                f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                return;
            } catch (JSONException e2) {
                p0.a("BannerSignalCommunicationImpl", e2.getMessage());
                return;
            }
        }
        try {
            jSONObject2.put(Module.ResponseKey.Code, 0);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "");
            JSONArray jSONArray = jSONObject.getJSONArray("resource");
            if (jSONArray != null) {
                try {
                    if (jSONArray.length() > 0) {
                        ?? jSONArray2 = new JSONArray();
                        int length = jSONArray.length();
                        int i10 = 0;
                        while (i10 < length) {
                            JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                            String strOptString = jSONObject3.optString("ref", "");
                            int i11 = jSONObject3.getInt("type");
                            ?? jSONObject4 = new JSONObject();
                            JSONArray jSONArray3 = jSONArray;
                            if (i11 == i9 && !TextUtils.isEmpty(strOptString)) {
                                JSONObject jSONObject5 = new JSONObject();
                                m mVarB = com.mbridge.msdk.foundation.db.m.a(g.a(com.mbridge.msdk.foundation.controller.c.m().d())).b(strOptString);
                                if (mVarB != null) {
                                    i7 = length;
                                    p0.a("BannerSignalCommunicationImpl", "VideoBean not null");
                                    jSONObject5.put("type", 1);
                                    str2 = str6;
                                    try {
                                        jSONObject5.put("videoDataLength", mVarB.d());
                                        String strE = mVarB.e();
                                        str3 = str7;
                                        if (TextUtils.isEmpty(strE)) {
                                            try {
                                                p0.a("BannerSignalCommunicationImpl", "VideoPath null");
                                                jSONObject5.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "");
                                                jSONObject5.put("path4Web", "");
                                            } catch (Throwable th) {
                                                th = th;
                                                r32 = str2;
                                                str = str3;
                                                jSONObject2.put(str, 1);
                                                jSONObject2.put(r32, th.getLocalizedMessage());
                                                f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                                            }
                                        } else {
                                            p0.a("BannerSignalCommunicationImpl", "VideoPath not null");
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
                                        jSONArray2.put(jSONObject4);
                                    } catch (Throwable th2) {
                                        th = th2;
                                        str3 = str7;
                                        r32 = str2;
                                        str = str3;
                                        jSONObject2.put(str, 1);
                                        jSONObject2.put(r32, th.getLocalizedMessage());
                                        f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                                    }
                                } else {
                                    str2 = str6;
                                    str3 = str7;
                                    i7 = length;
                                    z3 = false;
                                    p0.a("BannerSignalCommunicationImpl", "VideoBean null");
                                }
                            } else {
                                str2 = str6;
                                str3 = str7;
                                i7 = length;
                                z3 = false;
                                if (i11 == 2 && !TextUtils.isEmpty(strOptString)) {
                                    JSONObject jSONObject6 = new JSONObject();
                                    jSONObject6.put("type", 2);
                                    jSONObject6.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, H5DownLoadManager.getInstance().getResAddress(strOptString) == null ? "" : H5DownLoadManager.getInstance().getH5ResAddress(strOptString));
                                    jSONObject4.put(strOptString, jSONObject6);
                                    jSONArray2.put(jSONObject4);
                                } else if (i11 == 3 && !TextUtils.isEmpty(strOptString)) {
                                    try {
                                        file = new File(strOptString);
                                    } catch (Throwable th3) {
                                        if (MBridgeConstans.DEBUG) {
                                            th3.printStackTrace();
                                        }
                                    }
                                    if (file.exists() && file.isFile() && file.canRead()) {
                                        p0.a("BannerSignalCommunicationImpl", "getFileInfo Mraid file " + strOptString);
                                        str4 = "file:////" + strOptString;
                                    } else {
                                        str4 = "";
                                    }
                                    JSONObject jSONObject7 = new JSONObject();
                                    jSONObject7.put("type", 3);
                                    jSONObject7.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str4);
                                    jSONObject4.put(strOptString, jSONObject7);
                                    jSONArray2.put(jSONObject4);
                                } else if (i11 == 4 && !TextUtils.isEmpty(strOptString)) {
                                    JSONObject jSONObject8 = new JSONObject();
                                    jSONObject8.put("type", 4);
                                    jSONObject8.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, t0.a(strOptString) == null ? "" : t0.a(strOptString));
                                    jSONObject4.put(strOptString, jSONObject8);
                                    jSONArray2.put(jSONObject4);
                                }
                            }
                            i10++;
                            jSONArray = jSONArray3;
                            length = i7;
                            str6 = str2;
                            str7 = str3;
                            i9 = 1;
                        }
                        str2 = str6;
                        str3 = str7;
                        jSONObject2.put("resource", jSONArray2);
                        f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                        return;
                    }
                    str = Module.ResponseKey.Code;
                    r32 = 1;
                    try {
                        try {
                            jSONObject2.put(str, 1);
                            str5 = PglCryptUtils.KEY_MESSAGE;
                        } catch (JSONException e10) {
                            e = e10;
                            str5 = PglCryptUtils.KEY_MESSAGE;
                        } catch (Throwable th4) {
                            th = th4;
                            r32 = PglCryptUtils.KEY_MESSAGE;
                        }
                        try {
                            jSONObject2.put(str5, "resource is null");
                            f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                            r32 = str5;
                        } catch (JSONException e11) {
                            e = e11;
                            p0.a("BannerSignalCommunicationImpl", e.getMessage());
                            r32 = str5;
                        }
                        return;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    str2 = str6;
                }
            } else {
                str = Module.ResponseKey.Code;
                r32 = 1;
                jSONObject2.put(str, 1);
                str5 = PglCryptUtils.KEY_MESSAGE;
                jSONObject2.put(str5, "resource is null");
                f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                r32 = str5;
                return;
            }
        } catch (Throwable th7) {
            th = th7;
            r32 = PglCryptUtils.KEY_MESSAGE;
            str = Module.ResponseKey.Code;
        }
        try {
            jSONObject2.put(str, 1);
            jSONObject2.put(r32, th.getLocalizedMessage());
            f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (JSONException e12) {
            p0.a("BannerSignalCommunicationImpl", e12.getMessage());
        }
    }
}
