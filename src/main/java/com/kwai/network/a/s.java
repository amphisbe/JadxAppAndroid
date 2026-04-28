package com.kwai.network.a;

import android.util.Log;
import androidx.annotation.NonNull;
import com.kwai.network.a.v;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s<T extends v, O, R> implements t<T, R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r<T, u<R>> f23225a;

    public s() {
        this(null, 1);
    }

    @Override // com.kwai.network.a.t
    public void a(@NonNull ps context, @NonNull p callback) throws Throwable {
        Object objE;
        Object objE2 = J9.A.f4453a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Log.d(a(), "start processing.");
        r<T, u<R>> rVar = new r<>(callback);
        this.f23225a = rVar;
        try {
            Intrinsics.checkNotNull(rVar);
            a(context, (r) rVar);
            objE = objE2;
        } catch (Throwable th) {
            objE = I4.d.e(th);
        }
        Throwable thA = J9.l.a(objE);
        if (thA != null) {
            if (thA instanceof AssertionError) {
                throw thA;
            }
            Log.e(a(), "processing error. " + thA);
            try {
                a(thA);
            } catch (Throwable th2) {
                objE2 = I4.d.e(th2);
            }
            Throwable thA2 = J9.l.a(objE2);
            if (thA2 != null) {
                Log.e(a(), String.valueOf(thA2));
            }
            callback.a();
        }
        if (objE instanceof J9.k) {
            return;
        }
        Log.i(a(), a() + "  processed.");
    }

    public abstract void a(@NonNull ps psVar, @NonNull r rVar);

    public abstract void a(Throwable th);

    public s(O o9) {
    }

    public /* synthetic */ s(Object obj, int i7) {
        this((i7 & 1) != 0 ? null : obj);
    }
}
