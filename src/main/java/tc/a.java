package tc;

import Pb.C;
import Pb.P;
import Pb.V;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f37693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C f37694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f37695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final lc.f f37696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f37697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final P f37698f = new P();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f37699g = true;

    public a(String str, c cVar) {
        this.f37693a = str;
        this.f37695c = cVar;
        lc.f fVar = jc.f.f33539g.f33545f;
        lc.f fVar2 = new lc.f();
        fVar2.f34288b = Long.MAX_VALUE;
        fVar2.f34287a = fVar.f34287a;
        fVar2.f34289c = fVar.f34289c;
        long j = fVar.f34288b;
        if (j <= 0) {
            throw new IllegalArgumentException(Z1.a.f(j, "validTime > 0 required but it was "));
        }
        fVar2.f34288b = j;
        this.f37696d = fVar2;
    }

    public abstract a a(Object obj, String str);

    public String b() {
        return wc.a.a(this.f37693a, wc.d.b(this.f37697e)).f6421i;
    }

    public V c() {
        return d();
    }

    public abstract V d();
}
