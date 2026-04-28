package Za;

import ka.InterfaceC3814i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Za.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0683w extends X {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ka.W[] f9015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U[] f9016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9017d;

    public C0683w(ka.W[] parameters, U[] arguments, boolean z3) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.f9015b = parameters;
        this.f9016c = arguments;
        this.f9017d = z3;
        int length = parameters.length;
        int length2 = arguments.length;
    }

    @Override // Za.X
    public final boolean b() {
        return this.f9017d;
    }

    @Override // Za.X
    public final U e(AbstractC0685y key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC3814i interfaceC3814iD = key.h0().d();
        ka.W w9 = interfaceC3814iD instanceof ka.W ? (ka.W) interfaceC3814iD : null;
        if (w9 == null) {
            return null;
        }
        int index = w9.getIndex();
        ka.W[] wArr = this.f9015b;
        if (index >= wArr.length || !Intrinsics.areEqual(wArr[index].l(), w9.l())) {
            return null;
        }
        return this.f9016c[index];
    }

    @Override // Za.X
    public final boolean f() {
        return this.f9016c.length == 0;
    }
}
