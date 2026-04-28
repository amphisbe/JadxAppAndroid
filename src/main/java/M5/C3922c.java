package m5;

import K6.d;
import R1.q;
import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
import n5.A;
import n5.AbstractC4023a;
import n5.B;
import n5.C;
import n5.C4024b;
import n5.C4025c;
import n5.C4026d;
import n5.C4027e;
import n5.C4028f;
import n5.C4029g;
import n5.C4030h;
import n5.C4031i;
import n5.C4032j;
import n5.D;
import n5.E;
import n5.F;
import n5.I;
import n5.k;
import n5.l;
import n5.m;
import n5.n;
import n5.o;
import n5.p;
import n5.r;
import n5.s;
import n5.t;
import n5.v;
import n5.w;
import n5.y;
import p5.g;
import x5.InterfaceC4591a;

/* JADX INFO: renamed from: m5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3922c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f34507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f34508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f34509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final URL f34510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC4591a f34511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC4591a f34512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f34513g;

    public C3922c(Context context, InterfaceC4591a interfaceC4591a, InterfaceC4591a interfaceC4591a2) {
        d dVar = new d();
        C4025c c4025c = C4025c.f34933a;
        dVar.a(w.class, c4025c);
        dVar.a(m.class, c4025c);
        C4032j c4032j = C4032j.f34957a;
        dVar.a(F.class, c4032j);
        dVar.a(t.class, c4032j);
        C4026d c4026d = C4026d.f34935a;
        dVar.a(y.class, c4026d);
        dVar.a(n.class, c4026d);
        C4024b c4024b = C4024b.f34922a;
        dVar.a(AbstractC4023a.class, c4024b);
        dVar.a(l.class, c4024b);
        C4031i c4031i = C4031i.f34948a;
        dVar.a(E.class, c4031i);
        dVar.a(s.class, c4031i);
        C4027e c4027e = C4027e.f34938a;
        dVar.a(A.class, c4027e);
        dVar.a(o.class, c4027e);
        C4030h c4030h = C4030h.f34946a;
        dVar.a(D.class, c4030h);
        dVar.a(r.class, c4030h);
        C4029g c4029g = C4029g.f34944a;
        dVar.a(C.class, c4029g);
        dVar.a(n5.q.class, c4029g);
        k kVar = k.f34965a;
        dVar.a(I.class, kVar);
        dVar.a(v.class, kVar);
        C4028f c4028f = C4028f.f34941a;
        dVar.a(B.class, c4028f);
        dVar.a(p.class, c4028f);
        dVar.f4724d = true;
        this.f34507a = new q(dVar, 22);
        this.f34509c = context;
        this.f34508b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f34510d = b(C3920a.f34498c);
        this.f34511e = interfaceC4591a2;
        this.f34512f = interfaceC4591a;
        this.f34513g = 130000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e2) {
            throw new IllegalArgumentException(Z1.a.l("Invalid url: ", str), e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final o5.h a(o5.h r7) {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m5.C3922c.a(o5.h):o5.h");
    }
}
