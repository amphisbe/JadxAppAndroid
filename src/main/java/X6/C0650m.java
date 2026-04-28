package X6;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;

/* JADX INFO: renamed from: X6.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0650m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k6.g f8452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z6.k f8453b;

    public C0650m(k6.g firebaseApp, Z6.k settings, N9.i backgroundDispatcher, V lifecycleServiceBinder) {
        Intrinsics.checkNotNullParameter(firebaseApp, "firebaseApp");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(lifecycleServiceBinder, "lifecycleServiceBinder");
        this.f8452a = firebaseApp;
        this.f8453b = settings;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions SDK.");
        firebaseApp.a();
        Context applicationContext = firebaseApp.f33934a.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(X.f8388a);
            AbstractC4133C.w(AbstractC4133C.b(backgroundDispatcher), null, null, new C0649l(this, backgroundDispatcher, lifecycleServiceBinder, null), 3);
        } else {
            Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
        }
    }
}
