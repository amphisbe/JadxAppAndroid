package fa;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class x implements InterfaceC3487g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Member f31980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Type f31981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f31982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f31983d;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public x(java.lang.reflect.Member r1, java.lang.reflect.Type r2, java.lang.Class r3, java.lang.reflect.Type[] r4) {
        /*
            r0 = this;
            r0.<init>()
            r0.f31980a = r1
            r0.f31981b = r2
            r0.f31982c = r3
            if (r3 == 0) goto L27
            kotlin.jvm.internal.SpreadBuilder r1 = new kotlin.jvm.internal.SpreadBuilder
            r2 = 2
            r1.<init>(r2)
            r1.add(r3)
            r1.addSpread(r4)
            int r2 = r1.size()
            java.lang.reflect.Type[] r2 = new java.lang.reflect.Type[r2]
            java.lang.Object[] r1 = r1.toArray(r2)
            java.util.List r1 = K9.p.f0(r1)
            if (r1 != 0) goto L2b
        L27:
            java.util.List r1 = K9.AbstractC0528l.F0(r4)
        L2b:
            r0.f31983d = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fa.x.<init>(java.lang.reflect.Member, java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type[]):void");
    }

    @Override // fa.InterfaceC3487g
    public final List a() {
        return this.f31983d;
    }

    @Override // fa.InterfaceC3487g
    public final Member b() {
        return this.f31980a;
    }

    public void c(Object[] objArr) {
        fc.a.e(this, objArr);
    }

    public final void d(Object obj) {
        if (obj == null || !this.f31980a.getDeclaringClass().isInstance(obj)) {
            throw new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
        }
    }

    @Override // fa.InterfaceC3487g
    public final Type getReturnType() {
        return this.f31981b;
    }
}
