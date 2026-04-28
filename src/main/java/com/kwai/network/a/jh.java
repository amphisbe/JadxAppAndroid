package com.kwai.network.a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import k6.AbstractC3777b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001'B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\u0005J\r\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u0005J\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\u000b2\u0012\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u0012\"\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R;\u0010\u0019\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0017j\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u000e`\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR'\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u001dj\b\u0012\u0004\u0012\u00020\u0013`\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00128\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/kwai/network/library/neo/TokenFactory;", "", "copyFrom", "<init>", "(Lcom/kwai/network/library/neo/TokenFactory;)V", "()V", "", "name", "Lcom/kwai/network/library/neo/ref/Ref;", "getRef", "(Ljava/lang/String;)Lcom/kwai/network/library/neo/ref/Ref;", "LJ9/A;", "registerBasicOperatorAndFunctions", "registerBasicRef", "Lcom/kwai/network/library/neo/Operator;", "op", "registerOperator", "(Lcom/kwai/network/library/neo/Operator;)V", "", "Lcom/kwai/network/library/neo/ref/RefFactory;", "factory", "registerRefFactory", "([Lcom/kwai/network/library/neo/ref/RefFactory;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "OPS", "Ljava/util/HashMap;", "getOPS", "()Ljava/util/HashMap;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "REF_FACTORY", "Ljava/util/ArrayList;", "getREF_FACTORY", "()Ljava/util/ArrayList;", "SINGLE_CHAR_OP", "[Lcom/kwai/network/library/neo/Operator;", "getSINGLE_CHAR_OP", "()[Lcom/kwai/network/library/neo/Operator;", "Companion", "neoDsl_release"}, k = 1, mv = {1, 4, 1})
public final class jh {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final jh f22443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Comparator<oh> f22444e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hh[] f22445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, hh> f22446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<oh> f22447c;

    public static final class a<T> implements Comparator<oh> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f22448a = new a();

        @Override // java.util.Comparator
        public int compare(oh ohVar, oh ohVar2) {
            return Intrinsics.compare(ohVar.a(), ohVar2.a());
        }
    }

    static {
        jh factory = new jh();
        f22443d = factory;
        f22444e = a.f22448a;
        hh hhVar = hh.f22286f;
        Intrinsics.checkNotNullParameter(factory, "factory");
        hh[] hhVarArr = {hh.f22289i, hh.j, hh.f22287g, hh.f22286f, hh.f22288h, hh.k, hh.f22290l, hh.f22291m, hh.f22292n, hh.f22293o, hh.f22294p, hh.f22295q, hh.f22296r, hh.f22297s, hh.f22300v, hh.f22301w, hh.f22302x, hh.f22303y, hh.f22304z, hh.f22283A, hh.f22284B, hh.f22298t, hh.f22299u};
        for (int i7 = 0; i7 < 23; i7++) {
            hh hhVar2 = hhVarArr[i7];
            if (hhVar2.f22305a.length() == 1) {
                factory.f22445a[hhVar2.f22305a.charAt(0)] = hhVar2;
            }
            factory.f22446b.put(hhVar2.f22305a, hhVar2);
        }
        gh ghVar = gh.f22179D;
        Intrinsics.checkNotNullParameter(factory, "factory");
        gh[] ghVarArr = {gh.f22179D, gh.f22180E, gh.f22181F, gh.f22182G, gh.H, gh.f22183I, gh.f22184J, gh.f22185K, gh.f22186L, gh.f22187M, gh.f22188N, gh.f22189O, gh.f22190P, gh.f22191Q, gh.f22192R, gh.f22193S, gh.f22194T, gh.f22195U, gh.f22196V, gh.f22197W, gh.f22198X, gh.f22199Y, gh.f22200Z, gh.f22201a0, gh.f22203c0, gh.f22202b0, gh.f22204d0};
        for (int i9 = 0; i9 < 27; i9++) {
            factory.a(ghVarArr[i9]);
        }
        jh jhVar = f22443d;
        jhVar.getClass();
        jhVar.a(lh.f22642d, mh.f22732c);
    }

    public jh() {
        this.f22445a = new hh[127];
        this.f22446b = new HashMap<>();
        this.f22447c = new ArrayList<>();
    }

    public final nh a(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Iterator<oh> it = this.f22447c.iterator();
        while (it.hasNext()) {
            nh nhVarA = it.next().a(name);
            if (nhVarA != null) {
                return nhVarA;
            }
        }
        throw new IllegalArgumentException(Z1.a.l("unknown ref: ", name));
    }

    public jh(jh copyFrom) {
        Intrinsics.checkNotNullParameter(copyFrom, "copyFrom");
        hh[] hhVarArr = copyFrom.f22445a;
        this.f22445a = (hh[]) Yb.d.N(hhVarArr, 0, hhVarArr.length);
        this.f22446b = new HashMap<>(copyFrom.f22446b);
        this.f22447c = new ArrayList<>(copyFrom.f22447c);
    }

    public final void a(oh... factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        for (oh ohVar : factory) {
            if (!this.f22447c.contains(ohVar)) {
                this.f22447c.add(ohVar);
            }
        }
        List listY0 = K9.t.Y0(f22444e, this.f22447c);
        this.f22447c.clear();
        this.f22447c.addAll(listY0);
    }

    public final void a(hh op) {
        Intrinsics.checkNotNullParameter(op, "op");
        if (op.f22305a.length() == 1) {
            hh[] hhVarArr = this.f22445a;
            String str = op.f22305a;
            AbstractC3777b.g(0);
            hhVarArr[Integer.parseInt(str, 0)] = op;
        }
        this.f22446b.put(op.f22305a, op);
    }
}
