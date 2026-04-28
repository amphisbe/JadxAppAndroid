package com.mbridge.msdk.foundation.feedback.bean;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.applovin.impl.N;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.setting.b;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.FeedbackRadioGroup;
import com.mbridge.msdk.widget.dialog.MBFeedBackDialog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static int f25417A = -1;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static String f25418B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CampaignEx f25421c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FeedBackButton f25423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f25424f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f25427i;
    private MBFeedBackDialog j;
    private Dialog k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private JSONArray f25428l;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f25433q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<g> f25434r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f25437u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f25419a = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f25422d = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f25425g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f25426h = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f25429m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f25430n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f25431o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f25432p = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f25435s = N.a(20.0f);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f25436t = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.mbridge.msdk.widget.dialog.b f25438v = new C0215a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f25439w = f25417A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f25440x = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f25441y = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f25442z = -1;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.feedback.bean.a$a, reason: collision with other inner class name */
    public class C0215a implements com.mbridge.msdk.widget.dialog.b {
        public C0215a() {
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void a() {
            a.this.m();
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void b() {
            a.this.l();
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void c() {
            a.this.n();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.p();
        }
    }

    public class c implements com.mbridge.msdk.widget.dialog.b {
        public c() {
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void a() {
            a.this.m();
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void b() {
            a.this.l();
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void c() {
            a.this.n();
        }
    }

    public class d implements CompoundButton.OnCheckedChangeListener {
        public d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
            if (z3) {
                String unused = a.f25418B = (String) compoundButton.getText();
            }
            if (a.this.j != null) {
                a.this.j.setCancelButtonClickable(!TextUtils.isEmpty(a.f25418B));
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (a.this.k == null || !a.this.k.isShowing()) {
                    return;
                }
                a.this.k.dismiss();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.p();
        }
    }

    public a(String str) {
        this.f25434r = new ArrayList();
        this.f25427i = str;
        if (this.f25434r == null) {
            this.f25434r = new ArrayList();
        }
        d();
        e();
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        com.mbridge.msdk.foundation.feedback.b.b().a(this.f25427i, 1, 4, f25418B, this.f25422d);
        List<g> list = this.f25434r;
        if (list != null) {
            for (g gVar : list) {
                if (gVar != null) {
                    gVar.b();
                }
            }
        }
        o();
        f25418B = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        com.mbridge.msdk.foundation.feedback.b.b().a(this.f25427i, 0, 4, f25418B, this.f25422d);
        List<g> list = this.f25434r;
        if (list != null) {
            for (g gVar : list) {
                if (gVar != null) {
                    gVar.a();
                }
            }
        }
        f25418B = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        com.mbridge.msdk.foundation.feedback.b.b().a(this.f25427i, 0, 4, f25418B, this.f25422d);
        Context contextF = com.mbridge.msdk.foundation.controller.c.m().f();
        if (contextF == null) {
            contextF = com.mbridge.msdk.foundation.controller.c.m().d();
        }
        List<g> list = this.f25434r;
        if (list != null) {
            for (g gVar : list) {
                if (gVar != null) {
                    gVar.a();
                }
            }
        }
        a(contextF);
        f25418B = "";
    }

    private void o() {
        if (TextUtils.isEmpty(this.f25436t)) {
            return;
        }
        try {
            Activity activityA = com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.foundation.controller.c.m().d());
            if (activityA != null) {
                View viewInflate = LayoutInflater.from(activityA).inflate(h0.a(activityA, "mbridge_cm_feedback_notice_layout", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
                Dialog dialog = new Dialog(activityA, 3);
                this.k = dialog;
                dialog.requestWindowFeature(1);
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                Window window = this.k.getWindow();
                layoutParams.copyFrom(window.getAttributes());
                layoutParams.width = -2;
                layoutParams.height = -2;
                this.k.setContentView(viewInflate);
                this.k.show();
                window.setAttributes(layoutParams);
                viewInflate.postDelayed(new e(), 2000L);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void f() {
        FeedBackButton feedBackButton = this.f25423e;
        if (feedBackButton != null) {
            feedBackButton.setOnClickListener(null);
            this.f25423e.setVisibility(8);
            ViewGroup viewGroup = (ViewGroup) this.f25423e.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.f25423e);
            }
        }
        MBFeedBackDialog mBFeedBackDialog = this.j;
        if (mBFeedBackDialog != null) {
            mBFeedBackDialog.cancel();
            this.j.setListener(null);
        }
        this.j = null;
        this.f25434r = null;
        this.f25423e = null;
        this.f25438v = null;
    }

    public void g() {
        MBFeedBackDialog mBFeedBackDialog = this.j;
        if (mBFeedBackDialog == null || !mBFeedBackDialog.isShowing()) {
            return;
        }
        this.j.cancel();
    }

    public CampaignEx h() {
        return this.f25421c;
    }

    public FeedBackButton i() {
        if (this.f25423e == null) {
            e();
        }
        return this.f25423e;
    }

    public int j() {
        return this.f25433q;
    }

    public int k() {
        return this.f25437u;
    }

    public void p() {
        try {
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f25427i, 0, 1, f25418B, this.f25422d);
            Activity activityA = com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.foundation.controller.c.m().d());
            MBFeedBackDialog mBFeedBackDialog = this.j;
            if (mBFeedBackDialog == null || mBFeedBackDialog.getContext() != activityA) {
                c();
            }
            Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
            FeedBackButton feedBackButton = this.f25423e;
            if (feedBackButton != null) {
                contextD = feedBackButton.getContext();
            }
            boolean zA = com.mbridge.msdk.foundation.feedback.b.b().a(this.f25427i, contextD, this.j);
            a(zA ? 2 : 3);
            if (zA) {
                return;
            }
            a(contextD);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void c() {
        try {
            if (com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.foundation.controller.c.m().d()) != null) {
                com.mbridge.msdk.setting.g gVarD = h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
                if (gVarD == null) {
                    gVarD = h.b().a();
                }
                b.C0265b c0265bZ = gVarD.z();
                if (c0265bZ == null) {
                    p0.c("", "feedback fbk is null");
                    return;
                }
                d();
                this.j = new MBFeedBackDialog(com.mbridge.msdk.foundation.feedback.b.b().a(com.mbridge.msdk.foundation.controller.c.m().d()), this.f25438v);
                FeedbackRadioGroup feedbackRadioGroupA = a(c0265bZ);
                this.j.setCancelText(c0265bZ.d());
                this.j.setConfirmText(c0265bZ.a());
                this.j.setPrivacyText(c0265bZ.c());
                this.f25436t = c0265bZ.e();
                this.j.setTitle(c0265bZ.f());
                this.j.setContent(feedbackRadioGroupA);
                this.j.setCancelButtonClickable(!TextUtils.isEmpty(f25418B));
                a(feedbackRadioGroupA, c0265bZ);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void d() {
        if (this.f25438v == null) {
            this.f25438v = new c();
        }
    }

    private void e() {
        Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
        if (contextD != null) {
            try {
                FeedBackButton feedBackButton = new FeedBackButton(contextD);
                this.f25423e = feedBackButton;
                int i7 = 8;
                if (this.f25439w != 8) {
                    i7 = 0;
                }
                feedBackButton.setVisibility(i7);
                this.f25423e.setOnClickListener(new b());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void b(String str) {
        this.f25422d = str;
    }

    public static class g implements com.mbridge.msdk.widget.dialog.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.mbridge.msdk.foundation.feedback.a f25449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f25450b;

        public g(String str, com.mbridge.msdk.foundation.feedback.a aVar) {
            this.f25449a = aVar;
            this.f25450b = str;
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void a() {
            com.mbridge.msdk.foundation.feedback.b.f25412f = false;
            com.mbridge.msdk.foundation.feedback.a aVar = this.f25449a;
            if (aVar != null) {
                aVar.close();
            }
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void b() {
            com.mbridge.msdk.foundation.feedback.b.f25412f = false;
            com.mbridge.msdk.foundation.feedback.a aVar = this.f25449a;
            if (aVar != null) {
                aVar.a(a.f25418B);
            }
        }

        @Override // com.mbridge.msdk.widget.dialog.b
        public void c() {
            com.mbridge.msdk.foundation.feedback.a aVar = this.f25449a;
            if (aVar != null) {
                aVar.close();
            }
        }

        public void a(int i7) {
            if (this.f25449a == null || i7 != 2) {
                return;
            }
            com.mbridge.msdk.foundation.feedback.b.f25412f = true;
            this.f25449a.a();
        }
    }

    private void b() {
        FeedBackButton feedBackButton = this.f25423e;
        if (feedBackButton != null) {
            int i7 = this.f25441y;
            if (i7 > -1) {
                feedBackButton.setX(i7);
            }
            int i9 = this.f25442z;
            if (i9 > -1) {
                this.f25423e.setY(i9);
            }
            float f5 = this.f25419a;
            if (f5 >= 0.0f) {
                this.f25423e.setAlpha(f5);
                this.f25423e.setEnabled(this.f25419a != 0.0f);
            }
            ViewGroup.LayoutParams layoutParams = this.f25423e.getLayoutParams();
            int i10 = this.f25440x;
            if (i10 > 0) {
                this.f25423e.setWidth(i10);
                if (layoutParams != null) {
                    layoutParams.width = this.f25440x;
                }
            }
            int i11 = this.f25426h;
            if (i11 > 0) {
                this.f25423e.setHeight(i11);
                if (layoutParams != null) {
                    layoutParams.height = this.f25426h;
                }
            }
            if (layoutParams != null) {
                this.f25423e.setLayoutParams(layoutParams);
            }
            try {
                if (!TextUtils.isEmpty(this.f25424f)) {
                    this.f25423e.setTextColor(Color.parseColor(this.f25424f));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            float f10 = this.f25425g;
            if (f10 > 0.0f) {
                this.f25423e.setTextSize(f10);
            }
            JSONArray jSONArray = this.f25428l;
            if (jSONArray != null && jSONArray.length() == 4) {
                Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                this.f25423e.setPadding(u0.a(contextD, (float) this.f25428l.optDouble(0)), u0.a(contextD, (float) this.f25428l.optDouble(1)), u0.a(contextD, (float) this.f25428l.optDouble(2)), u0.a(contextD, (float) this.f25428l.optDouble(3)));
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            int i12 = this.f25435s;
            if (i12 > 0) {
                gradientDrawable.setCornerRadius(i12);
            }
            if (!TextUtils.isEmpty(this.f25420b)) {
                gradientDrawable.setColor(Color.parseColor(this.f25420b));
            } else {
                gradientDrawable.setColor(Color.parseColor(FeedBackButton.FEEDBACK_BTN_BACKGROUND_COLOR_STR));
            }
            this.f25423e.setBackground(gradientDrawable);
        }
    }

    public void a(g gVar) {
        if (this.f25434r == null) {
            this.f25434r = new ArrayList();
        }
        this.f25434r.add(gVar);
    }

    public void d(int i7) {
        this.f25439w = i7;
        FeedBackButton feedBackButton = this.f25423e;
        if (feedBackButton != null) {
            feedBackButton.setVisibility(i7);
        }
    }

    public void a(CampaignEx campaignEx) {
        this.f25421c = campaignEx;
    }

    private void a(int i7) {
        if (i7 == 2) {
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f25427i, 0, 2, f25418B, this.f25422d);
        } else {
            com.mbridge.msdk.foundation.feedback.b.b().a(this.f25427i, 0, 3, f25418B, this.f25422d);
        }
        List<g> list = this.f25434r;
        if (list != null) {
            for (g gVar : list) {
                if (gVar != null) {
                    gVar.a(i7);
                }
            }
        }
    }

    private void a(Context context) {
        if (context != null) {
            try {
                com.mbridge.msdk.click.c.e(context, u0.a(this.f25421c));
            } catch (Exception unused) {
                com.mbridge.msdk.click.c.c(context, u0.a(this.f25421c));
            }
        }
    }

    private FeedbackRadioGroup a(b.C0265b c0265b) {
        JSONArray jSONArrayB = c0265b.b();
        Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
        if (jSONArrayB == null || jSONArrayB.length() <= 0 || contextD == null) {
            return null;
        }
        FeedbackRadioGroup feedbackRadioGroup = new FeedbackRadioGroup(contextD);
        feedbackRadioGroup.setOrientation(0);
        return feedbackRadioGroup;
    }

    public void c(int i7) {
        this.f25437u = i7;
    }

    private void a(FeedbackRadioGroup feedbackRadioGroup, b.C0265b c0265b) {
        ColorStateList colorStateList;
        JSONArray jSONArrayB = c0265b.b();
        Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
        if (jSONArrayB == null || jSONArrayB.length() <= 0 || contextD == null) {
            return;
        }
        h0.a(contextD, "mbridge_cm_feedback_choice_btn_bg", "drawable");
        Resources resourcesA = h0.a(contextD);
        int iA = h0.a(contextD, "mbridge_cm_feedback_rb_text_color_color_list", TtmlNode.ATTR_TTS_COLOR);
        if (resourcesA != null) {
            try {
                colorStateList = resourcesA.getColorStateList(iA);
            } catch (Exception e2) {
                e2.printStackTrace();
                colorStateList = null;
            }
        } else {
            colorStateList = null;
        }
        int iA2 = u0.a(contextD, 1.0f);
        int iA3 = u0.a(contextD, 1.0f);
        int iA4 = u0.a(contextD, 1.0f);
        for (int i7 = 0; i7 < jSONArrayB.length(); i7++) {
            String strOptString = jSONArrayB.optString(i7);
            RadioButton radioButton = new RadioButton(contextD);
            radioButton.setButtonTintList(colorStateList);
            radioButton.setText(strOptString);
            if (colorStateList != null) {
                radioButton.setTextColor(colorStateList);
            }
            radioButton.setCompoundDrawablePadding(iA2);
            radioButton.setPadding(iA2, iA3, iA2, iA3);
            radioButton.setEllipsize(TextUtils.TruncateAt.END);
            RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-1, -2);
            int i9 = iA4 / 4;
            layoutParams.setMargins(iA4, i9, iA4, i9);
            a(radioButton);
            feedbackRadioGroup.addView(radioButton, layoutParams);
        }
    }

    public void b(int i7) {
        this.f25433q = i7;
    }

    private void a(RadioButton radioButton) {
        if (radioButton != null) {
            radioButton.setOnCheckedChangeListener(new d());
        }
    }

    public void a(FeedBackButton feedBackButton) {
        FeedBackButton feedBackButton2 = this.f25423e;
        if (feedBackButton2 != null) {
            feedBackButton2.setVisibility(8);
        }
        if (feedBackButton != null) {
            feedBackButton.setAlpha(this.f25419a);
            feedBackButton.setEnabled(this.f25419a != 0.0f);
            feedBackButton.setVisibility(this.f25439w != 8 ? 0 : 8);
            this.f25423e = feedBackButton;
            CampaignEx campaignEx = this.f25421c;
            if (campaignEx != null && !campaignEx.isDynamicView()) {
                b();
            }
            feedBackButton.setOnClickListener(new f());
        }
    }

    public void a(int i7, int i9, int i10, int i11, int i12, float f5, String str, String str2, float f10, JSONArray jSONArray) {
        if (i7 > -1) {
            this.f25441y = i7;
        }
        if (i9 > -1) {
            this.f25442z = i9;
        }
        if (i10 > -1) {
            this.f25440x = i10;
        }
        if (i11 > -1) {
            this.f25426h = i11;
        }
        if (f10 > -1.0f) {
            this.f25425g = f10;
        }
        if (jSONArray != null) {
            this.f25428l = jSONArray;
        }
        this.f25424f = str;
        this.f25420b = str2;
        this.f25419a = f5;
        this.f25435s = i12;
        b();
    }
}
