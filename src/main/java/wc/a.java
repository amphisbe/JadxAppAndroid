package wc;

import Pb.C0612u;
import Pb.E;
import Pb.F;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f38662a = 0;

    static {
        Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    }

    public static F a(String str, List list) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        E e2 = new E();
        e2.d(str, null);
        F fA = e2.a();
        if (list == null || list.size() == 0) {
            return fA;
        }
        E eF = fA.f();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            qc.b bVar = (qc.b) it.next();
            String name = bVar.f36526a;
            Object obj = bVar.f36527b;
            String string = obj == null ? null : obj.toString();
            Intrinsics.checkNotNullParameter(name, "name");
            if (eF.f6411g == null) {
                eF.f6411g = new ArrayList();
            }
            ArrayList arrayList = eF.f6411g;
            Intrinsics.checkNotNull(arrayList);
            arrayList.add(C0612u.d(name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219));
            ArrayList arrayList2 = eF.f6411g;
            Intrinsics.checkNotNull(arrayList2);
            arrayList2.add(string != null ? C0612u.d(string, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219) : null);
        }
        return eF.a();
    }
}
