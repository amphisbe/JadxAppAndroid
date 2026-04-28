package androidx.fragment.app;

import M.AbstractC0561e0;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.fragment.app.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0780s extends M0 {
    public static void r(r.e eVar, View view) {
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        String strK = M.S.k(view);
        if (strK != null) {
            eVar.put(strK, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View child = viewGroup.getChildAt(i7);
                if (child.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(child, "child");
                    r(eVar, child);
                }
            }
        }
    }

    public static void s(r.e eVar, Collection collection) {
        Set entries = eVar.entrySet();
        Intrinsics.checkNotNullExpressionValue(entries, "entries");
        Ab.a predicate = new Ab.a(collection, 12);
        Intrinsics.checkNotNullParameter(entries, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator it = ((Ja.G) entries).iterator();
        while (it.hasNext()) {
            if (!((Boolean) predicate.invoke(it.next())).booleanValue()) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x040b A[LOOP:17: B:126:0x0405->B:128:0x040b, LOOP_END] */
    @Override // androidx.fragment.app.M0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.util.ArrayList r28, boolean r29) {
        /*
            Method dump skipped, instruction units count: 1315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0780s.b(java.util.ArrayList, boolean):void");
    }
}
