package O2;

import X2.m;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class d implements U2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T2.c f6076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f6077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6079f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f6080g;

    public d(Handler handler, int i7, long j) {
        if (!m.h(Integer.MIN_VALUE, Integer.MIN_VALUE)) {
            throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: -2147483648 and height: -2147483648");
        }
        this.f6074a = Integer.MIN_VALUE;
        this.f6075b = Integer.MIN_VALUE;
        this.f6077d = handler;
        this.f6078e = i7;
        this.f6079f = j;
    }

    @Override // U2.c
    public final void a(Object obj) {
        this.f6080g = (Bitmap) obj;
        Handler handler = this.f6077d;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f6079f);
    }

    @Override // U2.c
    public final void b(Drawable drawable) {
    }

    @Override // U2.c
    public final T2.c c() {
        return this.f6076c;
    }

    @Override // U2.c
    public final void d(Drawable drawable) {
        this.f6080g = null;
    }

    @Override // U2.c
    public final void e(T2.c cVar) {
        this.f6076c = cVar;
    }

    @Override // U2.c
    public final void f(T2.f fVar) throws Throwable {
        fVar.l(this.f6074a, this.f6075b);
    }

    @Override // U2.c
    public final void g(Drawable drawable) {
    }

    @Override // U2.c
    public final void h(T2.f fVar) {
    }

    @Override // Q2.g
    public final void onDestroy() {
    }

    @Override // Q2.g
    public final void onStart() {
    }

    @Override // Q2.g
    public final void onStop() {
    }
}
