package Aa;

import K9.A;
import K9.B;
import K9.F;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public J9.j f308c;

    public r(qc.c cVar, String functionName) {
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        this.f306a = functionName;
        this.f307b = new ArrayList();
        this.f308c = new J9.j(ExifInterface.GPS_MEASUREMENT_INTERRUPTED, null);
    }

    public final void a(String type, g... qualifiers) {
        v vVar;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        ArrayList arrayList = this.f307b;
        if (qualifiers.length == 0) {
            vVar = null;
        } else {
            Intrinsics.checkNotNullParameter(qualifiers, "<this>");
            Cb.j jVar = new Cb.j(new C4.i(qualifiers, 2));
            int iA = F.A(K9.q.k0(jVar, 10));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            Iterator it = jVar.iterator();
            while (true) {
                B b8 = (B) it;
                if (!b8.f4857b.hasNext()) {
                    break;
                }
                A a3 = (A) b8.next();
                linkedHashMap.put(Integer.valueOf(a3.f4854a), (g) a3.f4855b);
            }
            vVar = new v(linkedHashMap);
        }
        arrayList.add(new J9.j(type, vVar));
    }

    public final void b(Qa.c type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f308c = new J9.j(type.c(), null);
    }

    public final void c(String type, g... qualifiers) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        Intrinsics.checkNotNullParameter(qualifiers, "<this>");
        Cb.j jVar = new Cb.j(new C4.i(qualifiers, 2));
        int iA = F.A(K9.q.k0(jVar, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        Iterator it = jVar.iterator();
        while (true) {
            B b8 = (B) it;
            if (!b8.f4857b.hasNext()) {
                this.f308c = new J9.j(type, new v(linkedHashMap));
                return;
            } else {
                A a3 = (A) b8.next();
                linkedHashMap.put(Integer.valueOf(a3.f4854a), (g) a3.f4855b);
            }
        }
    }
}
