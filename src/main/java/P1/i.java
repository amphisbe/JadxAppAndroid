package P1;

import android.view.ViewParent;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.C0749a;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.Lifecycle;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f6283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f6284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h f6285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewPager2 f6286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6287e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f6288f;

    public i(j jVar) {
        this.f6288f = jVar;
    }

    public static ViewPager2 a(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        if (parent instanceof ViewPager2) {
            return (ViewPager2) parent;
        }
        throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
    }

    public final void b(boolean z3) {
        int currentItem;
        j jVar = this.f6288f;
        if (!jVar.j.O() && this.f6286d.getScrollState() == 0) {
            r.i iVar = jVar.k;
            if (iVar.g() == 0 || jVar.getItemCount() == 0 || (currentItem = this.f6286d.getCurrentItem()) >= jVar.getItemCount()) {
                return;
            }
            long j = currentItem;
            if (j != this.f6287e || z3) {
                Fragment fragment = null;
                Fragment fragment2 = (Fragment) iVar.c(null, j);
                if (fragment2 == null || !fragment2.isAdded()) {
                    return;
                }
                this.f6287e = j;
                AbstractC0766i0 abstractC0766i0 = jVar.j;
                abstractC0766i0.getClass();
                C0749a c0749a = new C0749a(abstractC0766i0);
                ArrayList<List> arrayList = new ArrayList();
                for (int i7 = 0; i7 < iVar.g(); i7++) {
                    long jD = iVar.d(i7);
                    Fragment fragment3 = (Fragment) iVar.h(i7);
                    if (fragment3.isAdded()) {
                        if (jD != this.f6287e) {
                            c0749a.k(fragment3, Lifecycle.State.STARTED);
                            e eVar = jVar.f6293o;
                            eVar.getClass();
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it = eVar.f6279a.iterator();
                            if (it.hasNext()) {
                                throw com.mbridge.msdk.video.bt.component.e.e(it);
                            }
                            arrayList.add(arrayList2);
                        } else {
                            fragment = fragment3;
                        }
                        fragment3.setMenuVisibility(jD == this.f6287e);
                    }
                }
                if (fragment != null) {
                    c0749a.k(fragment, Lifecycle.State.RESUMED);
                    e eVar2 = jVar.f6293o;
                    eVar2.getClass();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = eVar2.f6279a.iterator();
                    if (it2.hasNext()) {
                        throw com.mbridge.msdk.video.bt.component.e.e(it2);
                    }
                    arrayList.add(arrayList3);
                }
                if (c0749a.f10162a.isEmpty()) {
                    return;
                }
                if (c0749a.f10168g) {
                    throw new IllegalStateException("This transaction is already being added to the back stack");
                }
                c0749a.f9987q.A(c0749a, false);
                Collections.reverse(arrayList);
                for (List list : arrayList) {
                    jVar.f6293o.getClass();
                    e.a(list);
                }
            }
        }
    }
}
