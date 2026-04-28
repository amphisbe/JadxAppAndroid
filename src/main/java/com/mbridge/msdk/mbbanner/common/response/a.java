package com.mbridge.msdk.mbbanner.common.response;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends c<JSONObject> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f26300b = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26301a = "";

    /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.response.a$a, reason: collision with other inner class name */
    public class RunnableC0231a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f26302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ JSONObject f26303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f26304c;

        /* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.response.a$a$a, reason: collision with other inner class name */
        public class RunnableC0232a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ CampaignUnit f26306a;

            public RunnableC0232a(CampaignUnit campaignUnit) {
                this.f26306a = campaignUnit;
            }

            @Override // java.lang.Runnable
            public void run() {
                CampaignUnit campaignUnit = this.f26306a;
                if (campaignUnit != null && campaignUnit.getAds() != null && this.f26306a.getAds().size() > 0) {
                    a.this.a(this.f26306a);
                    if (!TextUtils.isEmpty(a.this.f26301a)) {
                        a.this.saveHbState(1);
                    }
                    a.this.saveRequestTime(this.f26306a.getAds().size());
                    return;
                }
                CampaignUnit campaignUnit2 = this.f26306a;
                String msg = campaignUnit2 != null ? campaignUnit2.getMsg() : null;
                if (TextUtils.isEmpty(msg)) {
                    msg = RunnableC0231a.this.f26303b.optString("msg");
                }
                RunnableC0231a runnableC0231a = RunnableC0231a.this;
                a.this.a(runnableC0231a.f26304c, msg);
            }
        }

        public RunnableC0231a(String str, JSONObject jSONObject, int i7) {
            this.f26302a = str;
            this.f26303b = jSONObject;
            this.f26304c = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new RunnableC0232a("v5".equals(this.f26302a) ? b.parseV5CampaignUnit(this.f26303b.optJSONObject("data"), a.this.f26301a) : b.parseCampaignUnit(this.f26303b.optJSONObject("data"), a.this.f26301a)));
        }
    }

    public abstract void a(int i7, String str);

    public abstract void a(CampaignUnit campaignUnit);

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onError(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
        p0.c(f26300b, "onFailed errorCode = " + aVar.f25569a);
        a(aVar.f25569a, com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
    }

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onSuccess(e<JSONObject> eVar) {
        super.onSuccess(eVar);
        a(eVar.f25567b.f25590b, eVar.f25568c);
    }

    public void a(String str) {
        this.f26301a = str;
    }

    private void a(List<g> list, JSONObject jSONObject) {
        p0.c(f26300b, "parseLoad content = " + jSONObject);
        int iOptInt = jSONObject.optInt(NotificationCompat.CATEGORY_STATUS);
        if (1 == iOptInt) {
            calcRequestTime(System.currentTimeMillis());
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new RunnableC0231a(jSONObject.optString("version"), jSONObject, iOptInt));
            return;
        }
        a(iOptInt, jSONObject.optString("msg"));
    }
}
