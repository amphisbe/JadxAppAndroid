package Va;

import Da.Z;
import Ja.AbstractC0504k;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f8038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1.E f8039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC0504k f8040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EnumC0629a f8041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Z f8043f;

    public s(t tVar, C1.E e2, AbstractC0504k abstractC0504k, EnumC0629a enumC0629a, int i7, Z z3) {
        this.f8038a = tVar;
        this.f8039b = e2;
        this.f8040c = abstractC0504k;
        this.f8041d = enumC0629a;
        this.f8042e = i7;
        this.f8043f = z3;
    }

    @Override // W9.a
    public final Object invoke() {
        t this$0 = this.f8038a;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AbstractC0504k callable = this.f8040c;
        Intrinsics.checkNotNullParameter(callable, "$callable");
        EnumC0629a kind = this.f8041d;
        Intrinsics.checkNotNullParameter(kind, "$kind");
        Z proto = this.f8043f;
        Intrinsics.checkNotNullParameter(proto, "$proto");
        return K9.t.c1(((j) this$0.f8044a.f1488a).f7999e.Y(this.f8039b, callable, kind, this.f8042e, proto));
    }
}
