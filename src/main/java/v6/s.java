package v6;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k6.g f38287a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f38290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f38291e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f38288b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TaskCompletionSource f38289c = new TaskCompletionSource();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TaskCompletionSource f38292f = new TaskCompletionSource();

    public s(k6.g gVar) {
        Boolean boolValueOf;
        PackageManager packageManager;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        this.f38290d = false;
        gVar.a();
        Context context = gVar.f33934a;
        this.f38287a = gVar;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        if (sharedPreferences.contains("firebase_crashlytics_collection_enabled")) {
            this.f38290d = false;
            boolValueOf = Boolean.valueOf(sharedPreferences.getBoolean("firebase_crashlytics_collection_enabled", true));
        } else {
            boolValueOf = null;
        }
        if (boolValueOf == null) {
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException e2) {
                Log.e("FirebaseCrashlytics", "Could not read data collection permission from manifest", e2);
            }
            Boolean boolValueOf2 = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) ? null : Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
            if (boolValueOf2 == null) {
                this.f38290d = false;
                boolValueOf = null;
            } else {
                this.f38290d = true;
                boolValueOf = Boolean.valueOf(Boolean.TRUE.equals(boolValueOf2));
            }
        }
        this.f38291e = boolValueOf;
        synchronized (this.f38288b) {
            try {
                if (a()) {
                    this.f38289c.trySetResult(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean a() {
        boolean zBooleanValue;
        boolean z3;
        Boolean bool = this.f38291e;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            try {
                k6.g gVar = this.f38287a;
                gVar.a();
                T6.a aVar = (T6.a) gVar.f33940g.get();
                synchronized (aVar) {
                    z3 = aVar.f7601b;
                }
                zBooleanValue = z3;
            } catch (IllegalStateException unused) {
                zBooleanValue = false;
            }
        }
        String strI = AbstractC4549a.i("Crashlytics automatic data collection ", zBooleanValue ? "ENABLED" : "DISABLED", " by ", this.f38291e == null ? "global Firebase setting" : this.f38290d ? "firebase_crashlytics_collection_enabled manifest flag" : "API", ".");
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", strI, null);
        }
        return zBooleanValue;
    }
}
