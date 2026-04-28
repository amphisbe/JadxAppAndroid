package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import m.AbstractC3879d;

/* JADX INFO: renamed from: androidx.fragment.app.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0764h0 implements InterfaceC0760f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0766i0 f10029a;

    public C0764h0(AbstractC0766i0 abstractC0766i0) {
        this.f10029a = abstractC0766i0;
    }

    @Override // androidx.fragment.app.InterfaceC0760f0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        AbstractC0766i0 abstractC0766i0 = this.f10029a;
        abstractC0766i0.getClass();
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + abstractC0766i0.f10047a);
        }
        boolean zT = false;
        if (abstractC0766i0.f10050d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
        } else {
            C0749a c0749a = (C0749a) AbstractC3879d.j(1, abstractC0766i0.f10050d);
            abstractC0766i0.f10054h = c0749a;
            Iterator it = c0749a.f10162a.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((u0) it.next()).f10153b;
                if (fragment != null) {
                    fragment.mTransitioning = true;
                }
            }
            zT = abstractC0766i0.T(arrayList, arrayList2, -1, 0);
        }
        if (!abstractC0766i0.f10058n.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(AbstractC0766i0.F((C0749a) it2.next()));
            }
            Iterator it3 = abstractC0766i0.f10058n.iterator();
            while (it3.hasNext()) {
                if (it3.next() != null) {
                    throw new ClassCastException();
                }
                Iterator it4 = linkedHashSet.iterator();
                if (it4.hasNext()) {
                    throw null;
                }
            }
        }
        return zT;
    }
}
