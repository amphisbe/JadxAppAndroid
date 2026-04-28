package h2;

import java.io.Closeable;
import mb.j;

/* JADX INFO: renamed from: h2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3589c implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3588b f32597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f32598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3592f f32599c;

    public C3589c(C3592f c3592f, C3588b c3588b) {
        this.f32599c = c3592f;
        this.f32597a = c3588b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f32598b) {
            return;
        }
        this.f32598b = true;
        C3592f c3592f = this.f32599c;
        synchronized (c3592f) {
            C3588b c3588b = this.f32597a;
            int i7 = c3588b.f32595h - 1;
            c3588b.f32595h = i7;
            if (i7 == 0 && c3588b.f32593f) {
                j jVar = C3592f.f32602q;
                c3592f.p(c3588b);
            }
        }
    }
}
