package fa;

import Za.AbstractC0664c;
import Za.AbstractC0685y;
import androidx.exifinterface.media.ExifInterface;
import ea.B0;
import ea.G;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import ka.InterfaceC3798M;
import ka.InterfaceC3811f;
import ka.InterfaceC3814i;
import ka.InterfaceC3827v;
import kotlin.jvm.internal.Intrinsics;
import qa.AbstractC4285c;
import w2.AbstractC4550a;

/* JADX INFO: renamed from: fa.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3479C implements InterfaceC3487g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f31937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f31938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f31939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f31940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f31941e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.ArrayList] */
    public C3479C(InterfaceC3827v descriptor, G container, String constructorDesc, List originalParameters) {
        ?? X9;
        Method methodR;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(constructorDesc, "constructorDesc");
        Intrinsics.checkNotNullParameter(originalParameters, "originalParameters");
        Method methodC = container.c("constructor-impl", constructorDesc);
        Intrinsics.checkNotNull(methodC);
        this.f31937a = methodC;
        Method methodC2 = container.c("box-impl", mb.u.Y(constructorDesc, ExifInterface.GPS_MEASUREMENT_INTERRUPTED) + AbstractC4285c.b(container.getJClass()));
        Intrinsics.checkNotNull(methodC2);
        this.f31938b = methodC2;
        List list = originalParameters;
        ArrayList arrayList = new ArrayList(K9.q.k0(list, 10));
        Iterator it = list.iterator();
        while (true) {
            List listX = null;
            if (!it.hasNext()) {
                break;
            }
            AbstractC0685y type = ((InterfaceC3798M) it.next()).getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            Za.B b8 = AbstractC0664c.b(type);
            ArrayList arrayListS = AbstractC4550a.s(b8);
            if (arrayListS == null) {
                Class clsB = AbstractC4550a.B(b8);
                if (clsB != null && (methodR = AbstractC4550a.r(clsB, descriptor)) != null) {
                    listX = Yb.l.X(methodR);
                }
            } else {
                listX = arrayListS;
            }
            arrayList.add(listX);
        }
        this.f31939c = arrayList;
        ArrayList arrayList2 = new ArrayList(K9.q.k0(list, 10));
        int i7 = 0;
        for (Object obj : list) {
            int i9 = i7 + 1;
            if (i7 < 0) {
                K9.p.j0();
                throw null;
            }
            InterfaceC3814i interfaceC3814iD = ((InterfaceC3798M) obj).getType().h0().d();
            Intrinsics.checkNotNull(interfaceC3814iD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            InterfaceC3811f interfaceC3811f = (InterfaceC3811f) interfaceC3814iD;
            List list2 = (List) this.f31939c.get(i7);
            if (list2 != null) {
                List list3 = list2;
                X9 = new ArrayList(K9.q.k0(list3, 10));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    X9.add(((Method) it2.next()).getReturnType());
                }
            } else {
                Class clsK = B0.k(interfaceC3811f);
                Intrinsics.checkNotNull(clsK);
                X9 = Yb.l.X(clsK);
            }
            arrayList2.add(X9);
            i7 = i9;
        }
        this.f31940d = arrayList2;
        this.f31941e = K9.q.l0(arrayList2);
    }

    @Override // fa.InterfaceC3487g
    public final List a() {
        return this.f31941e;
    }

    @Override // fa.InterfaceC3487g
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    @Override // fa.InterfaceC3487g
    public final Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        ?? X9;
        Intrinsics.checkNotNullParameter(args, "args");
        ArrayList other = this.f31939c;
        Intrinsics.checkNotNullParameter(args, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        int length = args.length;
        ArrayList<J9.j> arrayList = new ArrayList(Math.min(K9.q.k0(other, 10), length));
        int i7 = 0;
        for (Object obj : other) {
            if (i7 >= length) {
                break;
            }
            arrayList.add(new J9.j(args[i7], obj));
            i7++;
        }
        ArrayList arrayList2 = new ArrayList();
        for (J9.j jVar : arrayList) {
            Object obj2 = jVar.f4471a;
            List list = (List) jVar.f4472b;
            if (list != null) {
                List list2 = list;
                X9 = new ArrayList(K9.q.k0(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    X9.add(((Method) it.next()).invoke(obj2, null));
                }
            } else {
                X9 = Yb.l.X(obj2);
            }
            K9.r.o0((Iterable) X9, arrayList2);
        }
        Object[] array = arrayList2.toArray(new Object[0]);
        this.f31937a.invoke(null, Arrays.copyOf(array, array.length));
        return this.f31938b.invoke(null, Arrays.copyOf(array, array.length));
    }

    @Override // fa.InterfaceC3487g
    public final Type getReturnType() {
        Class<?> returnType = this.f31938b.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        return returnType;
    }
}
