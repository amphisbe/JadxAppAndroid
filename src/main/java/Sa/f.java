package Sa;

import K9.w;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f7337c = new m();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f7338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f7340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f7341g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f7342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f7343i;
    public static final int j;
    public static final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f7344l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final f f7345m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final f f7346n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f f7347o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final f f7348p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final f f7349q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final ArrayList f7350r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final ArrayList f7351s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f7352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7353b;

    static {
        e eVar;
        int i7 = f7338d;
        int i9 = i7 << 1;
        f7339e = i7;
        int i10 = i7 << 2;
        f7340f = i9;
        int i11 = i7 << 3;
        f7341g = i10;
        int i12 = i7 << 4;
        f7342h = i11;
        int i13 = i7 << 5;
        f7343i = i12;
        j = i13;
        f7338d = i7 << 7;
        int i14 = (i7 << 6) - 1;
        k = i14;
        int i15 = i7 | i9 | i10;
        f7344l = i15;
        f7345m = new f(i14);
        f7346n = new f(i12 | i13);
        new f(i7);
        new f(i9);
        new f(i10);
        f7347o = new f(i15);
        new f(i11);
        f7348p = new f(i12);
        f7349q = new f(i13);
        new f(i9 | i12 | i13);
        Field[] fields = f.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields, "getFields(...)");
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            e eVar2 = null;
            if (!it.hasNext()) {
                break;
            }
            Field field2 = (Field) it.next();
            Object obj = field2.get(null);
            f fVar = obj instanceof f ? (f) obj : null;
            if (fVar != null) {
                String name = field2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                eVar2 = new e(fVar.f7353b, name);
            }
            if (eVar2 != null) {
                arrayList2.add(eVar2);
            }
        }
        f7350r = arrayList2;
        Field[] fields2 = f.class.getFields();
        Intrinsics.checkNotNullExpressionValue(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (Intrinsics.areEqual(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                eVar = new e(iIntValue, name2);
            } else {
                eVar = null;
            }
            if (eVar != null) {
                arrayList5.add(eVar);
            }
        }
        f7351s = arrayList5;
    }

    public f(int i7, List excludes) {
        Intrinsics.checkNotNullParameter(excludes, "excludes");
        this.f7352a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i7 &= ~((d) it.next()).a();
        }
        this.f7353b = i7;
    }

    public final boolean a(int i7) {
        return (i7 & this.f7353b) != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(f.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f7352a, fVar.f7352a) && this.f7353b == fVar.f7353b;
    }

    public final int hashCode() {
        return (this.f7352a.hashCode() * 31) + this.f7353b;
    }

    public final String toString() {
        Object next;
        Iterator it = f7350r.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((e) next).f7335a == this.f7353b) {
                break;
            }
        }
        e eVar = (e) next;
        String strJ0 = eVar != null ? eVar.f7336b : null;
        if (strJ0 == null) {
            ArrayList<e> arrayList = f7351s;
            ArrayList arrayList2 = new ArrayList();
            for (e eVar2 : arrayList) {
                String str = a(eVar2.f7335a) ? eVar2.f7336b : null;
                if (str != null) {
                    arrayList2.add(str);
                }
            }
            strJ0 = K9.t.J0(arrayList2, " | ", null, null, null, 62);
        }
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("DescriptorKindFilter(", strJ0, ", ");
        sbK.append(this.f7352a);
        sbK.append(')');
        return sbK.toString();
    }

    public /* synthetic */ f(int i7) {
        this(i7, w.f4882a);
    }
}
