package Fb;

import K9.C0525i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Fb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0478b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0477a f3080d = new C0477a(new h(false, false, false, false, false, true, "    ", false, false, "type", false, true), Hb.a.f3866a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f3081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z5.e f3082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V6.c f3083c = new V6.c(9);

    public AbstractC0478b(h hVar, Z5.e eVar) {
        this.f3081a = hVar;
        this.f3082b = eVar;
    }

    public final Object a(Ab.c deserializer, String string) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(string, "string");
        Gb.y yVar = new Gb.y(string);
        Object objG = new Gb.v(this, Gb.A.OBJ, yVar, deserializer.getDescriptor()).g(deserializer);
        if (yVar.j() == 10) {
            return objG;
        }
        Gb.y.s(yVar, "Expected EOF after parsing, but had " + string.charAt(yVar.f3480d - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final String b(Ab.c serializer, Object obj) {
        char[] cArr;
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        A0.o oVar = new A0.o(4, false);
        synchronized (Gb.c.f3416a) {
            C0525i c0525i = Gb.c.f3417b;
            cArr = null;
            char[] cArr2 = (char[]) (c0525i.isEmpty() ? null : c0525i.removeLast());
            if (cArr2 != null) {
                Gb.c.f3418c -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        oVar.f53c = cArr;
        try {
            Gb.l.j(this, oVar, serializer, obj);
            return oVar.toString();
        } finally {
            oVar.p();
        }
    }
}
