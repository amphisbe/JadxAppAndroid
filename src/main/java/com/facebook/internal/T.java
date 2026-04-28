package com.facebook.internal;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.autofill.AutofillManager;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.formal.shortsky.R;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.unity3d.services.core.di.ServiceProvider;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public class T extends Dialog {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static volatile int f19660m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f19661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f19662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public N f19663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public S f19664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ProgressDialog f19665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f19666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FrameLayout f19667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final P f19668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f19669i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WindowManager.LayoutParams f19670l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(androidx.fragment.app.N n10, String str, Bundle bundle, com.facebook.login.D d9, N n11) {
        Uri uriB;
        super(n10, f19660m);
        AbstractC3003j.l();
        this.f19662b = "fbconnect://success";
        bundle = bundle == null ? new Bundle() : bundle;
        String str2 = L.A(n10) ? "fbconnect://chrome_os_success" : "fbconnect://success";
        this.f19662b = str2;
        bundle.putString("redirect_uri", str2);
        bundle.putString("display", "touch");
        bundle.putString("client_id", com.facebook.v.b());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{"17.0.1"}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(locale, format, *args)");
        bundle.putString(ServiceProvider.NAMED_SDK, str3);
        this.f19663c = n11;
        if (Intrinsics.areEqual(str, "share") && bundle.containsKey("media")) {
            this.f19668h = new P(this, str, bundle);
            return;
        }
        if (Q.f19659a[d9.ordinal()] == 1) {
            uriB = L.b(L.s(), "oauth/authorize", bundle);
        } else {
            uriB = L.b(L.q(), com.facebook.v.d() + "/dialog/" + ((Object) str), bundle);
        }
        this.f19661a = uriB.toString();
    }

    public static int a(int i7, float f5, int i9, int i10) {
        int i11 = (int) (i7 / f5);
        return (int) (((double) i7) * (i11 <= i9 ? 1.0d : i11 >= i10 ? 0.5d : ((((double) (i10 - i11)) / ((double) (i10 - i9))) * 0.5d) + 0.5d));
    }

    public static final void b(androidx.fragment.app.N n10) {
        if (n10 == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = n10.getPackageManager().getApplicationInfo(n10.getPackageName(), 128);
            if ((applicationInfo == null ? null : applicationInfo.metaData) != null && f19660m == 0) {
                int i7 = applicationInfo.metaData.getInt("com.facebook.sdk.WebDialogTheme");
                if (i7 == 0) {
                    i7 = R.style.com_facebook_activity_theme;
                }
                f19660m = i7;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public Bundle c(String str) {
        Uri uri = Uri.parse(str);
        Bundle bundleI = L.I(uri.getQuery());
        bundleI.putAll(L.I(uri.getFragment()));
        return bundleI;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.f19663c == null || this.f19669i) {
            return;
        }
        e(new com.facebook.r());
    }

    public final void d() {
        Object systemService = getContext().getSystemService("window");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
        }
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i7 = displayMetrics.widthPixels;
        int i9 = displayMetrics.heightPixels;
        int i10 = i7 < i9 ? i7 : i9;
        if (i7 < i9) {
            i7 = i9;
        }
        int iMin = Math.min(a(i10, displayMetrics.density, 480, 800), displayMetrics.widthPixels);
        int iMin2 = Math.min(a(i7, displayMetrics.density, 800, TTVideoEngineInterface.PLAYER_OPTION_ENABLE_BOX_DEMUXER), displayMetrics.heightPixels);
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setLayout(iMin, iMin2);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        ProgressDialog progressDialog;
        S s3 = this.f19664d;
        if (s3 != null) {
            s3.stopLoading();
        }
        if (!this.j && (progressDialog = this.f19665e) != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        super.dismiss();
    }

    public final void e(Exception exc) {
        if (this.f19663c == null || this.f19669i) {
            return;
        }
        this.f19669i = true;
        com.facebook.p pVar = exc instanceof com.facebook.p ? (com.facebook.p) exc : new com.facebook.p(exc);
        N n10 = this.f19663c;
        if (n10 != null) {
            n10.c(null, pVar);
        }
        dismiss();
    }

    public final void f(int i7) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        S s3 = new S(getContext());
        this.f19664d = s3;
        s3.setVerticalScrollBarEnabled(false);
        S s5 = this.f19664d;
        if (s5 != null) {
            s5.setHorizontalScrollBarEnabled(false);
        }
        S s10 = this.f19664d;
        if (s10 != null) {
            s10.setWebViewClient(new A7.c(this));
        }
        S s11 = this.f19664d;
        WebSettings settings = s11 == null ? null : s11.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        S s12 = this.f19664d;
        if (s12 != null) {
            String str = this.f19661a;
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            s12.loadUrl(str);
        }
        S s13 = this.f19664d;
        if (s13 != null) {
            s13.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        S s14 = this.f19664d;
        if (s14 != null) {
            s14.setVisibility(4);
        }
        S s15 = this.f19664d;
        WebSettings settings2 = s15 == null ? null : s15.getSettings();
        if (settings2 != null) {
            settings2.setSavePassword(false);
        }
        S s16 = this.f19664d;
        WebSettings settings3 = s16 != null ? s16.getSettings() : null;
        if (settings3 != null) {
            settings3.setSaveFormData(false);
        }
        S s17 = this.f19664d;
        if (s17 != null) {
            s17.setFocusable(true);
        }
        S s18 = this.f19664d;
        if (s18 != null) {
            s18.setFocusableInTouchMode(true);
        }
        S s19 = this.f19664d;
        if (s19 != null) {
            s19.setOnTouchListener(new com.applovin.impl.adview.q(2));
        }
        linearLayout.setPadding(i7, i7, i7, i7);
        linearLayout.addView(this.f19664d);
        linearLayout.setBackgroundColor(-872415232);
        FrameLayout frameLayout = this.f19667g;
        if (frameLayout == null) {
            return;
        }
        frameLayout.addView(linearLayout);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        WindowManager.LayoutParams layoutParams;
        WindowManager.LayoutParams attributes;
        this.j = false;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
        if (autofillManager != null && autofillManager.isAutofillSupported() && autofillManager.isEnabled() && (layoutParams = this.f19670l) != null) {
            if ((layoutParams == null ? null : layoutParams.token) == null) {
                if (layoutParams != null) {
                    Activity ownerActivity = getOwnerActivity();
                    Window window = ownerActivity == null ? null : ownerActivity.getWindow();
                    layoutParams.token = (window == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                }
                WindowManager.LayoutParams layoutParams2 = this.f19670l;
                Intrinsics.stringPlus("Set token on onAttachedToWindow(): ", layoutParams2 != null ? layoutParams2.token : null);
                com.facebook.v vVar = com.facebook.v.f19952a;
            }
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.f19665e = progressDialog;
        progressDialog.requestWindowFeature(1);
        ProgressDialog progressDialog2 = this.f19665e;
        if (progressDialog2 != null) {
            progressDialog2.setMessage(getContext().getString(R.string.com_facebook_loading));
        }
        ProgressDialog progressDialog3 = this.f19665e;
        if (progressDialog3 != null) {
            progressDialog3.setCanceledOnTouchOutside(false);
        }
        ProgressDialog progressDialog4 = this.f19665e;
        if (progressDialog4 != null) {
            progressDialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.facebook.internal.M
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    T this$0 = this.f19650a;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    this$0.cancel();
                }
            });
        }
        requestWindowFeature(1);
        this.f19667g = new FrameLayout(getContext());
        d();
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(16);
        }
        ImageView imageView = new ImageView(getContext());
        this.f19666f = imageView;
        imageView.setOnClickListener(new B4.e(this, 3));
        Drawable drawable = getContext().getResources().getDrawable(2131165413);
        ImageView imageView2 = this.f19666f;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
        ImageView imageView3 = this.f19666f;
        if (imageView3 != null) {
            imageView3.setVisibility(4);
        }
        if (this.f19661a != null) {
            ImageView imageView4 = this.f19666f;
            if (imageView4 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            f((imageView4.getDrawable().getIntrinsicWidth() / 2) + 1);
        }
        FrameLayout frameLayout = this.f19667g;
        if (frameLayout != null) {
            frameLayout.addView(this.f19666f, new ViewGroup.LayoutParams(-2, -2));
        }
        FrameLayout frameLayout2 = this.f19667g;
        if (frameLayout2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        setContentView(frameLayout2);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.j = true;
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i7, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (i7 == 4) {
            S s3 = this.f19664d;
            if (s3 != null && Intrinsics.areEqual(Boolean.valueOf(s3.canGoBack()), Boolean.TRUE)) {
                S s5 = this.f19664d;
                if (s5 == null) {
                    return true;
                }
                s5.goBack();
                return true;
            }
            cancel();
        }
        return super.onKeyDown(i7, event);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        P p7 = this.f19668h;
        if (p7 != null) {
            if ((p7 == null ? null : p7.getStatus()) == AsyncTask.Status.PENDING) {
                if (p7 != null) {
                    p7.execute(new Void[0]);
                }
                ProgressDialog progressDialog = this.f19665e;
                if (progressDialog == null) {
                    return;
                }
                progressDialog.show();
                return;
            }
        }
        d();
    }

    @Override // android.app.Dialog
    public final void onStop() {
        P p7 = this.f19668h;
        if (p7 != null) {
            p7.cancel(true);
            ProgressDialog progressDialog = this.f19665e;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.token == null) {
            this.f19670l = params;
        }
        super.onWindowAttributesChanged(params);
    }
}
