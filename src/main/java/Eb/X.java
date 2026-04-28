package Eb;

import ba.InterfaceC0984A;
import ba.InterfaceC0985B;
import ba.InterfaceC0999d;
import ba.InterfaceC1000e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Cb.g[] f2470a = new Cb.g[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ab.c[] f2471b = new Ab.c[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f2472c = new Object();

    public static final H a(Ab.c primitiveSerializer, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(primitiveSerializer, "primitiveSerializer");
        return new H(name, new I(primitiveSerializer));
    }

    public static final Set b(Cb.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        if (gVar instanceof InterfaceC0439k) {
            return ((InterfaceC0439k) gVar).a();
        }
        HashSet hashSet = new HashSet(gVar.d());
        int iD = gVar.d();
        for (int i7 = 0; i7 < iD; i7++) {
            hashSet.add(gVar.e(i7));
        }
        return hashSet;
    }

    public static final Cb.g[] c(List list) {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        if (list != null) {
            Object[] array = list.toArray(new Cb.g[0]);
            Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            Cb.g[] gVarArr = (Cb.g[]) array;
            if (gVarArr != null) {
                return gVarArr;
            }
        }
        return f2470a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01d1 A[Catch: NoSuchFieldException -> 0x01d4, TRY_LEAVE, TryCatch #4 {NoSuchFieldException -> 0x01d4, blocks: (B:104:0x01c6, B:106:0x01cd, B:108:0x01d1), top: B:128:0x01c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01d4 A[PHI: r3
  0x01d4: PHI (r3v16 Ab.c) = (r3v15 Ab.c), (r3v23 Ab.c), (r3v24 Ab.c) binds: [B:96:0x01b7, B:123:0x01d4, B:107:0x01cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final Ab.c d(ba.InterfaceC0999d r17, Ab.c... r18) {
        /*
            Method dump skipped, instruction units count: 521
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Eb.X.d(ba.d, Ab.c[]):Ab.c");
    }

    public static final int e(Cb.g gVar, Cb.g[] typeParams) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Intrinsics.checkNotNullParameter(typeParams, "typeParams");
        int iHashCode = (gVar.h().hashCode() * 31) + Arrays.hashCode(typeParams);
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        int iD = gVar.d();
        int i7 = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iD > 0)) {
                break;
            }
            int i9 = iD - 1;
            int i10 = i7 * 31;
            String strH = gVar.g(gVar.d() - iD).h();
            if (strH != null) {
                iHashCode2 = strH.hashCode();
            }
            i7 = i10 + iHashCode2;
            iD = i9;
        }
        int iD2 = gVar.d();
        int iHashCode3 = 1;
        while (true) {
            if (!(iD2 > 0)) {
                return (((iHashCode * 31) + i7) * 31) + iHashCode3;
            }
            int i11 = iD2 - 1;
            int i12 = iHashCode3 * 31;
            U8.b kind = gVar.g(gVar.d() - iD2).getKind();
            iHashCode3 = i12 + (kind != null ? kind.hashCode() : 0);
            iD2 = i11;
        }
    }

    public static final InterfaceC0999d f(InterfaceC0984A interfaceC0984A) {
        Intrinsics.checkNotNullParameter(interfaceC0984A, "<this>");
        InterfaceC1000e classifier = interfaceC0984A.getClassifier();
        if (classifier instanceof InterfaceC0999d) {
            return (InterfaceC0999d) classifier;
        }
        if (!(classifier instanceof InterfaceC0985B)) {
            throw new IllegalStateException(("Only KClass supported as classifier, got " + classifier).toString());
        }
        throw new IllegalStateException(("Captured type paramerer " + classifier + " from generic non-reified function. Such functionality cannot be supported as " + classifier + " is erased, either specify serializer explicitly or make calling function inline with reified " + classifier).toString());
    }

    public static final void g(InterfaceC0999d interfaceC0999d) {
        Intrinsics.checkNotNullParameter(interfaceC0999d, "<this>");
        throw new Ab.i("Serializer for class '" + interfaceC0999d.getSimpleName() + "' is not found.\nMark the class as @Serializable or provide the serializer explicitly.");
    }

    public static final void h(int i7, int i9, Cb.g descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        ArrayList missingFields = new ArrayList();
        int i10 = (~i7) & i9;
        for (int i11 = 0; i11 < 32; i11++) {
            if ((i10 & 1) != 0) {
                missingFields.add(descriptor.e(i11));
            }
            i10 >>>= 1;
        }
        String serialName = descriptor.h();
        Intrinsics.checkNotNullParameter(missingFields, "missingFields");
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        throw new Ab.d(missingFields, missingFields.size() == 1 ? com.mbridge.msdk.video.bt.component.e.j(new StringBuilder("Field '"), (String) missingFields.get(0), "' is required for type with serial name '", serialName, "', but it was missing") : "Fields " + missingFields + " are required for type with serial name '" + serialName + "', but they were missing", null);
    }

    public static final void i(String str, InterfaceC0999d baseClass) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        String str2 = "in the scope of '" + baseClass.getSimpleName() + '\'';
        throw new Ab.i(str == null ? Z1.a.l("Class discriminator was missing and no default polymorphic serializers were registered ", str2) : AbstractC4549a.i("Class '", str, "' is not registered for polymorphic serialization ", str2, ".\nMark the base class as 'sealed' or register the serializer explicitly."));
    }
}
