package ea;

import K9.AbstractC0528l;
import Za.AbstractC0685y;
import ba.EnumC1011p;
import ba.InterfaceC1012q;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ka.InterfaceC3809d;
import kotlin.jvm.internal.Intrinsics;
import na.C4082t;
import va.InterfaceC4534a;

/* JADX INFO: renamed from: ea.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3398o implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f31582b;

    public /* synthetic */ C3398o(r rVar, int i7) {
        this.f31581a = i7;
        this.f31582b = rVar;
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [J9.g, java.lang.Object] */
    @Override // W9.a
    public final Object invoke() {
        int i7;
        int iG;
        Type[] lowerBounds;
        int i9 = 0;
        z = false;
        boolean z3 = false;
        r this$0 = this.f31582b;
        int i10 = 1;
        switch (this.f31581a) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return B0.d(this$0.f());
            case 1:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                InterfaceC3809d interfaceC3809dF = this$0.f();
                ArrayList arrayList = new ArrayList();
                if (this$0.i()) {
                    i7 = 0;
                } else {
                    C4082t c4082tG = B0.g(interfaceC3809dF);
                    if (c4082tG != null) {
                        arrayList.add(new Y(this$0, 0, EnumC1011p.f11849a, new C3399p(c4082tG, 0)));
                        i7 = 1;
                    } else {
                        i7 = 0;
                    }
                    C4082t c4082tC = interfaceC3809dF.C();
                    if (c4082tC != null) {
                        arrayList.add(new Y(this$0, i7, EnumC1011p.f11850b, new C3399p(c4082tC, 1)));
                        i7++;
                    }
                }
                int size = interfaceC3809dF.w().size();
                while (i9 < size) {
                    arrayList.add(new Y(this$0, i7, EnumC1011p.f11851c, new C3400q(interfaceC3809dF, i9)));
                    i9++;
                    i7++;
                }
                if (this$0.h() && (interfaceC3809dF instanceof InterfaceC4534a) && arrayList.size() > 1) {
                    K9.q.n0(arrayList, new C3388e(i10));
                }
                arrayList.trimToSize();
                return arrayList;
            case 2:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                AbstractC0685y returnType = this$0.f().getReturnType();
                Intrinsics.checkNotNull(returnType);
                return new r0(returnType, new C3398o(this$0, 6));
            case 3:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                List typeParameters = this$0.f().getTypeParameters();
                Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
                List<ka.W> list = typeParameters;
                ArrayList arrayList2 = new ArrayList(K9.q.k0(list, 10));
                for (ka.W w9 : list) {
                    Intrinsics.checkNotNull(w9);
                    arrayList2.add(new s0(this$0, w9));
                }
                return arrayList2;
            case 4:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                List<InterfaceC1012q> parameters = this$0.getParameters();
                int size2 = (this$0.isSuspend() ? 1 : 0) + parameters.size();
                if (((Boolean) this$0.f31602f.getValue()).booleanValue()) {
                    iG = 0;
                    for (InterfaceC1012q interfaceC1012q : parameters) {
                        iG += ((Y) interfaceC1012q).f31519c == EnumC1011p.f11851c ? this$0.g(interfaceC1012q) : 0;
                    }
                } else {
                    List list2 = parameters;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        iG = 0;
                    } else {
                        Iterator it = list2.iterator();
                        iG = 0;
                        while (it.hasNext()) {
                            if (((Y) ((InterfaceC1012q) it.next())).f31519c == EnumC1011p.f11851c && (iG = iG + 1) < 0) {
                                throw new ArithmeticException("Count overflow has happened.");
                            }
                        }
                    }
                }
                int i11 = (iG + 31) / 32;
                Object[] objArr = new Object[size2 + i11 + 1];
                Iterator it2 = parameters.iterator();
                while (it2.hasNext()) {
                    Y y10 = (Y) ((InterfaceC1012q) it2.next());
                    boolean zC = y10.c();
                    int i12 = y10.f31518b;
                    if (zC) {
                        r0 r0VarB = y10.b();
                        Ia.c cVar = B0.f31476a;
                        Intrinsics.checkNotNullParameter(r0VarB, "<this>");
                        AbstractC0685y abstractC0685y = r0VarB.f31604a;
                        if (abstractC0685y == null || !La.i.c(abstractC0685y)) {
                            r0 r0VarB2 = y10.b();
                            Intrinsics.checkNotNullParameter(r0VarB2, "<this>");
                            Type javaType = r0VarB2.getJavaType();
                            if (javaType == null) {
                                javaType = S3.b.x(r0VarB2);
                            }
                            objArr[i12] = B0.e(javaType);
                        }
                    }
                    if (y10.d()) {
                        objArr[i12] = r.b(y10.b());
                    }
                }
                for (int i13 = 0; i13 < i11; i13++) {
                    objArr[size2 + i13] = 0;
                }
                return objArr;
            case 5:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                List parameters2 = this$0.getParameters();
                if (!(parameters2 instanceof Collection) || !parameters2.isEmpty()) {
                    Iterator it3 = parameters2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (B0.h(((Y) ((InterfaceC1012q) it3.next())).b())) {
                                z3 = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z3);
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Type type = null;
                if (this$0.isSuspend()) {
                    Object objM0 = K9.t.M0(this$0.c().a());
                    ParameterizedType parameterizedType = objM0 instanceof ParameterizedType ? (ParameterizedType) objM0 : null;
                    if (Intrinsics.areEqual(parameterizedType != null ? parameterizedType.getRawType() : null, N9.d.class)) {
                        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                        Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
                        Object objD0 = AbstractC0528l.D0(actualTypeArguments);
                        WildcardType wildcardType = objD0 instanceof WildcardType ? (WildcardType) objD0 : null;
                        if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                            type = (Type) AbstractC0528l.t0(lowerBounds);
                        }
                    }
                }
                return type == null ? this$0.c().getReturnType() : type;
        }
    }
}
