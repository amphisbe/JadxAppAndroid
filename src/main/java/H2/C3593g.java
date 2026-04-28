package h2;

import java.io.Closeable;

/* JADX INFO: renamed from: h2.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3593g implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3589c f32617a;

    public C3593g(C3589c c3589c) {
        this.f32617a = c3589c;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f32617a.close();
    }
}
