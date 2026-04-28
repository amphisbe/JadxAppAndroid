package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.applovin.impl.C1114p0;
import com.applovin.impl.C1116q0;
import com.applovin.impl.C1119s0;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinCmpError;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.applovin.sdk.R;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.applovin.impl.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1123u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f16033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f16035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f16036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C1116q0 f16037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C1114p0.c f16038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C1116q0 f16039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Dialog f16040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C1114p0.b f16041i = new C1114p0.b();
    private final AbstractC1085b j = new a();

    /* JADX INFO: renamed from: com.applovin.impl.u0$a */
    public class a extends AbstractC1085b {
        public a() {
        }

        @Override // com.applovin.impl.AbstractC1085b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            super.onActivityResumed(activity);
            if ((activity instanceof AppLovinWebViewActivity) || C1123u0.this.f16039g == null) {
                return;
            }
            if (C1123u0.this.f16040h != null) {
                C1123u0 c1123u0 = C1123u0.this;
                if (!AbstractC1089d.a(c1123u0.a(c1123u0.f16040h))) {
                    C1123u0.this.f16040h.dismiss();
                }
                C1123u0.this.f16040h = null;
            }
            C1116q0 c1116q0 = C1123u0.this.f16039g;
            C1123u0.this.f16039g = null;
            C1123u0 c1123u02 = C1123u0.this;
            c1123u02.a(c1123u02.f16037e, c1116q0, activity);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.u0$b */
    public class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1119s0 f16043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1116q0 f16044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f16045c;

        public b(C1119s0 c1119s0, C1116q0 c1116q0, Activity activity) {
            this.f16043a = c1119s0;
            this.f16044b = c1116q0;
            this.f16045c = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i7) {
            C1123u0.this.f16039g = null;
            C1123u0.this.f16040h = null;
            C1116q0 c1116q0A = C1123u0.this.a(this.f16043a.a());
            if (c1116q0A == null) {
                C1123u0.this.a("Destination state for TOS/PP alert is null");
                return;
            }
            C1123u0.this.a(this.f16044b, c1116q0A, this.f16045c);
            if (c1116q0A.c() != C1116q0.b.ALERT) {
                dialogInterface.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.u0$c */
    public class c extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Uri f16047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f16048b;

        public c(Uri uri, Activity activity) {
            this.f16047a = uri;
            this.f16048b = activity;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            a7.a(this.f16047a, this.f16048b, C1123u0.this.f16033a);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.u0$d */
    public class d extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Uri f16050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f16051b;

        public d(Uri uri, Activity activity) {
            this.f16050a = uri;
            this.f16051b = activity;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            a7.a(this.f16050a, this.f16051b, C1123u0.this.f16033a);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.u0$e */
    public class e implements CmpServiceImpl.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1116q0 f16053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f16054b;

        public e(C1116q0 c1116q0, Activity activity) {
            this.f16053a = c1116q0;
            this.f16054b = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.e
        public void a(AppLovinCmpError appLovinCmpError) {
            C1123u0.this.f16041i.a(appLovinCmpError);
            C1123u0.this.a(this.f16053a, this.f16054b, Boolean.valueOf(appLovinCmpError == null));
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.u0$f */
    public class f implements CmpServiceImpl.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1116q0 f16056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f16057b;

        public f(C1116q0 c1116q0, Activity activity) {
            this.f16056a = c1116q0;
            this.f16057b = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.e
        public void a(AppLovinCmpError appLovinCmpError) {
            C1123u0.this.f16041i.a(appLovinCmpError);
            C1123u0.this.a(this.f16056a, this.f16057b, Boolean.valueOf(appLovinCmpError == null));
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.u0$g */
    public class g implements CmpServiceImpl.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1116q0 f16059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f16060b;

        public g(C1116q0 c1116q0, Activity activity) {
            this.f16059a = c1116q0;
            this.f16060b = activity;
        }

        @Override // com.applovin.impl.privacy.cmp.CmpServiceImpl.f
        public void a(AppLovinCmpError appLovinCmpError) {
            if (appLovinCmpError != null) {
                C1123u0.this.f16041i.a(appLovinCmpError);
            } else {
                C1123u0.this.f16041i.c();
            }
            C1123u0.this.b(this.f16059a, this.f16060b);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.u0$h */
    public class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C1116q0 f16062a;

        public h(C1116q0 c1116q0) {
            this.f16062a = c1116q0;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1123u0 c1123u0 = C1123u0.this;
            c1123u0.a(c1123u0.f16037e, this.f16062a, C1123u0.this.f16033a.u0());
        }
    }

    public C1123u0(com.applovin.impl.sdk.k kVar) {
        this.f16033a = kVar;
        this.f16034b = ((Integer) kVar.a(l4.f14587t6)).intValue();
    }

    private void c(C1116q0 c1116q0, Activity activity) {
        AppLovinSdkUtils.runOnUiThread(new F0.F(21, this, c1116q0, activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(C1116q0 c1116q0, Activity activity) {
        a(c1116q0, activity, (Boolean) null);
    }

    private void b() {
        this.f16035c = null;
        this.f16037e = null;
        this.f16033a.e().b(this.j);
        C1114p0.c cVar = this.f16038f;
        if (cVar != null) {
            cVar.a(this.f16041i);
            this.f16038f = null;
        }
        this.f16041i = new C1114p0.b();
    }

    public void a(Activity activity, C1114p0.c cVar) {
        a(C1116q0.a.IS_AL_GDPR.b(), activity, cVar);
    }

    public void a(int i7, Activity activity, C1114p0.c cVar) {
        if (this.f16035c != null) {
            this.f16033a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f16033a.O().a("ConsentFlowStateMachine", "Unable to start states: " + this.f16035c);
            }
            this.f16033a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f16033a.O().a("ConsentFlowStateMachine", "Consent flow already in progress for states: " + this.f16035c);
            }
            cVar.a(new C1114p0.b(new C1112o0(C1112o0.f15147d, "Consent flow is already in progress.")));
            return;
        }
        List listA = AbstractC1125v0.a(this.f16033a);
        this.f16035c = listA;
        this.f16036d = String.valueOf(listA);
        this.f16038f = cVar;
        C1116q0 c1116q0A = a(i7);
        this.f16033a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f16033a.O().a("ConsentFlowStateMachine", "Starting consent flow with states: " + this.f16035c + "\nInitial state: " + c1116q0A);
        }
        com.applovin.impl.sdk.k.a(activity).a(this.j);
        a((C1116q0) null, c1116q0A, activity);
    }

    public boolean a() {
        return this.f16035c != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(C1116q0 c1116q0, Activity activity, Boolean bool) {
        a(c1116q0, a(c1116q0.a(bool)), activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(C1116q0 c1116q0, C1116q0 c1116q02, Activity activity) {
        this.f16037e = c1116q0;
        c(c1116q02, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(C1116q0 c1116q0, final Activity activity) {
        SpannableString spannableString;
        if (c1116q0 == null) {
            a("Consent flow state is null");
            return;
        }
        this.f16033a.O();
        if (com.applovin.impl.sdk.o.a()) {
            this.f16033a.O().a("ConsentFlowStateMachine", "Transitioning to state: " + c1116q0);
        }
        if (c1116q0.c() == C1116q0.b.ALERT) {
            if (AbstractC1089d.a(activity)) {
                a(c1116q0);
                return;
            }
            this.f16033a.G().trackEvent("cf_start");
            C1117r0 c1117r0 = (C1117r0) c1116q0;
            this.f16039g = c1117r0;
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setCancelable(false);
            for (C1119s0 c1119s0 : c1117r0.d()) {
                b bVar = new b(c1119s0, c1116q0, activity);
                if (c1119s0.c() == C1119s0.a.POSITIVE) {
                    builder.setPositiveButton(c1119s0.d(), bVar);
                } else if (c1119s0.c() == C1119s0.a.NEGATIVE) {
                    builder.setNegativeButton(c1119s0.d(), bVar);
                } else {
                    builder.setNeutralButton(c1119s0.d(), bVar);
                }
            }
            String strF = c1117r0.f();
            if (StringUtils.isValidString(strF)) {
                spannableString = new SpannableString(strF);
                String strA = com.applovin.impl.sdk.k.a(R.string.applovin_terms_of_service_text);
                String strA2 = com.applovin.impl.sdk.k.a(R.string.applovin_privacy_policy_text);
                if (StringUtils.containsAtLeastOneSubstring(strF, Arrays.asList(strA, strA2))) {
                    Uri uriH = this.f16033a.y().h();
                    if (uriH != null) {
                        StringUtils.addLinks(spannableString, Pattern.compile(strA), new c(uriH, activity), true);
                    }
                    StringUtils.addLinks(spannableString, Pattern.compile(strA2), new d(this.f16033a.y().f(), activity), true);
                }
            } else {
                spannableString = null;
            }
            final AlertDialog alertDialogCreate = builder.setTitle(spannableString).setMessage(c1117r0.e()).create();
            alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.applovin.impl.P0
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    this.f13436a.a(alertDialogCreate, activity, dialogInterface);
                }
            });
            this.f16040h = alertDialogCreate;
            alertDialogCreate.show();
            this.f16041i.d();
            return;
        }
        if (c1116q0.c() == C1116q0.b.POST_ALERT) {
            if (this.f16033a.y().k() && this.f16033a.y().m()) {
                if (AbstractC1089d.a(activity)) {
                    a(c1116q0);
                    return;
                } else {
                    this.f16033a.t().loadCmp(activity, new e(c1116q0, activity));
                    return;
                }
            }
            a(c1116q0, activity, Boolean.FALSE);
            return;
        }
        if (c1116q0.c() == C1116q0.b.EVENT) {
            C1121t0 c1121t0 = (C1121t0) c1116q0;
            String strE = c1121t0.e();
            Map<String, ?> mapD = c1121t0.d();
            if (mapD == null) {
                mapD = new HashMap<>(1);
            }
            mapD.put("flow_type", "unified");
            this.f16033a.G().trackEvent(strE, mapD);
            b(c1121t0, activity);
            return;
        }
        if (c1116q0.c() == C1116q0.b.CMP_LOAD) {
            if (AbstractC1089d.a(activity)) {
                a(c1116q0);
                return;
            } else if (this.f16033a.y().m()) {
                this.f16033a.t().preloadCmp(activity);
                a(c1116q0, activity, Boolean.FALSE);
                return;
            } else {
                this.f16033a.t().loadCmp(activity, new f(c1116q0, activity));
                return;
            }
        }
        if (c1116q0.c() == C1116q0.b.CMP_SHOW) {
            if (AbstractC1089d.a(activity)) {
                a(c1116q0);
                return;
            }
            if (!this.f16033a.y().m()) {
                this.f16033a.G().trackEvent("cf_start");
            }
            this.f16033a.t().showCmp(activity, new g(c1116q0, activity));
            return;
        }
        if (c1116q0.c() == C1116q0.b.DECISION) {
            C1116q0.a aVarA = c1116q0.a();
            if (aVarA == C1116q0.a.IS_AL_GDPR) {
                a(c1116q0, activity, Boolean.valueOf(this.f16033a.y().k()));
                return;
            }
            if (aVarA == C1116q0.a.IS_ELIGIBLE_FOR_TERMS_AND_PRIVACY_POLICY_ALERT) {
                a(c1116q0, activity, Boolean.valueOf(!this.f16033a.z0() || ((Boolean) this.f16033a.a(n4.f15115r, Boolean.FALSE)).booleanValue()));
                return;
            } else {
                if (aVarA == C1116q0.a.HAS_TERMS_OF_SERVICE_URI) {
                    a(c1116q0, activity, Boolean.valueOf(this.f16033a.y().h() != null));
                    return;
                }
                a("Invalid consent flow decision type: " + aVarA);
                return;
            }
        }
        if (c1116q0.c() == C1116q0.b.REINIT) {
            b();
            return;
        }
        a("Invalid consent flow destination state: " + c1116q0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AlertDialog alertDialog, Activity activity, DialogInterface dialogInterface) {
        TextView textView = (TextView) alertDialog.findViewById(alertDialog.getContext().getResources().getIdentifier("android:id/alertTitle", null, null));
        textView.setLinkTextColor(textView.getCurrentTextColor());
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setMaxLines(this.f16034b);
        textView.setMinHeight(AppLovinSdkUtils.dpToPx(activity, 48));
    }

    private void a(C1116q0 c1116q0) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new h(c1116q0), TimeUnit.SECONDS.toMillis(1L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        g1.a(str, new Object[0]);
        this.f16033a.E().a(y1.f16351t0, str, CollectionUtils.hashMap("details", "Last started states: " + this.f16036d + "\nLast successful state: " + this.f16037e));
        C1114p0.b bVar = this.f16041i;
        if (bVar != null) {
            bVar.a(new C1112o0(C1112o0.f15148e, str));
        }
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C1116q0 a(int i7) {
        List<C1116q0> list = this.f16035c;
        if (list == null) {
            return null;
        }
        for (C1116q0 c1116q0 : list) {
            if (i7 == c1116q0.b()) {
                return c1116q0;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Activity a(Dialog dialog) {
        Context context = dialog.getContext();
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        if (baseContext instanceof Activity) {
            return (Activity) baseContext;
        }
        return null;
    }
}
