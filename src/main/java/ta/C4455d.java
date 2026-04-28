package ta;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ka.InterfaceC3811f;
import kotlin.jvm.internal.Intrinsics;
import la.InterfaceC3855b;
import la.InterfaceC3861h;

/* JADX INFO: renamed from: ta.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4455d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f37568c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f37569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f37570b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (EnumC4453b enumC4453b : EnumC4453b.values()) {
            String str = enumC4453b.f37559a;
            if (linkedHashMap.get(str) == null) {
                linkedHashMap.put(str, enumC4453b);
            }
        }
        f37568c = linkedHashMap;
    }

    public C4455d(u javaTypeEnhancementState) {
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f37569a = javaTypeEnhancementState;
        this.f37570b = new ConcurrentHashMap();
    }

    public static ArrayList a(Object obj, boolean z3) {
        InterfaceC3855b interfaceC3855b = (InterfaceC3855b) obj;
        Intrinsics.checkNotNullParameter(interfaceC3855b, "<this>");
        Map mapA = interfaceC3855b.a();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mapA.entrySet()) {
            K9.r.o0((!z3 || Intrinsics.areEqual((Ia.f) entry.getKey(), y.f37612b)) ? k((Na.g) entry.getValue()) : K9.w.f4882a, arrayList);
        }
        return arrayList;
    }

    public static Object d(Object obj, Ia.c cVar) {
        for (Object obj2 : f(obj)) {
            if (Intrinsics.areEqual(e(obj2), cVar)) {
                return obj2;
            }
        }
        return null;
    }

    public static Ia.c e(Object obj) {
        InterfaceC3855b interfaceC3855b = (InterfaceC3855b) obj;
        Intrinsics.checkNotNullParameter(interfaceC3855b, "<this>");
        return interfaceC3855b.b();
    }

    public static Iterable f(Object obj) {
        InterfaceC3861h annotations;
        InterfaceC3855b interfaceC3855b = (InterfaceC3855b) obj;
        Intrinsics.checkNotNullParameter(interfaceC3855b, "<this>");
        InterfaceC3811f interfaceC3811fD = Pa.e.d(interfaceC3855b);
        return (interfaceC3811fD == null || (annotations = interfaceC3811fD.getAnnotations()) == null) ? K9.w.f4882a : annotations;
    }

    public static boolean g(Object obj, Ia.c cVar) {
        Iterable iterableF = f(obj);
        if ((iterableF instanceof Collection) && ((Collection) iterableF).isEmpty()) {
            return false;
        }
        Iterator it = iterableF.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(e(it.next()), cVar)) {
                return true;
            }
        }
        return false;
    }

    public static List k(Na.g gVar) {
        if (!(gVar instanceof Na.b)) {
            return gVar instanceof Na.i ? Yb.l.X(((Na.i) gVar).f5981c.c()) : K9.w.f4882a;
        }
        Iterable iterable = (Iterable) ((Na.b) gVar).f5978a;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            K9.r.o0(k((Na.g) it.next()), arrayList);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c  */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ta.v b(ta.v r12, la.InterfaceC3861h r13) {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ta.C4455d.b(ta.v, la.h):ta.v");
    }

    public final Aa.k c(W9.l lVar, Object obj) {
        Aa.k kVarH;
        Aa.k kVarH2 = h(obj, ((Boolean) lVar.invoke(obj)).booleanValue());
        if (kVarH2 != null) {
            return kVarH2;
        }
        Object objJ = j(obj);
        if (objJ == null) {
            return null;
        }
        EnumC4449C enumC4449CI = i(obj);
        if (enumC4449CI == null) {
            enumC4449CI = this.f37569a.f37601a.f37605a;
        }
        enumC4449CI.getClass();
        if (enumC4449CI == EnumC4449C.f37515b || (kVarH = h(objJ, ((Boolean) lVar.invoke(objJ)).booleanValue())) == null) {
            return null;
        }
        return Aa.k.a(kVarH, null, enumC4449CI == EnumC4449C.f37516c, 1);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0085, code lost:
    
        if (r6.equals("ALWAYS") != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009a, code lost:
    
        if (r6.equals("NEVER") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a3, code lost:
    
        if (r6.equals("MAYBE") == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a6, code lost:
    
        r6 = Aa.j.f285b;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Aa.k h(java.lang.Object r6, boolean r7) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ta.C4455d.h(java.lang.Object, boolean):Aa.k");
    }

    public final EnumC4449C i(Object obj) {
        String str;
        u uVar = this.f37569a;
        EnumC4449C enumC4449C = (EnumC4449C) uVar.f37601a.f37607c.get(e(obj));
        if (enumC4449C != null) {
            return enumC4449C;
        }
        Object objD = d(obj, AbstractC4454c.f37563d);
        if (objD == null || (str = (String) K9.t.D0(a(objD, false))) == null) {
            return null;
        }
        EnumC4449C enumC4449C2 = uVar.f37601a.f37606b;
        if (enumC4449C2 != null) {
            return enumC4449C2;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return EnumC4449C.f37515b;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return EnumC4449C.f37517d;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return EnumC4449C.f37516c;
        }
        return null;
    }

    public final Object j(Object annotation) {
        Object objJ;
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        if (this.f37569a.f37601a.f37608d) {
            return null;
        }
        if (K9.t.v0(AbstractC4454c.f37567h, e(annotation)) || g(annotation, AbstractC4454c.f37561b)) {
            return annotation;
        }
        if (!g(annotation, AbstractC4454c.f37560a)) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.f37570b;
        InterfaceC3855b interfaceC3855b = (InterfaceC3855b) annotation;
        Intrinsics.checkNotNullParameter(interfaceC3855b, "<this>");
        InterfaceC3811f interfaceC3811fD = Pa.e.d(interfaceC3855b);
        Intrinsics.checkNotNull(interfaceC3811fD);
        Object obj = concurrentHashMap.get(interfaceC3811fD);
        if (obj != null) {
            return obj;
        }
        Iterator it = f(annotation).iterator();
        while (true) {
            if (!it.hasNext()) {
                objJ = null;
                break;
            }
            objJ = j(it.next());
            if (objJ != null) {
                break;
            }
        }
        if (objJ == null) {
            return null;
        }
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(interfaceC3811fD, objJ);
        return objPutIfAbsent == null ? objJ : objPutIfAbsent;
    }
}
