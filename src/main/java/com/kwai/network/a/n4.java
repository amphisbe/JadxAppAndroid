package com.kwai.network.a;

import android.os.SystemClock;
import com.kwai.network.feature.reward.kwai.KwaiRewardFragment;
import com.kwai.network.framework.adCommon.view.DefaultEmptyView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.jvm.internal.Intrinsics;
import m8.InterfaceC3925a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class n4 extends o4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public tl f22787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f22788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f22789e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(KwaiRewardFragment view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.kwai.network.a.op, com.kwai.network.a.pp
    public void a() {
        this.f22788d = SystemClock.elapsedRealtime();
    }

    @Override // com.kwai.network.a.op, com.kwai.network.a.pp
    public void c() {
        a5.f21715a.b(g(), "onPause");
        tl tlVar = this.f22787c;
        if (tlVar != null) {
            tlVar.c();
        }
        if (this.f22788d > 0) {
            this.f22789e = (SystemClock.elapsedRealtime() - this.f22788d) + this.f22789e;
            this.f22788d = 0L;
        }
    }

    @Override // com.kwai.network.a.op, com.kwai.network.a.pp
    public void d() {
        a5.f21715a.b(g(), "onResume");
        tl tlVar = this.f22787c;
        if (tlVar != null) {
            tlVar.b();
        }
        if (this.f22788d <= 0) {
            this.f22788d = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.kwai.network.a.op, com.kwai.network.a.pp
    public void f() {
        InterfaceC3925a interfaceC3925aF;
        a5.f21715a.b(g(), "onDestroy");
        tl tlVar = this.f22787c;
        if (tlVar != null) {
            tlVar.a();
        }
        q4 q4Var = (q4) this.f22958a;
        if (q4Var != null && (interfaceC3925aF = q4Var.f()) != null) {
            interfaceC3925aF.onAdClose();
        }
        super.f();
    }

    @Override // com.kwai.network.a.o4
    public String g() {
        q4 q4Var = (q4) this.f22958a;
        if (q4Var != null) {
            return q4Var.d();
        }
        return null;
    }

    @Override // com.kwai.network.a.o4
    public void a(int i7, String message) {
        InterfaceC3925a interfaceC3925aF;
        Intrinsics.checkNotNullParameter(message, "message");
        p4 p4Var = (p4) this.f22959b;
        if (p4Var != null) {
            DefaultEmptyView defaultEmptyView = ((KwaiRewardFragment) p4Var).f23941F;
            if (defaultEmptyView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rewardEmptyView");
            }
            defaultEmptyView.setVisibility(0);
        }
        a5 a5Var = a5.f21715a;
        q4 q4Var = (q4) this.f22958a;
        a5Var.a(q4Var != null ? q4Var.d() : null, message);
        q4 q4Var2 = (q4) this.f22958a;
        Long lValueOf = q4Var2 != null ? Long.valueOf(q4Var2.c()) : null;
        q4 q4Var3 = (q4) this.f22958a;
        String strD = q4Var3 != null ? q4Var3.d() : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", 0);
        if (message != null) {
            jSONObject.put("msg", message);
        }
        if (strD != null) {
            jSONObject.put("track_id", strD);
        }
        if (lValueOf != null) {
            jSONObject.put(CampaignEx.JSON_KEY_CREATIVE_ID, lValueOf.longValue());
        }
        ((d9) c9.f21862b).a("alliance_page_show_finish", jSONObject);
        q4 q4Var4 = (q4) this.f22958a;
        if (q4Var4 == null || (interfaceC3925aF = q4Var4.f()) == null) {
            return;
        }
        interfaceC3925aF.onAdShowFailed(m5.a(i7, message));
    }
}
