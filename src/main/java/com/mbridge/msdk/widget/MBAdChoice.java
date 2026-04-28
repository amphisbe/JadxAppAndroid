package com.mbridge.msdk.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.applovin.impl.N;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.image.c;
import com.mbridge.msdk.foundation.same.net.utils.d;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;

/* JADX INFO: loaded from: classes3.dex */
public class MBAdChoice extends MBImageView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f30518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f30519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f30520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f30521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CampaignEx f30522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.foundation.feedback.a f30523h;

    public class a implements com.mbridge.msdk.foundation.feedback.a {
        public a() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void close() {
        }

        @Override // com.mbridge.msdk.foundation.feedback.a
        public void a(String str) {
        }
    }

    public class b implements c {
        public b() {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            MBAdChoice.this.setImageBitmap(bitmap);
        }
    }

    public MBAdChoice(Context context) {
        super(context);
        this.f30519d = "";
        this.f30520e = "";
        this.f30521f = "";
        this.f30518c = context;
        b();
    }

    private boolean a(CampaignEx campaignEx) {
        this.f30522g = campaignEx;
        g gVarH = N.h(h.b());
        c(campaignEx, gVarH);
        a(campaignEx, gVarH);
        b(campaignEx, gVarH);
        boolean z3 = (TextUtils.isEmpty(this.f30519d) || TextUtils.isEmpty(this.f30520e) || TextUtils.isEmpty(this.f30521f)) ? false : true;
        setImageUrl(this.f30519d);
        return z3;
    }

    private void b() {
        setScaleType(ImageView.ScaleType.FIT_CENTER);
        setClickable(true);
    }

    private void c(CampaignEx campaignEx, g gVar) {
        this.f30522g = campaignEx;
        if (campaignEx == null) {
            if (gVar != null) {
                this.f30520e = gVar.c();
                return;
            }
            return;
        }
        String privacyUrl = campaignEx.getPrivacyUrl();
        this.f30520e = privacyUrl;
        if (TextUtils.isEmpty(privacyUrl)) {
            CampaignEx.a adchoice = campaignEx.getAdchoice();
            if (adchoice != null) {
                this.f30520e = adchoice.c();
            }
            if (TextUtils.isEmpty(this.f30520e) && gVar != null) {
                this.f30520e = gVar.c();
            }
            if (TextUtils.isEmpty(this.f30520e)) {
                this.f30520e = d.h().f25639g;
            }
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f30523h == null) {
            this.f30523h = new a();
        }
        u0.a(this.f30522g, this.f30523h, 4, "");
        return true;
    }

    public void setCampaign(Campaign campaign) {
        if (!(campaign instanceof CampaignEx)) {
            this.f30522g = null;
            return;
        }
        CampaignEx campaignEx = (CampaignEx) campaign;
        this.f30522g = campaignEx;
        if (a(campaignEx)) {
            a();
        }
    }

    public void setFeedbackDialogEventListener(com.mbridge.msdk.foundation.feedback.a aVar) {
        this.f30523h = aVar;
    }

    private void b(CampaignEx campaignEx, g gVar) {
        this.f30522g = campaignEx;
        if (campaignEx == null) {
            if (gVar != null) {
                this.f30521f = gVar.d();
                return;
            }
            return;
        }
        CampaignEx.a adchoice = campaignEx.getAdchoice();
        if (adchoice != null) {
            this.f30521f = adchoice.d();
        }
        if (!TextUtils.isEmpty(this.f30521f) || gVar == null) {
            return;
        }
        this.f30521f = gVar.d();
    }

    public MBAdChoice(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30519d = "";
        this.f30520e = "";
        this.f30521f = "";
        this.f30518c = context;
        b();
    }

    private void a() {
        if (this.f30518c != null) {
            com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(this.f30519d, new b());
        }
    }

    public MBAdChoice(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f30519d = "";
        this.f30520e = "";
        this.f30521f = "";
        this.f30518c = context;
        b();
    }

    private void a(CampaignEx campaignEx, g gVar) {
        this.f30522g = campaignEx;
        if (campaignEx == null) {
            if (gVar != null) {
                this.f30519d = gVar.b();
                return;
            }
            return;
        }
        CampaignEx.a adchoice = campaignEx.getAdchoice();
        if (adchoice != null) {
            this.f30519d = adchoice.b();
        }
        if (!TextUtils.isEmpty(this.f30519d) || gVar == null) {
            return;
        }
        this.f30519d = gVar.b();
    }
}
