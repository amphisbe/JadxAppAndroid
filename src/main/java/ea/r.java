package ea;

import Za.AbstractC0664c;
import ba.EnumC0989F;
import ba.EnumC1011p;
import ba.InterfaceC0984A;
import ba.InterfaceC0998c;
import ba.InterfaceC1012q;
import fa.InterfaceC3487g;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import ka.AbstractC3822q;
import ka.C3821p;
import ka.EnumC3786A;
import ka.InterfaceC3809d;
import kotlin.jvm.internal.Intrinsics;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class r implements InterfaceC0998c, t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v0 f31597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v0 f31598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v0 f31599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v0 f31600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v0 f31601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f31602f;

    public r() {
        v0 v0VarR = com.bumptech.glide.c.r(null, new C3398o(this, 0));
        Intrinsics.checkNotNullExpressionValue(v0VarR, "lazySoft(...)");
        this.f31597a = v0VarR;
        v0 v0VarR2 = com.bumptech.glide.c.r(null, new C3398o(this, 1));
        Intrinsics.checkNotNullExpressionValue(v0VarR2, "lazySoft(...)");
        this.f31598b = v0VarR2;
        v0 v0VarR3 = com.bumptech.glide.c.r(null, new C3398o(this, 2));
        Intrinsics.checkNotNullExpressionValue(v0VarR3, "lazySoft(...)");
        this.f31599c = v0VarR3;
        v0 v0VarR4 = com.bumptech.glide.c.r(null, new C3398o(this, 3));
        Intrinsics.checkNotNullExpressionValue(v0VarR4, "lazySoft(...)");
        this.f31600d = v0VarR4;
        v0 v0VarR5 = com.bumptech.glide.c.r(null, new C3398o(this, 4));
        Intrinsics.checkNotNullExpressionValue(v0VarR5, "lazySoft(...)");
        this.f31601e = v0VarR5;
        this.f31602f = C8.a.k(J9.h.f4468b, new C3398o(this, 5));
    }

    public static Object b(r0 r0Var) {
        Class clsY = com.bumptech.glide.d.y(I4.d.h(r0Var));
        if (clsY.isArray()) {
            Object objNewInstance = Array.newInstance(clsY.getComponentType(), 0);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new V9.a("Cannot instantiate the default empty array of type " + clsY.getSimpleName() + ", because it is not an array type");
    }

    public abstract InterfaceC3487g c();

    @Override // ba.InterfaceC0998c
    public final Object call(Object... args) throws H0.o {
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            return c().call(args);
        } catch (IllegalAccessException cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            throw new H0.o(cause);
        }
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [J9.g, java.lang.Object] */
    @Override // ba.InterfaceC0998c
    public final Object callBy(Map args) throws H0.o {
        boolean z3;
        Object objB;
        Intrinsics.checkNotNullParameter(args, "args");
        boolean z7 = false;
        if (h()) {
            List<InterfaceC1012q> parameters = getParameters();
            ArrayList arrayList = new ArrayList(K9.q.k0(parameters, 10));
            for (InterfaceC1012q interfaceC1012q : parameters) {
                if (args.containsKey(interfaceC1012q)) {
                    objB = args.get(interfaceC1012q);
                    if (objB == null) {
                        throw new IllegalArgumentException("Annotation argument value cannot be null (" + interfaceC1012q + ')');
                    }
                } else {
                    Y y10 = (Y) interfaceC1012q;
                    if (y10.c()) {
                        objB = null;
                    } else {
                        if (!y10.d()) {
                            throw new IllegalArgumentException("No argument provided for a required parameter: " + y10);
                        }
                        objB = b(y10.b());
                    }
                }
                arrayList.add(objB);
            }
            InterfaceC3487g interfaceC3487gE = e();
            if (interfaceC3487gE == null) {
                throw new V9.a("This callable does not support a default call: " + f());
            }
            try {
                return interfaceC3487gE.call(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException cause) {
                Intrinsics.checkNotNullParameter(cause, "cause");
                throw new H0.o(cause);
            }
        }
        Intrinsics.checkNotNullParameter(args, "args");
        List<InterfaceC1012q> parameters2 = getParameters();
        if (parameters2.isEmpty()) {
            try {
                return c().call(isSuspend() ? new N9.d[]{null} : new N9.d[0]);
            } catch (IllegalAccessException cause2) {
                Intrinsics.checkNotNullParameter(cause2, "cause");
                throw new H0.o(cause2);
            }
        }
        int size = (isSuspend() ? 1 : 0) + parameters2.size();
        Object[] objArr = (Object[]) ((Object[]) this.f31601e.invoke()).clone();
        if (isSuspend()) {
            objArr[parameters2.size()] = null;
        }
        boolean zBooleanValue = ((Boolean) this.f31602f.getValue()).booleanValue();
        int i7 = 0;
        for (InterfaceC1012q interfaceC1012q2 : parameters2) {
            int iG = zBooleanValue ? g(interfaceC1012q2) : 1;
            if (args.containsKey(interfaceC1012q2)) {
                objArr[((Y) interfaceC1012q2).f31518b] = args.get(interfaceC1012q2);
            } else {
                Y y11 = (Y) interfaceC1012q2;
                if (y11.c()) {
                    if (zBooleanValue) {
                        int i9 = i7 + iG;
                        for (int i10 = i7; i10 < i9; i10++) {
                            int i11 = (i10 / 32) + size;
                            Object obj = objArr[i11];
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                            objArr[i11] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i10 % 32)));
                        }
                        z3 = true;
                    } else {
                        int i12 = (i7 / 32) + size;
                        Object obj2 = objArr[i12];
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                        z3 = true;
                        objArr[i12] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i7 % 32)));
                    }
                    z7 = z3;
                } else if (!y11.d()) {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + y11);
                }
            }
            if (((Y) interfaceC1012q2).f31519c == EnumC1011p.f11851c) {
                i7 += iG;
            }
        }
        if (!z7) {
            try {
                InterfaceC3487g interfaceC3487gC = c();
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                return interfaceC3487gC.call(objArrCopyOf);
            } catch (IllegalAccessException cause3) {
                Intrinsics.checkNotNullParameter(cause3, "cause");
                throw new H0.o(cause3);
            }
        }
        InterfaceC3487g interfaceC3487gE2 = e();
        if (interfaceC3487gE2 == null) {
            throw new V9.a("This callable does not support a default call: " + f());
        }
        try {
            return interfaceC3487gE2.call(objArr);
        } catch (IllegalAccessException cause4) {
            Intrinsics.checkNotNullParameter(cause4, "cause");
            throw new H0.o(cause4);
        }
    }

    public abstract G d();

    public abstract InterfaceC3487g e();

    public abstract InterfaceC3809d f();

    /* JADX WARN: Type inference failed for: r0v0, types: [J9.g, java.lang.Object] */
    public final int g(InterfaceC1012q interfaceC1012q) {
        if (!((Boolean) this.f31602f.getValue()).booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before");
        }
        Y y10 = (Y) interfaceC1012q;
        if (!B0.h(y10.b())) {
            return 1;
        }
        r0 r0VarB = y10.b();
        Intrinsics.checkNotNull(r0VarB, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        ArrayList arrayListS = AbstractC4550a.s(AbstractC0664c.b(r0VarB.f31604a));
        Intrinsics.checkNotNull(arrayListS);
        return arrayListS.size();
    }

    @Override // ba.InterfaceC0997b
    public final List getAnnotations() {
        Object objInvoke = this.f31597a.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // ba.InterfaceC0998c
    public final List getParameters() {
        Object objInvoke = this.f31598b.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // ba.InterfaceC0998c
    public final InterfaceC0984A getReturnType() {
        Object objInvoke = this.f31599c.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
        return (InterfaceC0984A) objInvoke;
    }

    @Override // ba.InterfaceC0998c
    public final List getTypeParameters() {
        Object objInvoke = this.f31600d.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // ba.InterfaceC0998c
    public final EnumC0989F getVisibility() {
        C3821p visibility = f().getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
        Ia.c cVar = B0.f31476a;
        Intrinsics.checkNotNullParameter(visibility, "<this>");
        if (Intrinsics.areEqual(visibility, AbstractC3822q.f34021e)) {
            return EnumC0989F.f11833a;
        }
        if (Intrinsics.areEqual(visibility, AbstractC3822q.f34019c)) {
            return EnumC0989F.f11834b;
        }
        if (Intrinsics.areEqual(visibility, AbstractC3822q.f34020d)) {
            return EnumC0989F.f11835c;
        }
        if (Intrinsics.areEqual(visibility, AbstractC3822q.f34017a) || Intrinsics.areEqual(visibility, AbstractC3822q.f34018b)) {
            return EnumC0989F.f11836d;
        }
        return null;
    }

    public final boolean h() {
        return Intrinsics.areEqual(getName(), "<init>") && d().getJClass().isAnnotation();
    }

    public abstract boolean i();

    @Override // ba.InterfaceC0998c
    public final boolean isAbstract() {
        return f().h() == EnumC3786A.f33965e;
    }

    @Override // ba.InterfaceC0998c
    public final boolean isFinal() {
        return f().h() == EnumC3786A.f33962b;
    }

    @Override // ba.InterfaceC0998c
    public final boolean isOpen() {
        return f().h() == EnumC3786A.f33964d;
    }
}
