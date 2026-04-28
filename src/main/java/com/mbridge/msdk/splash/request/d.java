package com.mbridge.msdk.splash.request;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d extends com.mbridge.msdk.foundation.same.net.c<JSONObject> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f27847c = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f27848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f27849b;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f27850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f27851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f27852c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f27853d;

        /* JADX INFO: renamed from: com.mbridge.msdk.splash.request.d$a$a, reason: collision with other inner class name */
        public class RunnableC0273a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignUnit f27855a;

            public RunnableC0273a(CampaignUnit campaignUnit) {
                this.f27855a = campaignUnit;
            }

            @Override // java.lang.Runnable
            public void run() {
                CampaignUnit campaignUnit = this.f27855a;
                if (campaignUnit != null && campaignUnit.getAds() != null && this.f27855a.getAds().size() > 0) {
                    a aVar = a.this;
                    d.this.a(aVar.f27852c, this.f27855a);
                    d.this.saveRequestTime(this.f27855a.getAds().size());
                } else {
                    CampaignUnit campaignUnit2 = this.f27855a;
                    String msg = campaignUnit2 != null ? campaignUnit2.getMsg() : null;
                    if (TextUtils.isEmpty(msg)) {
                        msg = a.this.f27851b.optString("msg");
                    }
                    a aVar2 = a.this;
                    d.this.a(aVar2.f27853d, msg);
                }
            }
        }

        public a(String str, JSONObject jSONObject, List list, int i7) {
            this.f27850a = str;
            this.f27851b = jSONObject;
            this.f27852c = list;
            this.f27853d = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new RunnableC0273a("v5".equals(this.f27850a) ? com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(this.f27851b.optJSONObject("data"), d.this.f27849b) : com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(this.f27851b.optJSONObject("data"), d.this.f27849b)));
        }
    }

    private void b(List<g> list, JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt(NotificationCompat.CATEGORY_STATUS);
        if (1 != iOptInt) {
            a(iOptInt, jSONObject.optString("msg"));
            return;
        }
        calcRequestTime(System.currentTimeMillis());
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new a(jSONObject.optString("version"), jSONObject, list, iOptInt));
    }

    public abstract void a(int i7, String str);

    public abstract void a(List<Frame> list);

    public abstract void a(List<g> list, CampaignUnit campaignUnit);

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onError(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
        p0.b(f27847c, "errorCode = " + aVar.f25569a);
        a(aVar.f25569a, com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
    }

    @Override // com.mbridge.msdk.foundation.same.net.c
    public void onPreExecute() {
        super.onPreExecute();
    }

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onSuccess(com.mbridge.msdk.foundation.same.net.e<JSONObject> eVar) {
        com.mbridge.msdk.foundation.same.net.toolbox.a aVar;
        super.onSuccess(eVar);
        if (eVar == null || (aVar = eVar.f25567b) == null) {
            return;
        }
        int i7 = this.f27848a;
        if (i7 == 0) {
            b(aVar.f25590b, eVar.f25568c);
        } else if (i7 == 1) {
            a(aVar.f25590b, eVar.f25568c);
        }
    }

    public void a(String str) {
        this.f27849b = str;
    }

    private void a(List<g> list, JSONObject jSONObject) {
        CampaignUnit campaignUnit;
        int iOptInt = jSONObject.optInt(NotificationCompat.CATEGORY_STATUS);
        if (1 == iOptInt) {
            calcRequestTime(System.currentTimeMillis());
            if ("v5".equals(jSONObject.optString("version"))) {
                campaignUnit = com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(jSONObject.optJSONObject("data"), this.f27849b);
            } else {
                campaignUnit = com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(jSONObject.optJSONObject("data"), this.f27849b);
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
                a(iOptInt, msg);
                return;
            }
        }
        a(iOptInt, jSONObject.optString("msg"));
    }
}
