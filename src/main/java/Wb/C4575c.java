package wb;

import P9.j;
import W9.q;
import ob.O;
import tb.y;

/* JADX INFO: renamed from: wb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4575c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f38632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f38633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f38634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G1.a f38635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f38636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f38637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f38638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f38639h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C4577e f38640i;

    public C4575c(C4577e c4577e, Object obj, q qVar, q qVar2, G1.a aVar, j jVar, q qVar3) {
        this.f38640i = c4577e;
        this.f38632a = obj;
        this.f38633b = qVar;
        this.f38634c = qVar2;
        this.f38635d = aVar;
        this.f38636e = jVar;
        this.f38637f = qVar3;
    }

    public final void a() {
        Object obj = this.f38638g;
        if (obj instanceof y) {
            ((y) obj).h(this.f38639h, this.f38640i.f38646a);
            return;
        }
        O o9 = obj instanceof O ? (O) obj : null;
        if (o9 != null) {
            o9.dispose();
        }
    }
}
