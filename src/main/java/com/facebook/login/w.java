package com.facebook.login;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.ads.internal.util.common.FbValidationUtils;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ScheduledExecutorService f19925d = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z6.a f19927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19928c;

    public w(Context context, String applicationId) {
        PackageInfo packageInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        this.f19926a = applicationId;
        this.f19927b = new Z6.a(new com.facebook.appevents.k(context, applicationId));
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfo = packageManager.getPackageInfo(FbValidationUtils.FB_PACKAGE, 0)) == null) {
                return;
            }
            this.f19928c = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public final void a(String str, String str2) {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            Bundle bundleB = z.b("");
            bundleB.putString("2_result", "error");
            bundleB.putString("5_error_message", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.");
            bundleB.putString("3_method", str2);
            this.f19927b.G(bundleB, str);
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }
}
