package com.facebook;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.internal.C2997d;
import com.facebook.login.C3019d;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import x0.C4584b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/CustomTabMainActivity;", "Landroid/app/Activity;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CustomTabMainActivity extends Activity {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f19398c = Intrinsics.stringPlus("CustomTabMainActivity", ".extra_action");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f19399d = Intrinsics.stringPlus("CustomTabMainActivity", ".extra_params");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f19400e = Intrinsics.stringPlus("CustomTabMainActivity", ".extra_chromePackage");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f19401f = Intrinsics.stringPlus("CustomTabMainActivity", ".extra_url");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f19402g = Intrinsics.stringPlus("CustomTabMainActivity", ".extra_targetApp");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f19403h = Intrinsics.stringPlus("CustomTabMainActivity", ".action_refresh");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f19404i = Intrinsics.stringPlus("CustomTabMainActivity", ".no_activity_exception");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f19405a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C2997d f19406b;

    public final void a(int i7, Intent intent) {
        Bundle bundle;
        C2997d c2997d = this.f19406b;
        if (c2997d != null) {
            C4584b.a(this).d(c2997d);
        }
        if (intent != null) {
            String stringExtra = intent.getStringExtra(f19401f);
            if (stringExtra != null) {
                Uri uri = Uri.parse(stringExtra);
                bundle = com.facebook.internal.L.I(uri.getQuery());
                bundle.putAll(com.facebook.internal.L.I(uri.getFragment()));
            } else {
                bundle = new Bundle();
            }
            com.facebook.internal.G g10 = com.facebook.internal.G.f19629a;
            Intent intent2 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "intent");
            Intent intentE = com.facebook.internal.G.e(intent2, bundle, null);
            if (intentE != null) {
                intent = intentE;
            }
            setResult(i7, intent);
        } else {
            com.facebook.internal.G g11 = com.facebook.internal.G.f19629a;
            Intent intent3 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent3, "intent");
            setResult(i7, com.facebook.internal.G.e(intent3, null, null));
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        String action;
        com.facebook.login.D d9;
        R0.G g10;
        boolean z3;
        Uri uriB;
        super.onCreate(bundle);
        if (Intrinsics.areEqual(CustomTabActivity.f19395b, getIntent().getAction())) {
            setResult(0);
            finish();
            return;
        }
        if (bundle != null || (action = getIntent().getStringExtra(f19398c)) == null) {
            return;
        }
        Bundle bundleExtra = getIntent().getBundleExtra(f19399d);
        String stringExtra = getIntent().getStringExtra(f19400e);
        String stringExtra2 = getIntent().getStringExtra(f19402g);
        com.facebook.login.D[] dArrValuesCustom = com.facebook.login.D.valuesCustom();
        int length = dArrValuesCustom.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                d9 = com.facebook.login.D.FACEBOOK;
                break;
            }
            d9 = dArrValuesCustom[i7];
            i7++;
            if (Intrinsics.areEqual(d9.f19798a, stringExtra2)) {
                break;
            }
        }
        if (m.f19934a[d9.ordinal()] == 1) {
            Intrinsics.checkNotNullParameter(action, "action");
            g10 = new com.facebook.internal.C(action, bundleExtra);
            if (bundleExtra == null) {
                bundleExtra = new Bundle();
            }
            Intrinsics.checkNotNullParameter(action, "action");
            if (Intrinsics.areEqual(action, "oauth")) {
                uriB = com.facebook.internal.L.b(com.facebook.internal.L.s(), "oauth/authorize", bundleExtra);
            } else {
                uriB = com.facebook.internal.L.b(com.facebook.internal.L.s(), v.d() + "/dialog/" + action, bundleExtra);
            }
            if (!Y4.a.b(g10)) {
                try {
                    Intrinsics.checkNotNullParameter(uriB, "<set-?>");
                    g10.f6803b = uriB;
                } catch (Throwable th) {
                    Y4.a.a(g10, th);
                }
            }
        } else {
            g10 = new R0.G(action, bundleExtra);
        }
        if (Y4.a.b(g10)) {
            z3 = false;
        } else {
            try {
                Intrinsics.checkNotNullParameter(this, "activity");
                ReentrantLock reentrantLock = C3019d.f19825d;
                reentrantLock.lock();
                o.r rVar = C3019d.f19824c;
                C3019d.f19824c = null;
                reentrantLock.unlock();
                o.m mVarA = new o.l(rVar).a();
                mVarA.f35253a.setPackage(stringExtra);
                try {
                    mVarA.a(this, (Uri) g10.f6803b);
                    z3 = true;
                } catch (ActivityNotFoundException unused) {
                    z3 = false;
                }
            } catch (Throwable th2) {
                Y4.a.a(g10, th2);
            }
        }
        this.f19405a = false;
        if (!z3) {
            setResult(0, getIntent().putExtra(f19404i, true));
            finish();
        } else {
            C2997d c2997d = new C2997d(this, 6);
            this.f19406b = c2997d;
            C4584b.a(this).b(c2997d, new IntentFilter(CustomTabActivity.f19395b));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        if (Intrinsics.areEqual(f19403h, intent.getAction())) {
            C4584b.a(this).c(new Intent(CustomTabActivity.f19396c));
            a(-1, intent);
        } else if (Intrinsics.areEqual(CustomTabActivity.f19395b, intent.getAction())) {
            a(-1, intent);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f19405a) {
            a(0, null);
        }
        this.f19405a = true;
    }
}
