package com.mbridge.msdk.reward.request;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends com.mbridge.msdk.foundation.same.net.c<JSONObject> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f27416d = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f27418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.report.metrics.c f27419c;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f27420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f27421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f27422c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f27423d;

        /* JADX INFO: renamed from: com.mbridge.msdk.reward.request.c$a$a, reason: collision with other inner class name */
        public class RunnableC0264a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignUnit f27425a;

            public RunnableC0264a(CampaignUnit campaignUnit) {
                this.f27425a = campaignUnit;
            }

            @Override // java.lang.Runnable
            public void run() {
                CampaignUnit campaignUnit = this.f27425a;
                if (campaignUnit != null && campaignUnit.getAds() != null && this.f27425a.getAds().size() > 0) {
                    this.f27425a.setMetricsData(c.this.f27419c);
                    a aVar = a.this;
                    c.this.a(aVar.f27422c, this.f27425a);
                    c.this.saveRequestTime(this.f27425a.getAds().size());
                    return;
                }
                CampaignUnit campaignUnit2 = this.f27425a;
                String msg = campaignUnit2 != null ? campaignUnit2.getMsg() : null;
                if (TextUtils.isEmpty(msg)) {
                    msg = a.this.f27421b.optString("msg");
                }
                a aVar2 = a.this;
                c cVar = c.this;
                cVar.a(aVar2.f27423d, msg, cVar.f27419c);
            }
        }

        public a(String str, JSONObject jSONObject, List list, int i7) {
            this.f27420a = str;
            this.f27421b = jSONObject;
            this.f27422c = list;
            this.f27423d = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new RunnableC0264a("v5".equals(this.f27420a) ? com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(this.f27421b.optJSONObject("data"), c.this.f27418b) : com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(this.f27421b.optJSONObject("data"), c.this.f27418b)));
        }
    }

    public abstract void a(int i7, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar);

    public abstract void a(List<Frame> list);

    public abstract void a(List<g> list, CampaignUnit campaignUnit);

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onError(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
        p0.b(f27416d, "errorCode = " + aVar.f25569a);
        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(aVar.f25569a, com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
        bVar.a("campaign_request_error", aVar);
        bVar.a(aVar.f25570b);
        this.f27419c.a(bVar);
        a(aVar.f25569a, com.mbridge.msdk.foundation.same.net.utils.a.a(aVar), this.f27419c);
    }

    @Override // com.mbridge.msdk.foundation.same.net.c
    public void onPreExecute() {
        super.onPreExecute();
    }

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onSuccess(e<JSONObject> eVar) {
        com.mbridge.msdk.foundation.same.net.toolbox.a aVar;
        super.onSuccess(eVar);
        if (eVar == null || (aVar = eVar.f25567b) == null) {
            return;
        }
        int i7 = this.f27417a;
        if (i7 == 0) {
            b(aVar.f25590b, eVar.f25568c);
        } else if (i7 == 1) {
            a(aVar.f25590b, eVar.f25568c);
        }
    }

    private void b(List<g> list, JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt(NotificationCompat.CATEGORY_STATUS);
        if (1 != iOptInt) {
            a(list, jSONObject, iOptInt, this.f27419c);
            return;
        }
        calcRequestTime(System.currentTimeMillis());
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new a(jSONObject.optString("version"), jSONObject, list, iOptInt));
    }

    public void a(String str) {
        this.f27418b = str;
    }

    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        this.f27419c = cVar;
    }

    private void a(List<g> list, JSONObject jSONObject) {
        CampaignUnit campaignUnit;
        int iOptInt = jSONObject.optInt(NotificationCompat.CATEGORY_STATUS);
        if (1 == iOptInt) {
            calcRequestTime(System.currentTimeMillis());
            if ("v5".equals(jSONObject.optString("version"))) {
                campaignUnit = com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(jSONObject.optJSONObject("data"), this.f27418b);
            } else {
                campaignUnit = com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(jSONObject.optJSONObject("data"), this.f27418b);
            }
            if (campaignUnit != null && campaignUnit.getListFrames() != null && campaignUnit.getListFrames().size() > 0) {
                List<Frame> listFrames = campaignUnit.getListFrames();
                a(listFrames);
                saveRequestTime(listFrames.size());
                return;
            } else {
                String msg = campaignUnit != null ? campaignUnit.getMsg() : null;
                if (TextUtils.isEmpty(msg)) {
                    msg = jSONObject.optString("msg");
                }
                a(iOptInt, msg, this.f27419c);
                return;
            }
        }
        a(list, jSONObject, iOptInt, this.f27419c);
    }

    private void a(List<g> list, JSONObject jSONObject, int i7, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        com.mbridge.msdk.foundation.error.b bVarA;
        String strB = "";
        if (list != null && list.size() > 0) {
            for (g gVar : list) {
                if (gVar != null) {
                    String strA = gVar.a();
                    if (!TextUtils.isEmpty(strA) && strA.equals("data_res_type")) {
                        strB = gVar.b();
                    }
                }
            }
        }
        String strG = "errorCode: 3507 errorMessage: data load failed, errorMsg is " + jSONObject.optString("msg");
        if (!TextUtils.isEmpty(strB) && strB.equals("1")) {
            com.mbridge.msdk.foundation.error.b bVarA2 = com.mbridge.msdk.foundation.error.a.a(880018, strG);
            if (cVar != null) {
                cVar.a(bVarA2);
                cVar.c(true);
                if (TextUtils.isEmpty(strG)) {
                    strG = bVarA2.g();
                }
            }
            a(i7, strG, cVar);
            return;
        }
        if (i7 == -1) {
            bVarA = com.mbridge.msdk.foundation.error.a.a(880017, strG);
        } else {
            bVarA = com.mbridge.msdk.foundation.error.a.a(880003, strG);
        }
        if (cVar != null) {
            cVar.a(bVarA);
            cVar.c(false);
            if (TextUtils.isEmpty(strG)) {
                strG = bVarA.g();
            }
        }
        a(i7, strG, cVar);
    }
}
