package P4;

import J9.j;
import K9.AbstractC0528l;
import K9.F;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final HashMap f6323m = F.z(new j("embedding.weight", "embed.weight"), new j("dense1.weight", "fc1.weight"), new j("dense2.weight", "fc2.weight"), new j("dense3.weight", "fc3.weight"), new j("dense1.bias", "fc1.bias"), new j("dense2.bias", "fc2.bias"), new j("dense3.bias", "fc3.bias"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f6324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f6325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f6326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f6327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f6328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f6329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f6330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f6331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f6332i;
    public final a j;
    public final a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f6333l;

    public b(HashMap map) {
        Object obj = map.get("embed.weight");
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f6324a = (a) obj;
        Object obj2 = map.get("convs.0.weight");
        if (obj2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f6325b = f.M((a) obj2);
        Object obj3 = map.get("convs.1.weight");
        if (obj3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f6326c = f.M((a) obj3);
        Object obj4 = map.get("convs.2.weight");
        if (obj4 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f6327d = f.M((a) obj4);
        Object obj5 = map.get("convs.0.bias");
        if (obj5 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f6328e = (a) obj5;
        Object obj6 = map.get("convs.1.bias");
        if (obj6 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f6329f = (a) obj6;
        Object obj7 = map.get("convs.2.bias");
        if (obj7 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f6330g = (a) obj7;
        Object obj8 = map.get("fc1.weight");
        if (obj8 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f6331h = f.L((a) obj8);
        Object obj9 = map.get("fc2.weight");
        if (obj9 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f6332i = f.L((a) obj9);
        Object obj10 = map.get("fc1.bias");
        if (obj10 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.j = (a) obj10;
        Object obj11 = map.get("fc2.bias");
        if (obj11 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.k = (a) obj11;
        this.f6333l = new HashMap();
        String[] elements = {c.f6334a.a(), c.f6335b.a()};
        Intrinsics.checkNotNullParameter(elements, "elements");
        for (String str : AbstractC0528l.H0(elements)) {
            String strStringPlus = Intrinsics.stringPlus(str, ".weight");
            String strStringPlus2 = Intrinsics.stringPlus(str, ".bias");
            a aVar = (a) map.get(strStringPlus);
            a aVar2 = (a) map.get(strStringPlus2);
            if (aVar != null) {
                this.f6333l.put(strStringPlus, f.L(aVar));
            }
            if (aVar2 != null) {
                this.f6333l.put(strStringPlus2, aVar2);
            }
        }
    }

    public final a a(a dense, String[] texts, String task) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(dense, "dense");
            Intrinsics.checkNotNullParameter(texts, "texts");
            Intrinsics.checkNotNullParameter(task, "task");
            a aVarK = f.k(f.p(texts, this.f6324a), this.f6325b);
            f.f(aVarK, this.f6328e);
            f.B(aVarK);
            a aVarK2 = f.k(aVarK, this.f6326c);
            f.f(aVarK2, this.f6329f);
            f.B(aVarK2);
            a aVarW = f.w(aVarK2, 2);
            a aVarK3 = f.k(aVarW, this.f6327d);
            f.f(aVarK3, this.f6330g);
            f.B(aVarK3);
            a aVarW2 = f.w(aVarK, aVarK.f6320a[1]);
            a aVarW3 = f.w(aVarW, aVarW.f6320a[1]);
            a aVarW4 = f.w(aVarK3, aVarK3.f6320a[1]);
            f.q(aVarW2);
            f.q(aVarW3);
            f.q(aVarW4);
            a aVarO = f.o(f.j(new a[]{aVarW2, aVarW3, aVarW4, dense}), this.f6331h, this.j);
            f.B(aVarO);
            a aVarO2 = f.o(aVarO, this.f6332i, this.k);
            f.B(aVarO2);
            HashMap map = this.f6333l;
            a aVar = (a) map.get(Intrinsics.stringPlus(task, ".weight"));
            a aVar2 = (a) map.get(Intrinsics.stringPlus(task, ".bias"));
            if (aVar != null && aVar2 != null) {
                a aVarO3 = f.o(aVarO2, aVar, aVar2);
                f.I(aVarO3);
                return aVarO3;
            }
            return null;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }
}
