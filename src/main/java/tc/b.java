package tc;

import Pb.C0612u;
import Pb.C0617z;
import Pb.J;
import Pb.K;
import Pb.L;
import Pb.U;
import Pb.V;
import dc.C3340k;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import r6.C4350b;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public J f37700h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f37701i;
    public ArrayList j;

    @Override // tc.a
    public final a a(Object obj, String str) {
        if (obj != null) {
            qc.b bVar = new qc.b(str, obj);
            ArrayList arrayList = this.j;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.j = arrayList;
            }
            arrayList.add(bVar);
        }
        return this;
    }

    @Override // tc.a
    public final String b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f37697e;
        ArrayList arrayList3 = this.j;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        if (arrayList3 != null) {
            arrayList.addAll(arrayList3);
        }
        return wc.a.a(this.f37693a, wc.d.b(arrayList)).f6421i;
    }

    @Override // tc.a
    public final V c() {
        return d();
    }

    @Override // tc.a
    public final V d() {
        J type = this.f37700h;
        if (!(type != null)) {
            ArrayList<qc.b> arrayList = this.j;
            int i7 = wc.a.f38662a;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (arrayList != null) {
                for (qc.b bVar : arrayList) {
                    Object obj = bVar.f36527b;
                    if (obj != null) {
                        String value = obj.toString();
                        String name = bVar.f36526a;
                        Intrinsics.checkNotNullParameter(name, "name");
                        Intrinsics.checkNotNullParameter(value, "value");
                        arrayList2.add(C0612u.d(name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, null, 91));
                        arrayList3.add(C0612u.d(value, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, null, 91));
                    }
                }
            }
            return new C0617z(arrayList2, arrayList3);
        }
        ArrayList<qc.b> arrayList4 = this.j;
        ArrayList<K> arrayList5 = this.f37701i;
        int i9 = wc.a.f38662a;
        String boundary = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(boundary, "randomUUID().toString()");
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        C3340k c3340k = C3340k.f31224d;
        C3340k c3340kR = C4350b.r(boundary);
        J j = L.f6429e;
        ArrayList arrayList6 = new ArrayList();
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Intrinsics.areEqual(type.f6425b, "multipart")) {
            throw new IllegalArgumentException(("multipart != " + type).toString());
        }
        if (arrayList4 != null) {
            for (qc.b bVar2 : arrayList4) {
                Object obj2 = bVar2.f36527b;
                if (obj2 != null) {
                    String value2 = obj2.toString();
                    String name2 = bVar2.f36526a;
                    Intrinsics.checkNotNullParameter(name2, "name");
                    Intrinsics.checkNotNullParameter(value2, "value");
                    Intrinsics.checkNotNullParameter(name2, "name");
                    Intrinsics.checkNotNullParameter(value2, "value");
                    V.Companion.getClass();
                    K part = T8.a.h(name2, null, U.b(value2, null));
                    Intrinsics.checkNotNullParameter(part, "part");
                    arrayList6.add(part);
                }
            }
        }
        if (arrayList5 != null) {
            for (K part2 : arrayList5) {
                Intrinsics.checkNotNullParameter(part2, "part");
                arrayList6.add(part2);
            }
        }
        if (arrayList6.isEmpty()) {
            throw new IllegalStateException("Multipart body must have at least one part.");
        }
        return new L(c3340kR, type, Qb.c.w(arrayList6));
    }

    public final String toString() {
        String str = this.f37693a;
        if (str.startsWith("http")) {
            str = wc.a.a(this.f37693a, this.f37697e).f6421i;
        }
        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("FormParam{url = ", str, " bodyParam = ");
        sbK.append(this.j);
        sbK.append('}');
        return sbK.toString();
    }
}
