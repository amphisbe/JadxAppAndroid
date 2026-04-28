package K7;

import G7.d;
import G7.j;
import I7.f;
import I7.g;
import Q7.h;
import a.AbstractC0687a;
import android.app.UiModeManager;
import android.os.Build;
import android.webkit.WebView;
import com.bumptech.glide.e;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WeakReference f4735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f4736f;

    public a(String str, int i7) {
        this.f4731a = i7;
        switch (i7) {
            case 1:
                this.f4734d = System.nanoTime();
                this.f4733c = 1;
                this.f4732b = str;
                this.f4735e = new E7.a(null);
                break;
            default:
                this.f4734d = System.nanoTime();
                this.f4733c = 1;
                this.f4732b = str;
                this.f4735e = new E7.a(null);
                break;
        }
    }

    private void i() {
    }

    private void j() {
    }

    public void a(j jVar, d dVar) {
        b(jVar, dVar, null);
    }

    public void b(j jVar, d dVar, JSONObject jSONObject) {
        String str;
        String str2 = jVar.f3303h;
        JSONObject jSONObject2 = new JSONObject();
        L7.b.b(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        L7.b.b(jSONObject2, "adSessionType", dVar.f3270g);
        JSONObject jSONObject3 = new JSONObject();
        L7.b.b(jSONObject3, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        L7.b.b(jSONObject3, KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_OSAPIVERSION, Integer.toString(Build.VERSION.SDK_INT));
        L7.b.b(jSONObject3, "os", "Android");
        L7.b.b(jSONObject2, "deviceInfo", jSONObject3);
        UiModeManager uiModeManager = e.f16573a;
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
        L7.b.b(jSONObject2, "deviceCategory", str);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        L7.b.b(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        dVar.f3264a.getClass();
        L7.b.b(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, UnityAdsConstants.OpenMeasurement.OM_PARTNER_NAME);
        L7.b.b(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, "4.16.0");
        L7.b.b(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        L7.b.b(jSONObject5, "libraryVersion", "1.4.9-Unity3d");
        L7.b.b(jSONObject5, "appId", f.f4089b.f4090a.getApplicationContext().getPackageName());
        L7.b.b(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject5);
        String str3 = dVar.f3269f;
        if (str3 != null) {
            L7.b.b(jSONObject2, "contentUrl", str3);
        }
        String str4 = dVar.f3268e;
        if (str4 != null) {
            L7.b.b(jSONObject2, "customReferenceData", str4);
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = Collections.unmodifiableList(dVar.f3266c).iterator();
        if (it.hasNext()) {
            throw com.mbridge.msdk.video.bt.component.e.e(it);
        }
        g.f4091a.a(g(), "startSession", str2, jSONObject2, jSONObject6, jSONObject);
    }

    public void c(h hVar, Ba.d dVar) {
        d(hVar, dVar, null);
    }

    public void d(h hVar, Ba.d dVar, JSONObject jSONObject) {
        String str;
        String str2 = hVar.f6748h;
        JSONObject jSONObject2 = new JSONObject();
        V7.b.b(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        V7.b.b(jSONObject2, "adSessionType", (Q7.c) dVar.f597f);
        JSONObject jSONObject3 = new JSONObject();
        V7.b.b(jSONObject3, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        V7.b.b(jSONObject3, KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_OSAPIVERSION, Integer.toString(Build.VERSION.SDK_INT));
        V7.b.b(jSONObject3, "os", "Android");
        V7.b.b(jSONObject2, "deviceInfo", jSONObject3);
        UiModeManager uiModeManager = AbstractC0687a.f9041a;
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
        V7.b.b(jSONObject2, "deviceCategory", str);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        V7.b.b(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        ((N6.e) dVar.f592a).getClass();
        V7.b.b(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, BuildConfig.OMSDK_PARTNER_NAME);
        V7.b.b(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, BuildConfig.VERSION_NAME);
        V7.b.b(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        V7.b.b(jSONObject5, "libraryVersion", "1.5.3-Vungle");
        V7.b.b(jSONObject5, "appId", S7.f.f7322b.f7323a.getApplicationContext().getPackageName());
        V7.b.b(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject5);
        JSONObject jSONObject6 = new JSONObject();
        for (Q7.g gVar : Collections.unmodifiableList((ArrayList) dVar.f594c)) {
            V7.b.b(jSONObject6, gVar.f6738a, gVar.f6740c);
        }
        S7.g.f7324a.a(g(), "startSession", str2, jSONObject2, jSONObject6, jSONObject);
    }

    public final void e(Date date) {
        switch (this.f4731a) {
            case 0:
                if (date != null) {
                    JSONObject jSONObject = new JSONObject();
                    L7.b.b(jSONObject, CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(date.getTime()));
                    g.f4091a.a(g(), "setLastActivity", jSONObject);
                    break;
                }
                break;
            default:
                if (date != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    V7.b.b(jSONObject2, CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(date.getTime()));
                    S7.g.f7324a.a(g(), "setLastActivity", jSONObject2);
                    break;
                }
                break;
        }
    }

    public void f() {
        switch (this.f4731a) {
            case 0:
                ((E7.a) this.f4735e).clear();
                break;
            default:
                ((E7.a) this.f4735e).clear();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView g() {
        switch (this.f4731a) {
        }
        return (WebView) ((E7.a) this.f4735e).get();
    }

    public void h() {
        int i7 = this.f4731a;
    }
}
