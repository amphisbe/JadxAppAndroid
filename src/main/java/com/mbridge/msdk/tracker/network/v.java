package com.mbridge.msdk.tracker.network;

import com.mbridge.msdk.tracker.network.b;

/* JADX INFO: loaded from: classes3.dex */
public class v<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f29002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.a f29003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f29004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29005d;

    public interface a {
        void a(b0 b0Var);
    }

    public interface b<T> {
        void a(T t10);
    }

    private v(T t10, b.a aVar) {
        this.f29005d = false;
        this.f29002a = t10;
        this.f29003b = aVar;
        this.f29004c = null;
    }

    public static <T> v<T> a(T t10, b.a aVar) {
        return new v<>(t10, aVar);
    }

    public static <T> v<T> a(b0 b0Var) {
        return new v<>(b0Var);
    }

    public boolean a() {
        return this.f29004c == null;
    }

    private v(b0 b0Var) {
        this.f29005d = false;
        this.f29002a = null;
        this.f29003b = null;
        this.f29004c = b0Var;
    }
}
