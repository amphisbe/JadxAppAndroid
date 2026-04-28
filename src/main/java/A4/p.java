package A4;

import J9.A;
import f2.C3427a;
import h2.C3592f;
import h2.C3594h;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends P9.j implements W9.p {
    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new p(2, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((p) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        long j;
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        C3594h c3594h = (C3594h) C3427a.a(com.example.shortsky.b.a()).f31769d.getValue();
        if (c3594h == null) {
            return "0.00B";
        }
        C3592f c3592f = c3594h.f32619b;
        synchronized (c3592f) {
            c3592f.h();
            j = c3592f.f32610h;
        }
        if (j >= 0) {
            return j < 1024 ? String.format("%.2fB", Double.valueOf(j)) : j < 1048576 ? String.format("%.2fKB", Double.valueOf(j / 1024.0d)) : j < 1073741824 ? String.format("%.2fMB", Double.valueOf(j / 1048576.0d)) : String.format("%.2fGB", Double.valueOf(j / 1.073741824E9d));
        }
        throw new IllegalArgumentException("byteSize shouldn't be less than zero!");
    }
}
