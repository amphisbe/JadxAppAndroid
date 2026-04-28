package A7;

import Yb.l;
import android.app.UiModeManager;
import android.os.Build;
import android.webkit.WebView;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.MBConfiguration;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import n7.C4039a;
import org.json.JSONArray;
import org.json.JSONObject;
import v7.C4529a;
import v7.i;
import y7.g;
import y7.h;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f238a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C4529a f240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w7.b f241d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f243f = System.nanoTime();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f242e = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E7.a f239b = new E7.a(null);

    public a(String str) {
        this.f238a = str;
    }

    public final void a(String str, JSONObject jSONObject) {
        h.f39786a.a(f(), "publishMediaEvent", str, jSONObject, this.f238a);
    }

    public final void b(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        B7.b.b(jSONObject, CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(date.getTime()));
        h.f39786a.a(f(), "setLastActivity", jSONObject);
    }

    public void c(i iVar, D9.d dVar) {
        d(iVar, dVar, null);
    }

    public final void d(i iVar, D9.d dVar, JSONObject jSONObject) {
        String str;
        String str2 = iVar.f38341h;
        JSONObject jSONObject2 = new JSONObject();
        B7.b.b(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        B7.b.b(jSONObject2, "adSessionType", (v7.c) dVar.f1543h);
        JSONObject jSONObject3 = new JSONObject();
        B7.b.b(jSONObject3, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        B7.b.b(jSONObject3, KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_OSAPIVERSION, Integer.toString(Build.VERSION.SDK_INT));
        B7.b.b(jSONObject3, "os", "Android");
        B7.b.b(jSONObject2, "deviceInfo", jSONObject3);
        UiModeManager uiModeManager = l.f8712a;
        char c5 = 3;
        if (uiModeManager != null) {
            int currentModeType = uiModeManager.getCurrentModeType();
            if (currentModeType == 1) {
                c5 = 2;
            } else if (currentModeType == 4) {
                c5 = 1;
            }
        }
        if (c5 == 1) {
            str = "ctv";
        } else if (c5 == 2) {
            str = "mobile";
        } else {
            if (c5 != 3) {
                throw null;
            }
            str = "other";
        }
        B7.b.b(jSONObject2, "deviceCategory", str);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        B7.b.b(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        ((C4039a) dVar.f1536a).getClass();
        B7.b.b(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, "Mintegral");
        B7.b.b(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, MBConfiguration.SDK_VERSION);
        B7.b.b(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        B7.b.b(jSONObject5, "libraryVersion", "1.4.13-Mmadbridge");
        B7.b.b(jSONObject5, "appId", g.f39784b.f39785a.getApplicationContext().getPackageName());
        B7.b.b(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject5);
        String str3 = (String) dVar.f1542g;
        if (str3 != null) {
            B7.b.b(jSONObject2, "contentUrl", str3);
        }
        String str4 = (String) dVar.f1541f;
        if (str4 != null) {
            B7.b.b(jSONObject2, "customReferenceData", str4);
        }
        JSONObject jSONObject6 = new JSONObject();
        for (v7.h hVar : Collections.unmodifiableList((ArrayList) dVar.f1537b)) {
            B7.b.b(jSONObject6, hVar.f38331a, hVar.f38333c);
        }
        h.f39786a.a(f(), "startSession", str2, jSONObject2, jSONObject6, jSONObject);
    }

    public void e() {
        this.f239b.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView f() {
        return (WebView) this.f239b.get();
    }

    public void g() {
    }
}
