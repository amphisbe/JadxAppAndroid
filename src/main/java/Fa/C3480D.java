package fa;

import K9.AbstractC0528l;
import aa.C0710f;
import ea.B0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fa.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3480D implements InterfaceC3487g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC3487g f31943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Member f31944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a2.f f31945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0710f[] f31946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f31947f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081 A[LOOP:1: B:25:0x007b->B:27:0x0081, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f1  */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v42, types: [aa.d, aa.f] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C3480D(fa.InterfaceC3487g r11, ka.InterfaceC3827v r12, boolean r13) {
        /*
            Method dump skipped, instruction units count: 914
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fa.C3480D.<init>(fa.g, ka.v, boolean):void");
    }

    @Override // fa.InterfaceC3487g
    public final List a() {
        return this.f31943b.a();
    }

    @Override // fa.InterfaceC3487g
    public final Member b() {
        return this.f31944c;
    }

    public final C0710f c(int i7) {
        C0710f[] c0710fArr = this.f31946e;
        if (i7 >= 0 && i7 < c0710fArr.length) {
            return c0710fArr[i7];
        }
        if (c0710fArr.length == 0) {
            return new C0710f(i7, i7, 1);
        }
        int length = ((C0710f) AbstractC0528l.A0(c0710fArr)).f9127b + 1 + (i7 - c0710fArr.length);
        return new C0710f(length, length, 1);
    }

    @Override // fa.InterfaceC3487g
    public final Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        Method method;
        Object objInvoke;
        Object objE;
        Object objE2;
        Intrinsics.checkNotNullParameter(args, "args");
        a2.f fVar = this.f31945d;
        C0710f c0710f = (C0710f) fVar.f9076b;
        List[] listArr = (List[]) fVar.f9077c;
        if (!c0710f.isEmpty()) {
            boolean z3 = this.f31947f;
            int i7 = c0710f.f9127b;
            int i9 = c0710f.f9126a;
            if (z3) {
                L9.c cVar = new L9.c(args.length);
                for (int i10 = 0; i10 < i9; i10++) {
                    cVar.add(args[i10]);
                }
                if (i9 <= i7) {
                    while (true) {
                        List<Method> list = listArr[i9];
                        Object obj = args[i9];
                        if (list != null) {
                            for (Method method2 : list) {
                                if (obj != null) {
                                    objE2 = method2.invoke(obj, null);
                                } else {
                                    Class<?> returnType = method2.getReturnType();
                                    Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
                                    objE2 = B0.e(returnType);
                                }
                                cVar.add(objE2);
                            }
                        } else {
                            cVar.add(obj);
                        }
                        if (i9 == i7) {
                            break;
                        }
                        i9++;
                    }
                }
                int i11 = i7 + 1;
                Intrinsics.checkNotNullParameter(args, "<this>");
                int length = args.length - 1;
                if (i11 <= length) {
                    while (true) {
                        cVar.add(args[i11]);
                        if (i11 == length) {
                            break;
                        }
                        i11++;
                    }
                }
                args = Yb.l.I(cVar).toArray(new Object[0]);
            } else {
                int length2 = args.length;
                Object[] objArr = new Object[length2];
                for (int i12 = 0; i12 < length2; i12++) {
                    if (i12 > i7 || i9 > i12) {
                        objE = args[i12];
                    } else {
                        List list2 = listArr[i12];
                        Method method3 = list2 != null ? (Method) K9.t.T0(list2) : null;
                        objE = args[i12];
                        if (method3 != null) {
                            if (objE != null) {
                                objE = method3.invoke(objE, null);
                            } else {
                                Class<?> returnType2 = method3.getReturnType();
                                Intrinsics.checkNotNullExpressionValue(returnType2, "getReturnType(...)");
                                objE = B0.e(returnType2);
                            }
                        }
                    }
                    objArr[i12] = objE;
                }
                args = objArr;
            }
        }
        Object objCall = this.f31943b.call(args);
        return (objCall == O9.a.f6161a || (method = (Method) fVar.f9078d) == null || (objInvoke = method.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    @Override // fa.InterfaceC3487g
    public final Type getReturnType() {
        return this.f31943b.getReturnType();
    }
}
