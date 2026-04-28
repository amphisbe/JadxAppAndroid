package va;

import K9.x;
import Za.AbstractC0685y;
import Za.Z;
import com.unity3d.services.ads.gmascar.bridges.mobileads.MobileAdsBridgeBase;
import gb.AbstractC3554r;
import gb.C3542f;
import gb.C3545i;
import gb.InterfaceC3541e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import ka.C3821p;
import ka.EnumC3786A;
import ka.EnumC3808c;
import ka.InterfaceC3803S;
import ka.InterfaceC3806a;
import ka.InterfaceC3817l;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import la.C3860g;
import la.InterfaceC3861h;
import m.AbstractC3879d;
import mb.j;
import na.AbstractC4081s;
import na.C4054J;
import na.C4080r;
import na.C4082t;
import wa.C4570c;
import y6.u0;

/* JADX INFO: renamed from: va.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4538e extends C4054J implements InterfaceC4534a {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final Oa.b f38348F = new Oa.b();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final Oa.b f38349G = new Oa.b();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f38350D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final boolean f38351E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4538e(InterfaceC3817l interfaceC3817l, C4054J c4054j, InterfaceC3861h interfaceC3861h, Ia.f fVar, EnumC3808c enumC3808c, InterfaceC3803S interfaceC3803S, boolean z3) {
        super(fVar, enumC3808c, interfaceC3817l, c4054j, interfaceC3803S, interfaceC3861h);
        if (interfaceC3817l == null) {
            t0(0);
            throw null;
        }
        if (interfaceC3861h == null) {
            t0(1);
            throw null;
        }
        if (fVar == null) {
            t0(2);
            throw null;
        }
        if (enumC3808c == null) {
            t0(3);
            throw null;
        }
        this.f38350D = 0;
        this.f38351E = z3;
    }

    public static C4538e U0(InterfaceC3817l interfaceC3817l, C4570c c4570c, Ia.f fVar, pa.g gVar, boolean z3) {
        if (interfaceC3817l == null) {
            t0(5);
            throw null;
        }
        if (fVar != null) {
            return new C4538e(interfaceC3817l, null, c4570c, fVar, EnumC3808c.f33990a, gVar, z3);
        }
        t0(7);
        throw null;
    }

    public static /* synthetic */ void t0(int i7) {
        String str = (i7 == 13 || i7 == 18 || i7 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 13 || i7 == 18 || i7 == 21) ? 2 : 3];
        switch (i7) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i7 == 13) {
            objArr[1] = MobileAdsBridgeBase.initializeMethodName;
        } else if (i7 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i7 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i7) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = MobileAdsBridgeBase.initializeMethodName;
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 13 && i7 != 18 && i7 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // na.C4054J, na.AbstractC4081s
    public final AbstractC4081s H0(Ia.f fVar, EnumC3808c enumC3808c, InterfaceC3817l interfaceC3817l, InterfaceC3827v interfaceC3827v, InterfaceC3803S interfaceC3803S, InterfaceC3861h interfaceC3861h) {
        if (interfaceC3817l == null) {
            t0(14);
            throw null;
        }
        if (enumC3808c == null) {
            t0(15);
            throw null;
        }
        if (interfaceC3861h == null) {
            t0(16);
            throw null;
        }
        C4054J c4054j = (C4054J) interfaceC3827v;
        if (fVar == null) {
            fVar = getName();
        }
        C4538e c4538e = new C4538e(interfaceC3817l, c4054j, interfaceC3861h, fVar, enumC3808c, interfaceC3803S, this.f38351E);
        int i7 = this.f38350D;
        boolean z3 = false;
        if (i7 != 1) {
            if (i7 == 2) {
                z3 = true;
            } else if (i7 != 3) {
                if (i7 != 4) {
                    throw null;
                }
                z3 = true;
            }
        }
        c4538e.V0(z3, AbstractC3879d.b(i7));
        return c4538e;
    }

    @Override // na.C4054J
    public final C4054J T0(C4082t c4082t, C4082t c4082t2, List list, List list2, List list3, AbstractC0685y abstractC0685y, EnumC3786A enumC3786A, C3821p c3821p, x xVar) {
        C3542f c3542f;
        if (list == null) {
            t0(9);
            throw null;
        }
        if (list2 == null) {
            t0(10);
            throw null;
        }
        if (list3 == null) {
            t0(11);
            throw null;
        }
        if (c3821p == null) {
            t0(12);
            throw null;
        }
        super.T0(c4082t, c4082t2, list, list2, list3, abstractC0685y, enumC3786A, c3821p, xVar);
        List list4 = AbstractC3554r.f32446b;
        Intrinsics.checkNotNullParameter(this, "functionDescriptor");
        for (C3545i c3545i : AbstractC3554r.f32446b) {
            c3545i.getClass();
            Intrinsics.checkNotNullParameter(this, "functionDescriptor");
            Ia.f fVar = c3545i.f32427a;
            if (fVar == null || Intrinsics.areEqual(getName(), fVar)) {
                j jVar = c3545i.f32428b;
                if (jVar != null) {
                    String strB = getName().b();
                    Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
                    if (!jVar.b(strB)) {
                        continue;
                    }
                }
                Collection collection = c3545i.f32429c;
                if (collection == null || collection.contains(getName())) {
                    Intrinsics.checkNotNullParameter(this, "functionDescriptor");
                    InterfaceC3541e[] interfaceC3541eArr = c3545i.f32431e;
                    int length = interfaceC3541eArr.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 >= length) {
                            String str = (String) c3545i.f32430d.invoke(this);
                            c3542f = str != null ? new C3542f(str) : C3542f.f32416c;
                        } else {
                            String strB2 = interfaceC3541eArr[i7].b(this);
                            if (strB2 != null) {
                                c3542f = new C3542f(strB2);
                                break;
                            }
                            i7++;
                        }
                    }
                    this.f35163m = c3542f.f32417a;
                    return this;
                }
            }
        }
        c3542f = C3542f.f32415b;
        this.f35163m = c3542f.f32417a;
        return this;
    }

    @Override // na.AbstractC4081s, ka.InterfaceC3807b
    public final boolean U() {
        return AbstractC3879d.b(this.f38350D);
    }

    public final void V0(boolean z3, boolean z7) {
        this.f38350D = z3 ? z7 ? 4 : 2 : z7 ? 3 : 1;
    }

    @Override // va.InterfaceC4534a
    public final InterfaceC4534a o(AbstractC0685y abstractC0685y, ArrayList arrayList, AbstractC0685y abstractC0685y2, J9.j jVar) {
        if (abstractC0685y2 == null) {
            t0(20);
            throw null;
        }
        ArrayList arrayListF = com.bumptech.glide.c.f(arrayList, w(), this);
        C4082t c4082tO = abstractC0685y == null ? null : u0.o(this, abstractC0685y, C3860g.f34179a);
        C4080r c4080rL0 = L0(Z.f8961b);
        c4080rL0.f35138g = arrayListF;
        c4080rL0.k = abstractC0685y2;
        c4080rL0.f35140i = c4082tO;
        c4080rL0.f35145p = true;
        c4080rL0.f35144o = true;
        C4538e c4538e = (C4538e) c4080rL0.f35153x.I0(c4080rL0);
        if (jVar != null) {
            c4538e.M0((InterfaceC3806a) jVar.f4471a, jVar.f4472b);
        }
        if (c4538e != null) {
            return c4538e;
        }
        t0(21);
        throw null;
    }
}
