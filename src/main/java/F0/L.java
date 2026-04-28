package F0;

import L0.AbstractC0529a;
import L0.C0543o;
import L0.InterfaceC0548u;
import L0.InterfaceC0550w;
import android.os.Handler;
import android.os.Looper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import na.C4051G;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Serializable f2659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f2662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f2663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f2664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f2665i;
    public Object j;
    public Object k;

    public L(B b8, G0.w wVar, Handler handler) {
        this.f2662f = b8;
        this.j = new L0.V();
        this.f2659c = new IdentityHashMap();
        this.f2660d = new HashMap();
        this.f2658b = new ArrayList();
        I0.d dVar = new I0.d(1);
        this.f2663g = dVar;
        I0.d dVar2 = new I0.d(0);
        this.f2664h = dVar2;
        this.f2661e = new HashMap();
        this.f2665i = new HashSet();
        if (wVar != null) {
            L0.z zVar = new L0.z();
            zVar.f5230a = handler;
            zVar.f5231b = wVar;
            dVar.f3885c.add(zVar);
            I0.c cVar = new I0.c();
            cVar.f3882a = wVar;
            dVar2.f3885c.add(cVar);
        }
    }

    public static /* synthetic */ void a(int i7) {
        String str = (i7 == 1 || i7 == 2 || i7 == 3 || i7 == 5 || i7 == 7 || i7 == 9 || i7 == 11 || i7 == 19 || i7 == 13 || i7 == 14 || i7 == 16 || i7 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i7 == 1 || i7 == 2 || i7 == 3 || i7 == 5 || i7 == 7 || i7 == 9 || i7 == 11 || i7 == 19 || i7 == 13 || i7 == 14 || i7 == 16 || i7 == 17) ? 2 : 3];
        switch (i7) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                break;
            case 4:
                objArr[0] = "type";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 8:
                objArr[0] = "visibility";
                break;
            case 10:
                objArr[0] = "kind";
                break;
            case 12:
                objArr[0] = "typeParameters";
                break;
            case 15:
                objArr[0] = "substitution";
                break;
            case 18:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "owner";
                break;
        }
        if (i7 == 1) {
            objArr[1] = "setOwner";
        } else if (i7 == 2) {
            objArr[1] = "setOriginal";
        } else if (i7 == 3) {
            objArr[1] = "setPreserveSourceElement";
        } else if (i7 == 5) {
            objArr[1] = "setReturnType";
        } else if (i7 == 7) {
            objArr[1] = "setModality";
        } else if (i7 == 9) {
            objArr[1] = "setVisibility";
        } else if (i7 == 11) {
            objArr[1] = "setKind";
        } else if (i7 == 19) {
            objArr[1] = "setName";
        } else if (i7 == 13) {
            objArr[1] = "setTypeParameters";
        } else if (i7 == 14) {
            objArr[1] = "setDispatchReceiverParameter";
        } else if (i7 == 16) {
            objArr[1] = "setSubstitution";
        } else if (i7 != 17) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
        } else {
            objArr[1] = "setCopyOverrides";
        }
        switch (i7) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                break;
            case 4:
                objArr[2] = "setReturnType";
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 8:
                objArr[2] = "setVisibility";
                break;
            case 10:
                objArr[2] = "setKind";
                break;
            case 12:
                objArr[2] = "setTypeParameters";
                break;
            case 15:
                objArr[2] = "setSubstitution";
                break;
            case 18:
                objArr[2] = "setName";
                break;
            default:
                objArr[2] = "setOwner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 != 1 && i7 != 2 && i7 != 3 && i7 != 5 && i7 != 7 && i7 != 9 && i7 != 11 && i7 != 19 && i7 != 13 && i7 != 14 && i7 != 16 && i7 != 17) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public y0.X b(int i7, ArrayList arrayList, L0.V v10) {
        if (!arrayList.isEmpty()) {
            this.j = v10;
            for (int i9 = i7; i9 < arrayList.size() + i7; i9++) {
                K k = (K) arrayList.get(i9 - i7);
                ArrayList arrayList2 = (ArrayList) this.f2658b;
                if (i9 > 0) {
                    K k9 = (K) arrayList2.get(i9 - 1);
                    k.f2655d = k9.f2652a.f5209n.f5189b.n() + k9.f2655d;
                    k.f2656e = false;
                    k.f2654c.clear();
                } else {
                    k.f2655d = 0;
                    k.f2656e = false;
                    k.f2654c.clear();
                }
                int iN = k.f2652a.f5209n.f5189b.n();
                for (int i10 = i9; i10 < arrayList2.size(); i10++) {
                    ((K) arrayList2.get(i10)).f2655d += iN;
                }
                arrayList2.add(i9, k);
                ((HashMap) this.f2660d).put(k.f2653b, k);
                if (this.f2657a) {
                    g(k);
                    if (((IdentityHashMap) this.f2659c).isEmpty()) {
                        ((HashSet) this.f2665i).add(k);
                    } else {
                        J j = (J) ((HashMap) this.f2661e).get(k);
                        if (j != null) {
                            j.f2649a.b(j.f2650b);
                        }
                    }
                }
            }
        }
        return d();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public na.C4051G c() {
        /*
            Method dump skipped, instruction units count: 618
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.L.c():na.G");
    }

    public y0.X d() {
        ArrayList arrayList = (ArrayList) this.f2658b;
        if (arrayList.isEmpty()) {
            return y0.X.f39025a;
        }
        int iN = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            K k = (K) arrayList.get(i7);
            k.f2655d = iN;
            iN += k.f2652a.f5209n.f5189b.n();
        }
        return new P(arrayList, (L0.V) this.j);
    }

    public void e() {
        Iterator it = ((HashSet) this.f2665i).iterator();
        while (it.hasNext()) {
            K k = (K) it.next();
            if (k.f2654c.isEmpty()) {
                J j = (J) ((HashMap) this.f2661e).get(k);
                if (j != null) {
                    j.f2649a.b(j.f2650b);
                }
                it.remove();
            }
        }
    }

    public void f(K k) {
        if (k.f2656e && k.f2654c.isEmpty()) {
            J j = (J) ((HashMap) this.f2661e).remove(k);
            j.getClass();
            I i7 = j.f2650b;
            AbstractC0529a abstractC0529a = j.f2649a;
            abstractC0529a.l(i7);
            Y1.h hVar = j.f2651c;
            abstractC0529a.o(hVar);
            abstractC0529a.n(hVar);
            ((HashSet) this.f2665i).remove(k);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [F0.I, L0.w] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void g(K k) {
        L0.r rVar = k.f2652a;
        ?? r12 = new InterfaceC0550w() { // from class: F0.I
            @Override // L0.InterfaceC0550w
            public final void a(AbstractC0529a abstractC0529a, y0.X x3) {
                ((B) this.f2648a.f2662f).f2594h.c(22);
            }
        };
        Y1.h hVar = new Y1.h(this, k);
        ((HashMap) this.f2661e).put(k, new J(rVar, r12, hVar));
        int i7 = A0.A.f7a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(looperMyLooper, null);
        rVar.getClass();
        I0.d dVar = rVar.f5144c;
        dVar.getClass();
        L0.z zVar = new L0.z();
        zVar.f5230a = handler;
        zVar.f5231b = hVar;
        dVar.f3885c.add(zVar);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        new Handler(looperMyLooper2, null);
        I0.d dVar2 = rVar.f5145d;
        dVar2.getClass();
        I0.c cVar = new I0.c();
        cVar.f3882a = hVar;
        dVar2.f3885c.add(cVar);
        rVar.h(r12, (O0.e) this.k);
    }

    public void h(InterfaceC0548u interfaceC0548u) {
        IdentityHashMap identityHashMap = (IdentityHashMap) this.f2659c;
        K k = (K) identityHashMap.remove(interfaceC0548u);
        k.getClass();
        k.f2652a.k(interfaceC0548u);
        k.f2654c.remove(((C0543o) interfaceC0548u).f5196a);
        if (!identityHashMap.isEmpty()) {
            e();
        }
        f(k);
    }

    public void i(int i7, int i9) {
        for (int i10 = i9 - 1; i10 >= i7; i10--) {
            ArrayList arrayList = (ArrayList) this.f2658b;
            K k = (K) arrayList.remove(i10);
            ((HashMap) this.f2660d).remove(k.f2653b);
            int i11 = -k.f2652a.f5209n.f5189b.n();
            for (int i12 = i10; i12 < arrayList.size(); i12++) {
                ((K) arrayList.get(i12)).f2655d += i11;
            }
            k.f2656e = true;
            if (this.f2657a) {
                f(k);
            }
        }
    }

    public L(C4051G c4051g) {
        this.k = c4051g;
        this.f2658b = c4051g.d();
        this.f2659c = c4051g.h();
        this.f2660d = c4051g.getVisibility();
        this.f2661e = null;
        this.f2662f = c4051g.getKind();
        this.f2663g = Za.X.f8960a;
        this.f2657a = true;
        this.f2664h = c4051g.f35069t;
        this.f2665i = c4051g.getName();
        this.j = c4051g.getType();
    }
}
