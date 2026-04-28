package fa;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import qa.AbstractC4285c;

/* JADX INFO: renamed from: fa.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3483c implements InterfaceC3487g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f31954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f31955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC3481a f31956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f31957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f31958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f31959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f31960g;

    public C3483c(Class jClass, ArrayList parameterNames, EnumC3481a callMode, EnumC3482b origin, List methods) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(parameterNames, "parameterNames");
        Intrinsics.checkNotNullParameter(callMode, "callMode");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(methods, "methods");
        this.f31954a = jClass;
        this.f31955b = parameterNames;
        this.f31956c = callMode;
        this.f31957d = methods;
        List list = methods;
        ArrayList arrayList = new ArrayList(K9.q.k0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Method) it.next()).getGenericReturnType());
        }
        this.f31958e = arrayList;
        List list2 = this.f31957d;
        ArrayList arrayList2 = new ArrayList(K9.q.k0(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            Intrinsics.checkNotNull(returnType);
            List list3 = AbstractC4285c.f36411a;
            Intrinsics.checkNotNullParameter(returnType, "<this>");
            Class<?> cls = (Class) AbstractC4285c.f36413c.get(returnType);
            if (cls != null) {
                returnType = cls;
            }
            arrayList2.add(returnType);
        }
        this.f31959f = arrayList2;
        List list4 = this.f31957d;
        ArrayList arrayList3 = new ArrayList(K9.q.k0(list4, 10));
        Iterator it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((Method) it3.next()).getDefaultValue());
        }
        this.f31960g = arrayList3;
        if (this.f31956c == EnumC3481a.f31949b && origin == EnumC3482b.f31951a && !K9.t.N0(this.f31955b, AppMeasurementSdk.ConditionalUserProperty.VALUE).isEmpty()) {
            throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
        }
    }

    @Override // fa.InterfaceC3487g
    public final List a() {
        return this.f31958e;
    }

    @Override // fa.InterfaceC3487g
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    @Override // fa.InterfaceC3487g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object call(java.lang.Object[] r18) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fa.C3483c.call(java.lang.Object[]):java.lang.Object");
    }

    @Override // fa.InterfaceC3487g
    public final Type getReturnType() {
        return this.f31954a;
    }

    public /* synthetic */ C3483c(Class cls, ArrayList arrayList, EnumC3481a enumC3481a) {
        EnumC3482b enumC3482b = EnumC3482b.f31952b;
        ArrayList arrayList2 = new ArrayList(K9.q.k0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(cls.getDeclaredMethod((String) it.next(), null));
        }
        this(cls, arrayList, enumC3481a, enumC3482b, arrayList2);
    }
}
