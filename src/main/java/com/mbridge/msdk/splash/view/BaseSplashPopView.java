package com.mbridge.msdk.splash.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.click.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.z;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.MBridgeIds;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.AppInfo;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class BaseSplashPopView extends RelativeLayout {
    public static final int TYPE_POP_DEFAULT = 1;
    public static final int TYPE_POP_LARGE = 4;
    public static final int TYPE_POP_MEDIUM = 3;
    public static final int TYPE_POP_SMALL = 2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final AtomicInteger f27944v = new AtomicInteger(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f27945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f27946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CampaignEx f27948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected com.mbridge.msdk.splash.middle.d f27949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f27950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f27951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f27952h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f27953i;
    private TextView j;
    private TextView k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f27954l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f27955m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected Handler f27956n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f27957o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected com.mbridge.msdk.click.a f27958p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private j f27959q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Runnable f27960r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Runnable f27961s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    View.OnClickListener f27962t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    View.OnClickListener f27963u;

    public class a implements j {
        public a() {
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onFinishRedirection(Campaign campaign, String str) {
            if (campaign == null) {
                return;
            }
            t0.a(campaign, BaseSplashPopView.this);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onRedirectionFailed(Campaign campaign, String str) {
            if (campaign == null) {
                return;
            }
            t0.a(campaign, BaseSplashPopView.this);
        }

        @Override // com.mbridge.msdk.out.BaseTrackingListener
        public void onStartRedirection(Campaign campaign, String str) {
            int iA;
            int iA2;
            if (BaseSplashPopView.this.f27947c == 1) {
                int iMin = Math.min(BaseSplashPopView.this.getWidth(), BaseSplashPopView.this.getHeight());
                int iA3 = (u0.a(BaseSplashPopView.this.getContext(), 60.0f) - Math.min(Math.max(iMin / 4, 70), iMin)) / 2;
                iA = u0.a(BaseSplashPopView.this.getContext(), 23.0f) + iA3;
                iA2 = u0.a(BaseSplashPopView.this.getContext(), 10.0f) + iA3;
            } else {
                iA = 0;
                iA2 = 0;
            }
            t0.a(campaign, BaseSplashPopView.this, iA, iA2);
        }
    }

    public class b implements com.mbridge.msdk.foundation.same.image.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f27965a;

        public b(boolean z3) {
            this.f27965a = z3;
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            p0.b("MBSplashPopView", str);
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                Bitmap bitmapB = this.f27965a ? o0.b(bitmap) : o0.a(bitmap, 1, 16);
                ImageView imageView = BaseSplashPopView.this.f27950f;
                if (bitmapB != null) {
                    bitmap = bitmapB;
                }
                imageView.setImageBitmap(bitmap);
            } catch (Throwable th) {
                p0.b("MBSplashPopView", th.getMessage());
            }
        }
    }

    public class c implements com.mbridge.msdk.foundation.same.image.c {
        public c() {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            p0.b("MBSplashPopView", str);
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                BaseSplashPopView.this.f27952h.setImageBitmap(z.a(bitmap, 10));
            } catch (Throwable th) {
                p0.b("MBSplashPopView", th.getMessage());
            }
        }
    }

    public class d implements com.mbridge.msdk.foundation.same.image.c {
        public d() {
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            p0.b("MBSplashPopView", str);
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                BaseSplashPopView.this.f27951g.setImageBitmap(o0.a(bitmap, 1, 16));
            } catch (Throwable th) {
                p0.b("MBSplashPopView", th.getMessage());
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BaseSplashPopView.this.f27954l != null) {
                if (BaseSplashPopView.this.f27955m != 0) {
                    BaseSplashPopView.g(BaseSplashPopView.this);
                    BaseSplashPopView.this.f27954l.setText(String.valueOf(BaseSplashPopView.this.f27955m));
                    BaseSplashPopView baseSplashPopView = BaseSplashPopView.this;
                    baseSplashPopView.f27956n.postDelayed(baseSplashPopView.f27960r, 1000L);
                    return;
                }
                BaseSplashPopView.this.f27955m = -1;
                BaseSplashPopView.this.g();
                BaseSplashPopView baseSplashPopView2 = BaseSplashPopView.this;
                baseSplashPopView2.f27956n.removeCallbacks(baseSplashPopView2.f27960r);
                BaseSplashPopView baseSplashPopView3 = BaseSplashPopView.this;
                com.mbridge.msdk.splash.middle.d dVar = baseSplashPopView3.f27949e;
                if (dVar != null) {
                    dVar.a(new MBridgeIds(baseSplashPopView3.f27945a, baseSplashPopView3.f27946b), 5);
                }
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSplashPopView baseSplashPopView = BaseSplashPopView.this;
            com.mbridge.msdk.splash.middle.d dVar = baseSplashPopView.f27949e;
            if (dVar != null) {
                dVar.a(new MBridgeIds(baseSplashPopView.f27945a, baseSplashPopView.f27946b), BaseSplashPopView.this.getWidth(), BaseSplashPopView.this.getHeight(), BaseSplashPopView.this.f27947c);
            }
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseSplashPopView baseSplashPopView = BaseSplashPopView.this;
            if (baseSplashPopView.f27949e != null) {
                baseSplashPopView.b(baseSplashPopView.f27948d);
            }
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseSplashPopView baseSplashPopView;
            com.mbridge.msdk.splash.middle.d dVar;
            if (BaseSplashPopView.this.f27955m <= 0 && (dVar = (baseSplashPopView = BaseSplashPopView.this).f27949e) != null) {
                dVar.a(new MBridgeIds(baseSplashPopView.f27945a, baseSplashPopView.f27946b), 4);
            }
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f27973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f27974b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f27975c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private CampaignEx f27976d;

        public i(String str, String str2, int i7, CampaignEx campaignEx) {
            this.f27973a = str;
            this.f27974b = str2;
            this.f27975c = i7;
            this.f27976d = campaignEx;
        }

        public CampaignEx a() {
            return this.f27976d;
        }

        public String b() {
            return this.f27973a;
        }

        public String c() {
            return this.f27974b;
        }

        public int d() {
            return this.f27975c;
        }
    }

    public BaseSplashPopView(Context context, i iVar, com.mbridge.msdk.splash.middle.d dVar) {
        super(context);
        this.f27947c = 1;
        this.f27955m = -1;
        this.f27956n = new Handler();
        this.f27957o = false;
        this.f27959q = new a();
        this.f27960r = new e();
        this.f27961s = new f();
        this.f27962t = new g();
        this.f27963u = new h();
        if (iVar == null) {
            throw new IllegalArgumentException("Parameters is NULL, can't gen view.");
        }
        this.f27946b = iVar.c();
        this.f27945a = iVar.b();
        this.f27947c = iVar.d();
        this.f27948d = iVar.a();
        this.f27949e = dVar;
        a();
    }

    public static /* synthetic */ int g(BaseSplashPopView baseSplashPopView) {
        int i7 = baseSplashPopView.f27955m;
        baseSplashPopView.f27955m = i7 - 1;
        return i7;
    }

    public static int generateViewId() {
        AtomicInteger atomicInteger;
        int i7;
        int i9;
        do {
            atomicInteger = f27944v;
            i7 = atomicInteger.get();
            i9 = i7 + 1;
            if (i9 > 16777215) {
                i9 = 1;
            }
        } while (!atomicInteger.compareAndSet(i7, i9));
        return i7;
    }

    private void setBackgroundImage(String str) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(str, new c());
    }

    private void setForegroundImage(String str) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(str, new d());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f27949e != null) {
            postDelayed(this.f27961s, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release();
    }

    public void pauseCountDown() {
        this.f27957o = true;
        if (this.f27954l != null) {
            this.f27956n.removeCallbacks(this.f27960r);
        }
    }

    public void reStartCountDown() {
        if (this.f27957o) {
            this.f27957o = false;
            int i7 = this.f27955m;
            if (i7 == -1 || i7 == 0) {
                g();
                return;
            }
            TextView textView = this.f27954l;
            if (textView != null) {
                textView.setText(String.valueOf(i7));
                this.f27956n.postDelayed(this.f27960r, 1000L);
            }
        }
    }

    public void release() {
        try {
            this.f27956n.removeCallbacks(this.f27961s);
            this.f27956n.removeCallbacks(this.f27960r);
            this.f27960r = null;
            detachAllViewsFromParent();
            this.f27948d = null;
            this.f27949e = null;
        } catch (Exception e2) {
            p0.b("MBSplashPopView", e2.getMessage());
        }
    }

    public void setPopViewType(i iVar, com.mbridge.msdk.splash.middle.d dVar) {
        if (iVar == null) {
            throw new IllegalArgumentException("Parameters is NULL, can't gen view.");
        }
        this.f27946b = iVar.c();
        this.f27945a = iVar.b();
        this.f27947c = iVar.d();
        this.f27948d = iVar.a();
        this.f27949e = dVar;
        a();
    }

    public void startCountDown() {
        this.f27956n.removeCallbacks(this.f27960r);
        CampaignEx campaignEx = this.f27948d;
        if (campaignEx == null || this.f27947c != 1) {
            return;
        }
        int flbSkipTime = campaignEx.getFlbSkipTime();
        if (flbSkipTime <= 0) {
            g();
            return;
        }
        this.f27955m = flbSkipTime;
        TextView textView = this.f27954l;
        if (textView != null) {
            textView.setText(String.valueOf(flbSkipTime));
            this.f27956n.postDelayed(this.f27960r, 1000L);
        }
    }

    private void b() {
        String language;
        this.f27953i = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(u0.a(getContext(), 32.0f), u0.a(getContext(), 13.0f));
        layoutParams.addRule(11);
        layoutParams.addRule(8, this.f27950f.getId());
        this.f27953i.setLayoutParams(layoutParams);
        try {
            language = getResources().getConfiguration().locale.getLanguage();
        } catch (Throwable th) {
            p0.b("MBSplashPopView", th.getMessage());
            language = "ZH";
        }
        this.f27953i.setBackgroundResource((language.toUpperCase().equals(AppInfo.SDK_REGION_CN) || language.toUpperCase().equals("ZH")) ? getResources().getIdentifier("mbridge_splash_pop_ad", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()) : getResources().getIdentifier("mbridge_splash_pop_ad_en", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
        addView(this.f27953i);
    }

    private void c() {
        View imageView = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(u0.a(getContext(), 80.0f), u0.a(getContext(), 80.0f));
        layoutParams.addRule(9);
        layoutParams.topMargin = u0.a(getContext(), 16.0f);
        imageView.setId(generateViewId());
        imageView.setLayoutParams(layoutParams);
        imageView.setBackgroundResource(getResources().getIdentifier("mbridge_splash_popview_default", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
        this.f27950f = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(u0.a(getContext(), 60.0f), u0.a(getContext(), 60.0f));
        layoutParams2.addRule(6, imageView.getId());
        layoutParams2.topMargin = u0.a(getContext(), 7.0f);
        layoutParams2.leftMargin = u0.a(getContext(), 10.0f);
        this.f27950f.setId(generateViewId());
        this.f27950f.setLayoutParams(layoutParams2);
        this.f27950f.setScaleType(ImageView.ScaleType.FIT_CENTER);
        CampaignEx campaignEx = this.f27948d;
        if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getIconUrl())) {
            a(this.f27948d.getIconUrl(), true);
        }
        this.f27954l = new TextView(getContext());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(5, imageView.getId());
        layoutParams3.addRule(8, imageView.getId());
        layoutParams3.leftMargin = u0.a(getContext(), 62.0f);
        layoutParams3.bottomMargin = u0.a(getContext(), 70.0f);
        this.f27954l.setId(generateViewId());
        this.f27954l.setTextSize(10.0f);
        this.f27954l.setTextColor(-1);
        this.f27954l.setGravity(17);
        this.f27954l.setMinWidth(u0.a(getContext(), 16.0f));
        this.f27954l.setMaxHeight(u0.a(getContext(), 16.0f));
        this.f27954l.setLayoutParams(layoutParams3);
        this.f27954l.setBackgroundResource(getResources().getIdentifier("mbridge_cm_circle_50black", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
        addView(imageView);
        addView(this.f27954l);
        addView(this.f27950f);
        CampaignEx campaignEx2 = this.f27948d;
        if (campaignEx2 != null && campaignEx2.getFlbSkipTime() <= 0) {
            g();
        }
        CampaignEx campaignEx3 = this.f27948d;
        if (campaignEx3 != null) {
            a1.a(this, campaignEx3.getLocalRequestId(), this.f27948d.getLocalAllowTrackClick());
        }
        setOnClickListener(this.f27962t);
        this.f27954l.setOnClickListener(this.f27963u);
    }

    private void d() {
        this.f27952h = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, u0.a(getContext(), 131.0f));
        layoutParams.addRule(10);
        layoutParams.addRule(14);
        this.f27952h.setScaleType(ImageView.ScaleType.FIT_XY);
        this.f27952h.setId(generateViewId());
        this.f27952h.setLayoutParams(layoutParams);
        setBackgroundImage(this.f27948d.getImageUrl());
        this.f27951g = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, u0.a(getContext(), 131.0f));
        layoutParams2.addRule(10);
        layoutParams2.addRule(14);
        this.f27951g.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.f27951g.setId(generateViewId());
        this.f27951g.setLayoutParams(layoutParams2);
        setForegroundImage(this.f27948d.getImageUrl());
        this.f27950f = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(u0.a(getContext(), 50.0f), u0.a(getContext(), 50.0f));
        layoutParams3.addRule(9);
        layoutParams3.addRule(3, this.f27952h.getId());
        layoutParams3.topMargin = 20;
        this.f27950f.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.f27950f.setId(generateViewId());
        this.f27950f.setLayoutParams(layoutParams3);
        a(this.f27948d.getIconUrl(), false);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(1, this.f27950f.getId());
        layoutParams4.addRule(6, this.f27950f.getId());
        layoutParams4.addRule(8, this.f27950f.getId());
        layoutParams4.leftMargin = u0.a(getContext(), 8.0f);
        layoutParams4.rightMargin = u0.a(getContext(), 8.0f);
        relativeLayout.setLayoutParams(layoutParams4);
        relativeLayout.setGravity(16);
        TextView textView = new TextView(getContext());
        this.j = textView;
        textView.setId(generateViewId());
        this.j.setGravity(16);
        this.j.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.j.setTextSize(12.0f);
        this.j.setTextColor(-16777216);
        TextView textView2 = this.j;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.MARQUEE;
        textView2.setEllipsize(truncateAt);
        this.j.setMarqueeRepeatLimit(-1);
        this.j.setSelected(true);
        this.j.setSingleLine(true);
        this.j.setText(this.f27948d.getAppName());
        TextView textView3 = new TextView(getContext());
        this.k = textView3;
        textView3.setId(generateViewId());
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(5, this.j.getId());
        layoutParams5.addRule(3, this.j.getId());
        layoutParams5.topMargin = u0.a(getContext(), 4.0f);
        layoutParams5.rightMargin = u0.a(getContext(), 36.0f);
        this.k.setGravity(16);
        this.k.setLayoutParams(layoutParams5);
        this.k.setTextSize(8.0f);
        this.k.setTextColor(-10066330);
        this.k.setEllipsize(truncateAt);
        this.k.setMarqueeRepeatLimit(-1);
        this.k.setSelected(true);
        this.k.setSingleLine(true);
        this.k.setText(this.f27948d.getAppDesc());
        relativeLayout.addView(this.j);
        relativeLayout.addView(this.k);
        addView(this.f27952h);
        addView(this.f27951g);
        addView(this.f27950f);
        addView(relativeLayout);
        b();
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("adtp", Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SKIP_BUFFER_LIMIT));
        if (TextUtils.isEmpty(this.f27948d.getBidToken())) {
            eVar.a(CampaignEx.JSON_KEY_HB, 0);
        } else {
            eVar.a(CampaignEx.JSON_KEY_HB, 1);
        }
        a1.a(this, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(true, this.f27948d.getBidToken(), eVar, this.f27948d, this.f27946b).o(), this.f27948d.getLocalAllowTrackClick());
        setOnClickListener(this.f27962t);
    }

    private void e() {
        int iA = u0.a(getContext(), 4.0f);
        this.f27950f = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(u0.a(getContext(), 50.0f), u0.a(getContext(), 50.0f));
        layoutParams.addRule(9);
        this.f27950f.setId(generateViewId());
        this.f27950f.setLayoutParams(layoutParams);
        this.f27950f.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.f27950f.setPadding(iA, iA, iA, iA);
        a(this.f27948d.getIconUrl(), false);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(1, this.f27950f.getId());
        layoutParams2.addRule(6, this.f27950f.getId());
        layoutParams2.addRule(8, this.f27950f.getId());
        layoutParams2.leftMargin = u0.a(getContext(), 8.0f);
        layoutParams2.rightMargin = u0.a(getContext(), 8.0f);
        relativeLayout.setLayoutParams(layoutParams2);
        relativeLayout.setGravity(16);
        TextView textView = new TextView(getContext());
        this.j = textView;
        textView.setId(generateViewId());
        this.j.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.j.setGravity(16);
        this.j.setTextSize(12.0f);
        this.j.setSelected(true);
        TextView textView2 = this.j;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.MARQUEE;
        textView2.setEllipsize(truncateAt);
        this.j.setMarqueeRepeatLimit(-1);
        this.j.setSingleLine(true);
        this.j.setTextColor(-16777216);
        this.j.setText(this.f27948d.getAppName());
        TextView textView3 = new TextView(getContext());
        this.k = textView3;
        textView3.setId(generateViewId());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(5, this.j.getId());
        layoutParams3.addRule(3, this.j.getId());
        layoutParams3.topMargin = u0.a(getContext(), 4.0f);
        layoutParams3.rightMargin = u0.a(getContext(), 36.0f);
        this.k.setGravity(16);
        this.k.setLayoutParams(layoutParams3);
        this.k.setTextSize(8.0f);
        this.k.setTextColor(-10066330);
        this.k.setEllipsize(truncateAt);
        this.k.setMarqueeRepeatLimit(-1);
        this.k.setSelected(true);
        this.k.setSingleLine(true);
        this.k.setText(this.f27948d.getAppDesc());
        relativeLayout.addView(this.j);
        relativeLayout.addView(this.k);
        setBackgroundResource(getResources().getIdentifier("mbridge_shape_corners_bg", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
        addView(this.f27950f);
        addView(relativeLayout);
        b();
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("adtp", Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SKIP_BUFFER_LIMIT));
        if (TextUtils.isEmpty(this.f27948d.getBidToken())) {
            eVar.a(CampaignEx.JSON_KEY_HB, 0);
        } else {
            eVar.a(CampaignEx.JSON_KEY_HB, 1);
        }
        a1.a(this, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(true, this.f27948d.getBidToken(), eVar, this.f27948d, this.f27946b).o(), this.f27948d.getLocalAllowTrackClick());
        setOnClickListener(this.f27962t);
    }

    private void f() {
        int iA = u0.a(getContext(), 4.0f);
        this.f27950f = new ImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(u0.a(getContext(), 28.0f), u0.a(getContext(), 28.0f));
        layoutParams.addRule(9);
        this.f27950f.setId(generateViewId());
        this.f27950f.setLayoutParams(layoutParams);
        this.f27950f.setPadding(iA, iA, iA, iA);
        this.f27950f.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        a(this.f27948d.getIconUrl(), false);
        TextView textView = new TextView(getContext());
        this.j = textView;
        textView.setId(generateViewId());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(1, this.f27950f.getId());
        layoutParams2.addRule(6, this.f27950f.getId());
        layoutParams2.addRule(8, this.f27950f.getId());
        layoutParams2.leftMargin = u0.a(getContext(), 4.0f);
        layoutParams2.rightMargin = u0.a(getContext(), 40.0f);
        this.j.setLayoutParams(layoutParams2);
        this.j.setGravity(16);
        this.j.setTextSize(10.0f);
        this.j.setSelected(true);
        this.j.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        this.j.setMarqueeRepeatLimit(-1);
        this.j.setSingleLine(true);
        this.j.setTextColor(-16777216);
        this.j.setText(this.f27948d.getAppName());
        setBackgroundResource(getResources().getIdentifier("mbridge_shape_corners_bg", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
        addView(this.f27950f);
        addView(this.j);
        b();
        com.mbridge.msdk.foundation.same.report.metrics.e eVar = new com.mbridge.msdk.foundation.same.report.metrics.e();
        eVar.a("adtp", Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_SKIP_BUFFER_LIMIT));
        if (TextUtils.isEmpty(this.f27948d.getBidToken())) {
            eVar.a(CampaignEx.JSON_KEY_HB, 0);
        } else {
            eVar.a(CampaignEx.JSON_KEY_HB, 1);
        }
        a1.a(this, com.mbridge.msdk.foundation.same.report.metrics.d.b().a(true, this.f27948d.getBidToken(), eVar, this.f27948d, this.f27946b).o(), this.f27948d.getLocalAllowTrackClick());
        setOnClickListener(this.f27962t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        TextView textView = this.f27954l;
        if (textView != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = u0.a(getContext(), 16.0f);
            layoutParams.height = u0.a(getContext(), 16.0f);
            this.f27954l.setLayoutParams(layoutParams);
            this.f27954l.setText("");
            this.f27954l.setSelected(true);
            this.f27954l.setBackgroundResource(getResources().getIdentifier("mbridge_splash_popview_close", "drawable", com.mbridge.msdk.foundation.controller.c.m().h()));
        }
    }

    private void a() {
        if (this.f27948d == null) {
            return;
        }
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        int i7 = this.f27947c;
        if (i7 == 1) {
            c();
            return;
        }
        if (i7 == 2) {
            f();
        } else if (i7 == 3) {
            e();
        } else {
            if (i7 != 4) {
                return;
            }
            d();
        }
    }

    private void a(String str, boolean z3) {
        com.mbridge.msdk.foundation.same.image.b.a(com.mbridge.msdk.foundation.controller.c.m().d()).a(str, new b(z3));
    }

    public void a(CampaignEx campaignEx) {
        if (this.f27958p == null) {
            com.mbridge.msdk.click.a aVar = new com.mbridge.msdk.click.a(com.mbridge.msdk.foundation.controller.c.m().d(), this.f27946b);
            this.f27958p = aVar;
            aVar.a(this.f27959q);
        }
        campaignEx.setCampaignUnitId(this.f27946b);
        this.f27958p.a(campaignEx);
        if (!campaignEx.isReportClick()) {
            campaignEx.setReportClick(true);
            com.mbridge.msdk.splash.report.a.a(com.mbridge.msdk.foundation.controller.c.m().d(), campaignEx);
        }
        com.mbridge.msdk.splash.middle.d dVar = this.f27949e;
        if (dVar != null) {
            dVar.a(new MBridgeIds(this.f27945a, this.f27946b));
            this.f27949e.a(new MBridgeIds(this.f27945a, this.f27946b), 6);
        }
    }

    public void b(CampaignEx campaignEx) {
        com.mbridge.msdk.splash.report.a.a(campaignEx, this.f27946b);
    }

    public BaseSplashPopView(Context context) {
        super(context);
        this.f27947c = 1;
        this.f27955m = -1;
        this.f27956n = new Handler();
        this.f27957o = false;
        this.f27959q = new a();
        this.f27960r = new e();
        this.f27961s = new f();
        this.f27962t = new g();
        this.f27963u = new h();
        this.f27947c = 1;
        p0.c("MBSplashPopView", "Please call setPopViewType() to init.");
    }

    public BaseSplashPopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27947c = 1;
        this.f27955m = -1;
        this.f27956n = new Handler();
        this.f27957o = false;
        this.f27959q = new a();
        this.f27960r = new e();
        this.f27961s = new f();
        this.f27962t = new g();
        this.f27963u = new h();
        this.f27947c = 1;
        p0.c("MBSplashPopView", "Please call setPopViewType() to init.");
    }

    public BaseSplashPopView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f27947c = 1;
        this.f27955m = -1;
        this.f27956n = new Handler();
        this.f27957o = false;
        this.f27959q = new a();
        this.f27960r = new e();
        this.f27961s = new f();
        this.f27962t = new g();
        this.f27963u = new h();
        this.f27947c = 1;
        p0.c("MBSplashPopView", "Please call setPopViewType() to init.");
    }

    public BaseSplashPopView(Context context, AttributeSet attributeSet, int i7, int i9) {
        super(context, attributeSet, i7, i9);
        this.f27947c = 1;
        this.f27955m = -1;
        this.f27956n = new Handler();
        this.f27957o = false;
        this.f27959q = new a();
        this.f27960r = new e();
        this.f27961s = new f();
        this.f27962t = new g();
        this.f27963u = new h();
        this.f27947c = 1;
        p0.c("MBSplashPopView", "Please call setPopViewType() to init.");
    }
}
