package com.mbridge.msdk.mbnative.service.net;

import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b extends c<JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f26584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26585b;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f26587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f26588c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f26589d;

        /* JADX INFO: renamed from: com.mbridge.msdk.mbnative.service.net.b$a$a, reason: collision with other inner class name */
        public class RunnableC0241a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignUnit f26591a;

            public RunnableC0241a(CampaignUnit campaignUnit) {
                this.f26591a = campaignUnit;
            }

            @Override // java.lang.Runnable
            public void run() {
                CampaignUnit campaignUnit = this.f26591a;
                if (campaignUnit == null || campaignUnit.getAds() == null || this.f26591a.getAds().size() <= 0) {
                    a aVar = a.this;
                    b.this.a(aVar.f26589d, aVar.f26587b.optString("msg"));
                } else {
                    a aVar2 = a.this;
                    b.this.a(aVar2.f26588c, this.f26591a);
                    b.this.saveRequestTime(this.f26591a.getAds().size());
                }
            }
        }

        public a(String str, JSONObject jSONObject, List list, int i7) {
            this.f26586a = str;
            this.f26587b = jSONObject;
            this.f26588c = list;
            this.f26589d = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new RunnableC0241a("v5".equals(this.f26586a) ? com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(this.f26587b.optJSONObject("data")) : com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(this.f26587b.optJSONObject("data"))));
        }
    }

    public abstract void a(int i7, String str);

    public void a(String str) {
        this.f26585b = str;
    }

    public abstract void a(List<Frame> list);

    public abstract void a(List<g> list, CampaignUnit campaignUnit);

    public String b() {
        return this.f26585b;
    }

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onError(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
        a(aVar.f25569a, com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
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
        int i7 = this.f26584a;
        if (i7 == 0) {
            b(aVar.f25590b, eVar.f25568c);
        } else if (i7 == 1) {
            a(aVar.f25590b, eVar.f25568c);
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

    public void a(int i7) {
        this.f26584a = i7;
    }

    public int a() {
        return this.f26584a;
    }

    private void a(List<g> list, JSONObject jSONObject) {
        CampaignUnit campaignUnit;
        int iOptInt = jSONObject.optInt(NotificationCompat.CATEGORY_STATUS);
        if (1 == iOptInt) {
            calcRequestTime(System.currentTimeMillis());
            if ("v5".equals(jSONObject.optString("version"))) {
                campaignUnit = com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(jSONObject.optJSONObject("data"));
            } else {
                campaignUnit = com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(jSONObject.optJSONObject("data"));
            }
            if (campaignUnit != null && campaignUnit.getListFrames() != null && campaignUnit.getListFrames().size() > 0) {
                a(campaignUnit.getListFrames());
                saveRequestTime(campaignUnit.getListFrames().size());
                return;
            } else {
                a(iOptInt, jSONObject.optString("msg"));
                return;
            }
        }
        a(iOptInt, jSONObject.optString("msg"));
    }
}
