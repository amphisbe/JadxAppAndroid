package jc;

import F0.r;
import Pb.N;
import com.google.gson.o;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f33539g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public N f33540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r f33541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public nc.a f33542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f33543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public lc.a f33544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public lc.f f33545f;

    static {
        f fVar = new f();
        o oVar = wc.c.f38664a;
        if (oVar == null) {
            throw new NullPointerException("gson == null");
        }
        fVar.f33542c = new nc.a(oVar);
        fVar.f33543d = Collections.emptyList();
        lc.e eVar = lc.e.f34282a;
        lc.f fVar2 = new lc.f();
        fVar2.f34288b = Long.MAX_VALUE;
        fVar2.f34289c = eVar;
        fVar.f33545f = fVar2;
        f33539g = fVar;
    }
}
