package com.mbridge.msdk.video.signal.container;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.widget.FrameLayout;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.video.signal.b;
import com.mbridge.msdk.video.signal.d;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.video.signal.factory.a;
import com.mbridge.msdk.video.signal.g;
import com.mbridge.msdk.video.signal.i;
import com.mbridge.msdk.video.signal.impl.k;
import com.mbridge.msdk.video.signal.j;
import com.mbridge.msdk.videocommon.a;
import com.mbridge.msdk.videocommon.setting.c;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractJSContainer extends FrameLayout implements IJSFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f30245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Activity f30247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f30248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f30249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected c f30250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f30251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected com.mbridge.msdk.videocommon.entity.c f30252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected String f30253i;
    protected int j;
    protected boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected boolean f30254l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected int f30255m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected int f30256n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f30257o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected boolean f30258p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected IJSFactory f30259q;

    public AbstractJSContainer(Context context) {
        super(context);
        this.f30245a = 0;
        this.f30246b = 1;
        this.j = 2;
        this.k = false;
        this.f30254l = false;
        this.f30258p = false;
        this.f30259q = new a();
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private boolean i(int i7) {
        try {
        } catch (Throwable th) {
            p0.b("AbstractJSContainer", th.getMessage(), th);
        }
        if (i7 != 1) {
            if (i7 == 2) {
                this.f30247c.setRequestedOrientation(11);
            }
            return false;
        }
        this.f30247c.setRequestedOrientation(12);
        return true;
    }

    public void a(Object obj) {
        f.a().b(obj, h(this.f30245a));
    }

    public void b(Object obj, String str) {
        f.a().b(obj, Base64.encodeToString(str.getBytes(), 2));
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public b getActivityProxy() {
        return this.f30259q.getActivityProxy();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public i getIJSRewardVideoV1() {
        return this.f30259q.getIJSRewardVideoV1();
    }

    public String getInnerPlacementId() {
        c cVar;
        return (!TextUtils.isEmpty(this.f30249e) || (cVar = this.f30250f) == null || TextUtils.isEmpty(cVar.t())) ? this.f30249e : this.f30250f.t();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.c getJSBTModule() {
        return this.f30259q.getJSBTModule();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public d getJSCommon() {
        return this.f30259q.getJSCommon();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.f getJSContainerModule() {
        return this.f30259q.getJSContainerModule();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public g getJSNotifyProxy() {
        return this.f30259q.getJSNotifyProxy();
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public j getJSVideoModule() {
        return this.f30259q.getJSVideoModule();
    }

    public String getPlacementId() {
        return this.f30249e;
    }

    public String getUnitId() {
        return this.f30248d;
    }

    public String h(int i7) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Module.ResponseKey.Code, i7);
            String string = jSONObject.toString();
            if (!TextUtils.isEmpty(string)) {
                return Base64.encodeToString(string.getBytes(), 2);
            }
        } catch (Throwable unused) {
            p0.b("AbstractJSContainer", "code to string is error");
        }
        return "";
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        if (getJSCommon().a()) {
            getActivityProxy().a(configuration);
        }
    }

    public void onDestroy() {
        if (getJSCommon().a()) {
            getActivityProxy().b();
        }
    }

    public void onPause() {
        if (getJSCommon().a()) {
            getActivityProxy().g();
        }
        getActivityProxy().a(1);
    }

    public void onRestart() {
        if (getJSCommon().a()) {
            getActivityProxy().f();
        }
        getActivityProxy().a(4);
    }

    public void onResume() {
        if (com.mbridge.msdk.foundation.feedback.b.f25412f) {
            return;
        }
        if (getJSCommon().a()) {
            getActivityProxy().d();
        }
        getActivityProxy().a(0);
    }

    public void onStart() {
        if (getJSCommon().a()) {
            getActivityProxy().h();
        }
        getActivityProxy().a(2);
    }

    public void onStop() {
        if (getJSCommon().a()) {
            getActivityProxy().c();
        }
        getActivityProxy().a(3);
    }

    public void registerJsFactory(IJSFactory iJSFactory) {
        this.f30259q = iJSFactory;
    }

    public void setActivity(Activity activity) {
        this.f30247c = activity;
    }

    public void setBidCampaign(boolean z3) {
        this.f30254l = z3;
    }

    public void setBigOffer(boolean z3) {
        this.f30258p = z3;
    }

    public void setIV(boolean z3) {
        this.k = z3;
    }

    public void setIVRewardEnable(int i7, int i9, int i10) {
        this.f30255m = i7;
        this.f30256n = i9;
        this.f30257o = i10;
    }

    public void setMute(int i7) {
        this.j = i7;
    }

    public void setPlacementId(String str) {
        this.f30249e = str;
    }

    public void setReward(com.mbridge.msdk.videocommon.entity.c cVar) {
        this.f30252h = cVar;
    }

    public void setRewardId(String str) {
        this.f30253i = str;
    }

    public void setRewardUnitSetting(c cVar) {
        this.f30250f = cVar;
    }

    public void setUnitId(String str) {
        this.f30248d = str;
    }

    public void setUserId(String str) {
        this.f30251g = str;
    }

    public void a(Object obj, String str) {
        f.a().a(obj, Base64.encodeToString(str.getBytes(), 2));
    }

    public void b(String str) {
        p0.b("AbstractJSContainer", str);
        Activity activity = this.f30247c;
        if (activity != null) {
            activity.finish();
        }
    }

    public int a(CampaignEx campaignEx) {
        k kVarB = b(campaignEx);
        if (kVarB != null) {
            return kVarB.n();
        }
        return 0;
    }

    public void a(c cVar, CampaignEx campaignEx) {
        CampaignEx.c rewardTemplateMode;
        if (a(campaignEx) == 1) {
            return;
        }
        if (((campaignEx == null || (rewardTemplateMode = campaignEx.getRewardTemplateMode()) == null) ? false : i(rewardTemplateMode.b())) || cVar == null) {
            return;
        }
        i(this.f30250f.y());
    }

    public k b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return null;
        }
        a.C0301a c0301aA = com.mbridge.msdk.videocommon.a.a(this.k ? 287 : 94, campaignEx);
        if (c0301aA != null && c0301aA.c()) {
            WindVaneWebView windVaneWebViewB = c0301aA.b();
            if (windVaneWebViewB.getObject() instanceof k) {
                return (k) windVaneWebViewB.getObject();
            }
        }
        return null;
    }

    public AbstractJSContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30245a = 0;
        this.f30246b = 1;
        this.j = 2;
        this.k = false;
        this.f30254l = false;
        this.f30258p = false;
        this.f30259q = new com.mbridge.msdk.video.signal.factory.a();
    }
}
