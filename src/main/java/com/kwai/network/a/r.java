package com.kwai.network.a;

import android.util.Log;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class r<T, R> implements p<T, R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f23156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p<T, R> f23157c;

    public r(p<T, R> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f23157c = callback;
        this.f23155a = C3139f.a("WrapperCallback");
    }

    @Override // com.kwai.network.a.p
    public void a() {
        if (this.f23156b) {
            Log.d(this.f23155a, "onNext, processed.");
        } else {
            this.f23156b = true;
            this.f23157c.a();
        }
    }

    @Override // com.kwai.network.a.p
    public void a(R r7) {
        if (this.f23156b) {
            Log.d(this.f23155a, "onAppend, processed.");
        } else {
            this.f23156b = true;
            this.f23157c.a(r7);
        }
    }

    @Override // com.kwai.network.a.p
    public void a(T t10, R r7) {
        if (this.f23156b) {
            Log.d(this.f23155a, "onComplete, processed.");
        } else {
            this.f23156b = true;
            this.f23157c.a(t10, r7);
        }
    }
}
