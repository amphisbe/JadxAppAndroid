package com.facebook;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.C0749a;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.N;
import com.facebook.internal.C3005l;
import com.formal.shortsky.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/FacebookActivity;", "Landroidx/fragment/app/N;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class FacebookActivity extends N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Fragment f19419a;

    @Override // androidx.fragment.app.N, android.app.Activity
    public final void dump(String prefix, FileDescriptor fileDescriptor, PrintWriter writer, String[] strArr) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            Intrinsics.checkNotNullParameter(writer, "writer");
            if (Intrinsics.areEqual((Object) null, Boolean.TRUE)) {
                return;
            }
            super.dump(prefix, fileDescriptor, writer, strArr);
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    @Override // d.AbstractActivityC3295p, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Fragment fragment = this.f19419a;
        if (fragment == null) {
            return;
        }
        fragment.onConfigurationChanged(newConfig);
    }

    @Override // androidx.fragment.app.N, d.AbstractActivityC3295p, B.AbstractActivityC0336m, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Fragment fragment;
        p pVar;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (!v.f19964o.get()) {
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            synchronized (v.class) {
                Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
                v.j(applicationContext);
            }
        }
        setContentView(R.layout.com_facebook_activity_layout);
        if (!Intrinsics.areEqual("PassThrough", intent.getAction())) {
            Intent intent2 = getIntent();
            AbstractC0766i0 supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
            Fragment fragmentD = supportFragmentManager.D("SingleFragment");
            Fragment fragment2 = fragmentD;
            if (fragmentD == null) {
                if (Intrinsics.areEqual("FacebookDialogFragment", intent2.getAction())) {
                    C3005l c3005l = new C3005l();
                    c3005l.setRetainInstance(true);
                    c3005l.show(supportFragmentManager, "SingleFragment");
                    fragment = c3005l;
                } else {
                    com.facebook.login.v vVar = new com.facebook.login.v();
                    vVar.setRetainInstance(true);
                    C0749a c0749a = new C0749a(supportFragmentManager);
                    c0749a.c(R.id.com_facebook_fragment_container, vVar, "SingleFragment", 1);
                    c0749a.g();
                    fragment = vVar;
                }
                fragment2 = fragment;
            }
            this.f19419a = fragment2;
            return;
        }
        Intent requestIntent = getIntent();
        com.facebook.internal.G g10 = com.facebook.internal.G.f19629a;
        Intrinsics.checkNotNullExpressionValue(requestIntent, "requestIntent");
        Bundle bundleH = com.facebook.internal.G.h(requestIntent);
        if (Y4.a.b(com.facebook.internal.G.class) || bundleH == null) {
            pVar = null;
        } else {
            try {
                String string = bundleH.getString("error_type");
                if (string == null) {
                    string = bundleH.getString("com.facebook.platform.status.ERROR_TYPE");
                }
                String string2 = bundleH.getString("error_description");
                if (string2 == null) {
                    string2 = bundleH.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
                }
                pVar = (string == null || !string.equalsIgnoreCase("UserCanceled")) ? new p(string2) : new r(string2);
            } catch (Throwable th) {
                Y4.a.a(com.facebook.internal.G.class, th);
                pVar = null;
            }
        }
        com.facebook.internal.G g11 = com.facebook.internal.G.f19629a;
        Intent intent3 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent3, "intent");
        setResult(0, com.facebook.internal.G.e(intent3, null, pVar));
        finish();
    }
}
