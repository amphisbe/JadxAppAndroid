package ha;

import K9.F;
import Za.AbstractC0685y;
import Za.c0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import ka.InterfaceC3792G;
import ka.InterfaceC3814i;
import ka.InterfaceC3817l;
import kotlin.jvm.internal.Intrinsics;
import na.AbstractC4046B;

/* JADX INFO: loaded from: classes4.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f32941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f32942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap f32943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashSet f32944d;

    static {
        s[] sVarArrValues = s.values();
        ArrayList arrayList = new ArrayList(sVarArrValues.length);
        for (s sVar : sVarArrValues) {
            arrayList.add(sVar.f32939b);
        }
        f32941a = K9.t.g1(arrayList);
        r[] rVarArrValues = r.values();
        ArrayList arrayList2 = new ArrayList(rVarArrValues.length);
        for (r rVar : rVarArrValues) {
            arrayList2.add(rVar.f32936a);
        }
        K9.t.g1(arrayList2);
        f32942b = new HashMap();
        f32943c = new HashMap();
        F.z(new J9.j(r.f32931b, Ia.f.e("ubyteArrayOf")), new J9.j(r.f32932c, Ia.f.e("ushortArrayOf")), new J9.j(r.f32933d, Ia.f.e("uintArrayOf")), new J9.j(r.f32934e, Ia.f.e("ulongArrayOf")));
        s[] sVarArrValues2 = s.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (s sVar2 : sVarArrValues2) {
            linkedHashSet.add(sVar2.f32940c.f());
        }
        f32944d = linkedHashSet;
        for (s sVar3 : s.values()) {
            HashMap map = f32942b;
            Ia.b bVar = sVar3.f32940c;
            Ia.b bVar2 = sVar3.f32938a;
            map.put(bVar, bVar2);
            f32943c.put(bVar2, sVar3.f32940c);
        }
    }

    public static final boolean a(AbstractC0685y type) {
        InterfaceC3814i descriptor;
        Intrinsics.checkNotNullParameter(type, "type");
        if (c0.l(type) || (descriptor = type.h0().d()) == null) {
            return false;
        }
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        InterfaceC3817l interfaceC3817lD = descriptor.d();
        return (interfaceC3817lD instanceof InterfaceC3792G) && Intrinsics.areEqual(((AbstractC4046B) ((InterfaceC3792G) interfaceC3817lD)).f35045e, p.f32924l) && f32941a.contains(descriptor.getName());
    }
}
