package com.applovin.impl;

import a5.RunnableC0701a;
import android.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.applovin.creative.MaxCreativeDebuggerActivity;
import com.applovin.creative.MaxCreativeDebuggerDisplayedAdActivity;
import com.applovin.impl.AbstractC1089d;
import com.applovin.impl.h1;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1133z0 implements h1.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static WeakReference f16397m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final AtomicBoolean f16398n = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f16399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f16400b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1131y0 f16403e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h1 f16405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private t6 f16406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16407i;
    private boolean j;
    private long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f16408l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f16401c = new ArrayList(10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f16402d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private WeakReference f16404f = new WeakReference(null);

    /* JADX INFO: renamed from: com.applovin.impl.z0$a */
    public class a extends AbstractC1085b {
        public a() {
        }

        @Override // com.applovin.impl.AbstractC1085b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof MaxCreativeDebuggerActivity) {
                com.applovin.impl.sdk.o.g("AppLovinSdk", "Started Creative Debugger");
                if (!C1133z0.this.h() || C1133z0.f16397m.get() != activity) {
                    MaxCreativeDebuggerActivity maxCreativeDebuggerActivity = (MaxCreativeDebuggerActivity) activity;
                    WeakReference unused = C1133z0.f16397m = new WeakReference(maxCreativeDebuggerActivity);
                    maxCreativeDebuggerActivity.a(C1133z0.this.f16403e, C1133z0.this.f16399a.e());
                }
                C1133z0.f16398n.set(false);
            }
        }

        @Override // com.applovin.impl.AbstractC1085b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (activity instanceof MaxCreativeDebuggerActivity) {
                com.applovin.impl.sdk.o.g("AppLovinSdk", "Creative Debugger destroyed");
                WeakReference unused = C1133z0.f16397m = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.z0$b */
    public class b implements AbstractC1089d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f16410a;

        public b(Object obj) {
            this.f16410a = obj;
        }

        @Override // com.applovin.impl.AbstractC1089d.b
        public void a(MaxCreativeDebuggerDisplayedAdActivity maxCreativeDebuggerDisplayedAdActivity) {
            maxCreativeDebuggerDisplayedAdActivity.a(new l1(this.f16410a, C1133z0.this.f16399a.I().b()), C1133z0.this.f16399a);
            C1133z0.f16398n.set(false);
        }
    }

    public C1133z0(com.applovin.impl.sdk.k kVar) {
        this.f16399a = kVar;
        Context contextO = com.applovin.impl.sdk.k.o();
        this.f16400b = contextO;
        this.f16403e = new C1131y0(contextO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        this.f16407i = 0;
    }

    private void m() {
        this.f16399a.e().a(new a());
    }

    public void k() {
        h1 h1Var = this.f16405g;
        if (h1Var != null) {
            h1Var.b();
        }
    }

    public void l() {
        if (g()) {
            this.j = ((Boolean) this.f16399a.a(l4.f14507j1)).booleanValue();
            if (this.f16405g == null) {
                this.f16405g = new h1(this.f16399a, this);
            }
            this.f16405g.a();
        }
    }

    public void n() {
        ArrayList arrayList;
        if (h() || !f16398n.compareAndSet(false, true)) {
            com.applovin.impl.sdk.o.h("AppLovinSdk", "Creative Debugger is already showing");
            return;
        }
        Object objA = this.f16399a.I().a();
        if (objA != null) {
            e(objA);
            return;
        }
        synchronized (this.f16402d) {
            arrayList = new ArrayList(this.f16401c);
        }
        this.f16403e.a(arrayList, this.f16399a);
        if (!this.f16408l) {
            m();
            this.f16408l = true;
        }
        com.applovin.impl.sdk.o.g("AppLovinSdk", "Starting Creative Debugger...");
        AbstractC1089d.a(this.f16400b, MaxCreativeDebuggerActivity.class);
    }

    private void e(Object obj) {
        com.applovin.impl.sdk.o.g("AppLovinSdk", "Starting Creative Debugger for current fullscreen ad...");
        AbstractC1089d.a(this.f16400b, MaxCreativeDebuggerDisplayedAdActivity.class, this.f16399a.e(), new b(obj));
    }

    private Drawable f() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.rgb(5, 131, 170));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(Color.rgb(2, 98, 127));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        return stateListDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h() {
        WeakReference weakReference = f16397m;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        long seconds = TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime() - this.k);
        if (this.k == 0 || seconds < 10) {
            return;
        }
        this.f16399a.E().a(y1.f16321d, "showingMediationDebuggerFromHoldingCreativeDebuggerButton");
        this.f16399a.X0();
    }

    @Override // com.applovin.impl.h1.a
    public void b() {
        if (this.f16407i == 0) {
            this.f16406h = t6.a(TimeUnit.SECONDS.toMillis(3L), this.f16399a, new Y0(this, 0));
        }
        int i7 = this.f16407i;
        if (i7 % 2 == 0) {
            this.f16407i = i7 + 1;
        }
    }

    public boolean g() {
        return ((Boolean) this.f16399a.a(l4.f14500i1)).booleanValue() && this.f16399a.n0().isCreativeDebuggerEnabled();
    }

    private boolean c(Object obj) {
        MaxAdFormat format;
        if (obj instanceof com.applovin.impl.sdk.ad.b) {
            format = ((com.applovin.impl.sdk.ad.b) obj).getAdZone().d();
        } else {
            format = obj instanceof q2 ? ((q2) obj).getFormat() : null;
        }
        return format != null && format.isFullscreenAd();
    }

    public void d(Object obj) {
        if (g() && obj != null) {
            if (!l3.a(obj) || c(obj)) {
                if (l3.b(obj) && c(obj)) {
                    return;
                }
                synchronized (this.f16402d) {
                    try {
                        this.f16401c.add(0, new l1(obj, System.currentTimeMillis()));
                        if (this.f16401c.size() > 10) {
                            this.f16401c.remove(r6.size() - 1);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (g() && this.f16404f.get() == null && !h()) {
            Activity activityB = this.f16399a.e().b();
            if (activityB == null) {
                this.f16399a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.f16399a.O().b("AppLovinSdk", "Failed to display Creative Debugger button");
                    return;
                }
                return;
            }
            View viewFindViewById = activityB.findViewById(R.id.content);
            if (viewFindViewById instanceof FrameLayout) {
                final FrameLayout frameLayout = (FrameLayout) viewFindViewById;
                final View viewA = a(frameLayout, activityB);
                frameLayout.addView(viewA);
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(150L);
                viewA.startAnimation(alphaAnimation);
                ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.applovin.impl.Z0
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        this.f13493a.a(viewA, frameLayout);
                    }
                };
                viewTreeObserver.addOnGlobalLayoutListener(onGlobalLayoutListener);
                AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC0701a(this, viewA, frameLayout, viewTreeObserver, onGlobalLayoutListener, 3), TimeUnit.SECONDS.toMillis(5L));
                this.f16404f = new WeakReference(viewA);
            }
        }
    }

    @Override // com.applovin.impl.h1.a
    public void a() {
        int i7 = this.f16407i;
        if (i7 % 2 == 1) {
            this.f16407i = i7 + 1;
        }
        if (this.f16407i / 2 == 2) {
            AppLovinSdkUtils.runOnUiThread(new Y0(this, 2));
            this.f16407i = 0;
            this.f16406h.a();
        }
    }

    private void b(View view, FrameLayout frameLayout) {
        if (this.j) {
            view.setOnTouchListener(null);
            this.k = 0L;
        }
        frameLayout.removeView(view);
        this.f16404f = new WeakReference(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view, FrameLayout frameLayout) {
        if (view.getParent() != null || this.f16404f.get() == null) {
            return;
        }
        frameLayout.addView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view, FrameLayout frameLayout, ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (this.k > 0 && this.j) {
            view.setVisibility(4);
        } else {
            b(view, frameLayout);
        }
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    public String b(Object obj) {
        JSONObject jSONObjectA;
        if (obj instanceof com.applovin.impl.sdk.ad.b) {
            return ((com.applovin.impl.sdk.ad.b) obj).getOriginalFullResponse().toString();
        }
        if (!(obj instanceof q2)) {
            return null;
        }
        String strE = ((q2) obj).E();
        return (!l3.b(obj) || (jSONObjectA = new C1101j(strE, this.f16399a).a()) == null) ? strE : jSONObjectA.toString();
    }

    private View a(final FrameLayout frameLayout, Activity activity) {
        View view;
        int iDpToPx = AppLovinSdkUtils.dpToPx(activity, 40);
        int i7 = iDpToPx / 10;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDpToPx, iDpToPx, 8388629);
        layoutParams.setMargins(i7, i7, i7, i7);
        try {
            ImageButton imageButton = new ImageButton(activity);
            imageButton.setImageDrawable(activity.getResources().getDrawable(com.applovin.sdk.R.drawable.applovin_ic_white_small));
            imageButton.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageButton.setPadding(i7, i7, i7, i7 * 2);
            view = imageButton;
        } catch (Throwable unused) {
            Button button = new Button(activity);
            button.setText("ⓘ");
            button.setTextColor(-1);
            button.setAllCaps(false);
            button.setTextSize(2, 20.0f);
            button.setPadding(0, 0, 0, 0);
            view = button;
        }
        view.setLayoutParams(layoutParams);
        view.setBackground(f());
        if (this.j) {
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.applovin.impl.X0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.f13482a.a(frameLayout, view2, motionEvent);
                }
            });
        } else {
            view.setOnClickListener(new Q(this, 2));
        }
        if (AbstractC1104k0.d()) {
            view.setElevation(AppLovinSdkUtils.dpToPx(activity, 5));
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(FrameLayout frameLayout, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.k = SystemClock.elapsedRealtime();
            AppLovinSdkUtils.runOnUiThreadDelayed(new Y0(this, 1), TimeUnit.SECONDS.toMillis(10L));
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (view.getVisibility() == 0) {
                this.k = 0L;
                n();
            } else {
                b(view, frameLayout);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.Serializable, java.lang.Object[]] */
    public void a(l1 l1Var, Context context, boolean z3) {
        Object objA = l1Var.a();
        String strA = a(l1Var);
        n2 n2Var = new n2();
        if (z3) {
            n2Var.b("Please describe the issue you had with this ad:\n\n\n\n");
        }
        n2Var.b(strA);
        String strB = this.f16399a.z().b(objA);
        if (strB != null) {
            n2Var.a("\nBid Response:\n");
            n2Var.a(strB);
        }
        Intent intentCreateChooser = Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.SUBJECT", objA instanceof com.applovin.impl.sdk.ad.b ? "AppLovin Ad Report" : "MAX Ad Report").putExtra("android.intent.extra.TEXT", n2Var.toString()).setPackage(null), "Share Ad Report");
        if (z3) {
            try {
                Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("mailto:")).putExtra("android.intent.extra.SUBJECT", objA instanceof com.applovin.impl.sdk.ad.b ? "AppLovin Ad Report" : "MAX Ad Report").putExtra("android.intent.extra.TEXT", n2Var.toString()).setPackage("com.google.android.gm");
                String str = this.f16399a.n0().getExtraParameters().get("creative_debugger_email_recipients");
                if (StringUtils.isValidString(str)) {
                    intent.putExtra("android.intent.extra.EMAIL", (Serializable) CollectionUtils.explode(str).toArray());
                }
                context.startActivity(intent);
                return;
            } catch (ActivityNotFoundException unused) {
                context.startActivity(intentCreateChooser);
                return;
            }
        }
        context.startActivity(intentCreateChooser);
    }

    public String a(l1 l1Var) {
        Object objA = l1Var.a();
        n2 n2Var = new n2();
        n2Var.b("Ad Info:\n");
        if (objA instanceof com.applovin.impl.sdk.ad.b) {
            com.applovin.impl.sdk.ad.b bVar = (com.applovin.impl.sdk.ad.b) objA;
            n2Var.a(AndroidInitializeBoldSDK.MSG_NETWORK, "APPLOVIN").a(bVar).b(bVar);
        } else if (objA instanceof q2) {
            n2Var.a((q2) objA);
        }
        n2Var.a(this.f16399a);
        n2Var.a("Epoch Timestamp (ms)", Long.valueOf(l1Var.b()));
        n2Var.a("\nDebug Info:\n").a("Platform", "fireos".equals(this.f16399a.B().x()) ? "Fire OS" : "Android").a("AppLovin SDK Version", AppLovinSdk.VERSION).a("Plugin Version", this.f16399a.a(l4.f14272B3)).a("App Package Name", this.f16400b.getPackageName()).a("Device", Build.BRAND + " " + Build.MODEL + " (" + Build.DEVICE + ")").a("OS Version", Build.VERSION.RELEASE).a("AppLovin Random Token", this.f16399a.h0()).a("Ad Review Version", C1099i.b()).a(a(objA)).a("User ID", this.f16399a.w0().e() != null ? this.f16399a.w0().e() : "None").a("MD", this.f16399a.a(l4.f14580t));
        return n2Var.toString();
    }

    private Bundle a(Object obj) {
        this.f16399a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f16399a.O().a("CreativeDebuggerService", "Retrieving Ad Review info for ad: " + obj);
        }
        String strA = a7.a(obj);
        Bundle bundleA = this.f16399a.j().a(strA);
        this.f16399a.O();
        if (com.applovin.impl.sdk.o.a()) {
            Z1.a.y("Serve id: ", strA, this.f16399a.O(), "CreativeDebuggerService");
        }
        this.f16399a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f16399a.O().a("CreativeDebuggerService", "Public data: " + bundleA);
        }
        if (bundleA == null) {
            return null;
        }
        for (String str : bundleA.keySet()) {
            Object obj2 = bundleA.get(str);
            bundleA.remove(str);
            BundleUtils.put(StringUtils.toHumanReadableString(str), obj2, bundleA);
        }
        return bundleA;
    }
}
