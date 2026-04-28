package com.mbridge.msdk.video.bt.module;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.vodsetting.Module;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.video.module.listener.impl.j;
import com.mbridge.msdk.video.signal.impl.k;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import com.mbridge.msdk.videocommon.view.StarLevelView;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MBridgeBTNativeEC extends MBridgeBTNativeECDiff {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private TextView f29233A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private StarLevelView f29234B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f29235C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f29236D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f29237E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Runnable f29238F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f29239G;
    private View H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private String f29240I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private k f29241J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private WebView f29242K;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ViewGroup f29243p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ViewGroup f29244q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private RelativeLayout f29245r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ImageView f29246s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private RoundImageView f29247t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ImageView f29248u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ImageView f29249v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ImageView f29250w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ImageView f29251x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f29252y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView f29253z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MBridgeBTNativeEC.this.f29236D = true;
            if (MBridgeBTNativeEC.this.H != null) {
                MBridgeBTNativeEC.this.H.setVisibility(0);
            }
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MBridgeBTNativeEC.this.f29235C) {
                MBridgeBTNativeEC.this.a(1, view.getContext());
                MBridgeBTNativeEC.this.a(view.getX(), view.getY());
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (MBridgeBTNativeEC.this.f29242K != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("id", MBridgeBTNativeEC.this.f29120d);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("unitId", MBridgeBTNativeEC.this.f29240I);
                    jSONObject.put("data", jSONObject2);
                    p0.a(BTBaseView.TAG, "NativeEC Call H5 onCloseBtnClicked " + jSONObject.toString());
                } catch (JSONException e2) {
                    p0.a(BTBaseView.TAG, e2.getMessage());
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(MBridgeBTNativeEC.this.f29242K, "onCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        }
    }

    public class d extends com.mbridge.msdk.widget.a {
        public d() {
        }

        @Override // com.mbridge.msdk.widget.a
        public void a(View view) {
            MBridgeBTNativeEC.this.a(0, view.getContext());
            MBridgeBTNativeEC.this.a(view.getX(), view.getY());
        }
    }

    public class e extends com.mbridge.msdk.widget.a {
        public e() {
        }

        @Override // com.mbridge.msdk.widget.a
        public void a(View view) {
            if (!com.mbridge.msdk.util.b.a() || MBridgeBTNativeEC.this.checkChinaProgressBarStatus()) {
                MBridgeBTNativeEC.this.a(0, view.getContext());
            }
            MBridgeBTNativeEC.this.a(view.getX(), view.getY());
        }
    }

    public class f extends com.mbridge.msdk.widget.a {
        public f() {
        }

        @Override // com.mbridge.msdk.widget.a
        public void a(View view) {
            if (!com.mbridge.msdk.util.b.a() || MBridgeBTNativeEC.this.checkChinaProgressBarStatus()) {
                MBridgeBTNativeEC.this.a(0, view.getContext());
            }
            MBridgeBTNativeEC.this.a(view.getX(), view.getY());
        }
    }

    public MBridgeBTNativeEC(Context context) {
        super(context);
        this.f29235C = false;
        this.f29236D = false;
        this.f29237E = 0;
        this.f29239G = false;
    }

    @TargetApi(17)
    public Bitmap blurBitmap(Bitmap bitmap) {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            RenderScript renderScriptCreate = RenderScript.create(this.f29117a.getApplicationContext());
            ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
            Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
            Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(renderScriptCreate, bitmapCreateBitmap);
            scriptIntrinsicBlurCreate.setRadius(10.0f);
            scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
            scriptIntrinsicBlurCreate.forEach(allocationCreateFromBitmap2);
            allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
            bitmap.recycle();
            renderScriptCreate.destroy();
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.MBridgeBTNativeECDiff, com.mbridge.msdk.video.bt.module.BTBaseView
    public void init(Context context) {
        int iC = c();
        if (h0.a(iC)) {
            this.f29124h = b(iC);
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f29238F == null) {
            this.f29238F = new a();
        }
        Runnable runnable = this.f29238F;
        if (runnable != null) {
            postDelayed(runnable, this.f29237E * 1000);
        }
        if (!this.f29124h && this.f29242K != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", this.f29120d);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("unitId", this.f29240I);
                jSONObject.put("data", jSONObject2);
                p0.a(BTBaseView.TAG, "NativeEC Call H5 onCloseBtnClicked " + jSONObject.toString());
            } catch (JSONException e2) {
                p0.a(BTBaseView.TAG, e2.getMessage());
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.f29242K, "onCloseBtnClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        }
        if (this.f29242K != null) {
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("id", this.f29120d);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("unitId", this.f29240I);
                jSONObject3.put("data", jSONObject4);
                p0.a(BTBaseView.TAG, "NativeEC Call H5 onEndCardShow " + jSONObject3.toString());
            } catch (JSONException e10) {
                p0.a(BTBaseView.TAG, e10.getMessage());
            }
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.f29242K, "onNativeECShow", Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.MBridgeBTNativeECDiff, com.mbridge.msdk.video.bt.module.BTBaseView
    public void onDestory() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f29238F;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        super.onSelfConfigurationChanged(configuration);
        int i7 = configuration.orientation;
        this.f29123g = i7;
        if (i7 == 2) {
            removeView(this.f29243p);
            b(this.f29244q);
        } else {
            removeView(this.f29244q);
            b(this.f29243p);
        }
    }

    public void preLoadData() {
        Bitmap bitmapBlurBitmap;
        try {
            CampaignEx campaignEx = this.f29118b;
            if (campaignEx == null || !this.f29124h) {
                return;
            }
            if (campaignEx.getCbd() > -2) {
                this.f29237E = this.f29118b.getCbd();
            } else {
                com.mbridge.msdk.videocommon.setting.c cVar = this.f29121e;
                if (cVar != null) {
                    this.f29237E = cVar.i();
                }
            }
            com.mbridge.msdk.foundation.same.image.b.a(this.f29117a.getApplicationContext()).a(this.f29118b.getImageUrl(), new com.mbridge.msdk.video.module.listener.impl.e(this.f29247t, this.f29118b, this.f29240I));
            com.mbridge.msdk.foundation.same.image.b.a(this.f29117a.getApplicationContext()).a(this.f29118b.getIconUrl(), new j(this.f29248u, u0.a(com.mbridge.msdk.foundation.controller.c.m().d(), 8.0f)));
            this.f29252y.setText(this.f29118b.getAppName());
            this.f29253z.setText(this.f29118b.getAppDesc());
            this.f29233A.setText(this.f29118b.getNumberRating() + ")");
            this.f29234B.removeAllViews();
            if (com.mbridge.msdk.util.b.a()) {
                setChinaCTAData(this.f29118b);
            }
            double rating = this.f29118b.getRating();
            if (rating <= 0.0d) {
                rating = 5.0d;
            }
            this.f29234B.initScore(rating);
            try {
                Bitmap bitmapA = a(this.f29247t.getDrawable());
                if (bitmapA != null && (bitmapBlurBitmap = blurBitmap(bitmapA)) != null) {
                    this.f29246s.setImageBitmap(bitmapBlurBitmap);
                }
            } catch (Throwable unused) {
                this.f29246s.setVisibility(8);
            }
            if (!TextUtils.isEmpty(this.f29118b.getendcard_url()) && this.f29118b.getendcard_url().contains("alecfc=1")) {
                this.f29235C = true;
            }
            if (!TextUtils.isEmpty(this.f29118b.getendcard_url()) && this.f29118b.getendcard_url().contains("wlgo=1")) {
                this.f29239G = true;
            }
            String language = Locale.getDefault().getLanguage();
            if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                this.f29249v.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_reward_flag_en", "drawable", com.mbridge.msdk.foundation.controller.c.m().h())));
            } else {
                this.f29249v.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mbridge_reward_flag_cn", "drawable", com.mbridge.msdk.foundation.controller.c.m().h())));
            }
            if (!this.f29239G) {
                this.f29249v.setVisibility(4);
                this.f29251x.setVisibility(4);
            }
            u0.a(2, this.f29250w, this.f29118b, this.f29117a, true, null);
            if (this.f29236D) {
                return;
            }
            this.H.setVisibility(8);
        } catch (Throwable th) {
            p0.a(BTBaseView.TAG, th.getMessage());
        }
    }

    public void setCreateWebView(WebView webView) {
        this.f29242K = webView;
    }

    public void setJSCommon(k kVar) {
        this.f29241J = kVar;
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView
    public void setUnitId(String str) {
        this.f29240I = str;
    }

    private void b(View view) {
        if (view == null) {
            init(this.f29117a);
            preLoadData();
            return;
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        addView(view);
        a(view);
        b();
    }

    private int c() {
        return findLayout(isLandscape() ? "mbridge_reward_endcard_native_land" : "mbridge_reward_endcard_native_hor");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i7, Context context) {
        JSONObject jSONObject;
        try {
            try {
                jSONObject = new JSONObject();
            } catch (Throwable th) {
                p0.a(BTBaseView.TAG, th.getMessage());
                return;
            }
        } catch (JSONException e2) {
            e = e2;
            jSONObject = null;
        }
        try {
            jSONObject.put(com.mbridge.msdk.foundation.same.a.j, a(i7));
        } catch (JSONException e10) {
            e = e10;
            e.printStackTrace();
        }
        if (this.f29241J != null) {
            if (com.mbridge.msdk.util.b.a()) {
                doChinaJumpClick(context, this.f29241J);
            }
            this.f29241J.click(1, jSONObject != null ? jSONObject.toString() : "");
        }
    }

    public MBridgeBTNativeEC(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29235C = false;
        this.f29236D = false;
        this.f29237E = 0;
        this.f29239G = false;
    }

    private boolean b(int i7) {
        if (isLandscape()) {
            ViewGroup viewGroup = (ViewGroup) this.f29122f.inflate(i7, (ViewGroup) null);
            this.f29244q = viewGroup;
            addView(viewGroup);
            return a(this.f29244q);
        }
        ViewGroup viewGroup2 = (ViewGroup) this.f29122f.inflate(i7, (ViewGroup) null);
        this.f29243p = viewGroup2;
        addView(viewGroup2);
        return a(this.f29243p);
    }

    private boolean a(View view) {
        try {
            this.f29245r = (RelativeLayout) view.findViewById(findID("mbridge_native_ec_layout"));
            this.f29246s = (ImageView) view.findViewById(findID("mbridge_iv_adbanner_bg"));
            this.f29247t = (RoundImageView) view.findViewById(findID("mbridge_iv_adbanner"));
            this.f29248u = (ImageView) view.findViewById(findID("mbridge_iv_icon"));
            this.f29249v = (ImageView) view.findViewById(findID("mbridge_iv_flag"));
            this.f29250w = (ImageView) view.findViewById(findID("mbridge_iv_link"));
            this.f29252y = (TextView) view.findViewById(findID("mbridge_tv_apptitle"));
            this.f29253z = (TextView) view.findViewById(findID("mbridge_tv_appdesc"));
            this.f29233A = (TextView) view.findViewById(findID("mbridge_tv_number"));
            this.f29234B = (StarLevelView) view.findViewById(findID("mbridge_sv_starlevel"));
            this.H = view.findViewById(findID("mbridge_iv_close"));
            this.ctaView = view.findViewById(findID("mbridge_tv_cta"));
            this.f29251x = (ImageView) view.findViewById(findID("mbridge_iv_logo"));
            return isNotNULL(this.f29246s, this.f29247t, this.f29248u, this.f29252y, this.f29253z, this.f29233A, this.f29234B, this.H, this.ctaView);
        } catch (Throwable th) {
            p0.b(BTBaseView.TAG, th.getMessage(), th);
            return false;
        }
    }

    @Override // com.mbridge.msdk.video.bt.module.BTBaseView
    public void b() {
        if (this.f29124h) {
            this.f29245r.setOnClickListener(new b());
            this.H.setOnClickListener(new c());
            this.ctaView.setOnClickListener(new d());
            this.f29248u.setOnClickListener(new e());
            this.f29247t.setOnClickListener(new f());
        }
    }

    private Bitmap a(Drawable drawable) {
        try {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable th) {
            p0.a(BTBaseView.TAG, th.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f5, float f10) {
        if (this.f29242K != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Module.ResponseKey.Code, BTBaseView.f29115n);
                jSONObject.put("id", this.f29120d);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(TextureRenderKeys.KEY_IS_X, String.valueOf(f5));
                jSONObject2.put(TextureRenderKeys.KEY_IS_Y, String.valueOf(f10));
                jSONObject.put("data", jSONObject2);
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(this.f29242K, "onClicked", Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            } catch (Exception unused) {
                com.mbridge.msdk.video.bt.component.d.c().a(this.f29242K, "onClicked", this.f29120d);
            }
        }
    }
}
