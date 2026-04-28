package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.view.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import q3.EnumC4255a;

/* JADX INFO: loaded from: classes.dex */
public abstract class s0 extends PagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0766i0 f10138a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10144g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0749a f10140c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f10141d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f10142e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Fragment f10143f = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10139b = 1;

    public s0(AbstractC0766i0 abstractC0766i0) {
        this.f10138a = abstractC0766i0;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i7, Object obj) {
        ArrayList arrayList;
        Fragment fragment = (Fragment) obj;
        C0749a c0749a = this.f10140c;
        AbstractC0766i0 abstractC0766i0 = this.f10138a;
        if (c0749a == null) {
            abstractC0766i0.getClass();
            this.f10140c = new C0749a(abstractC0766i0);
        }
        while (true) {
            arrayList = this.f10141d;
            if (arrayList.size() > i7) {
                break;
            } else {
                arrayList.add(null);
            }
        }
        arrayList.set(i7, fragment.isAdded() ? abstractC0766i0.a0(fragment) : null);
        this.f10142e.set(i7, null);
        this.f10140c.j(fragment);
        if (fragment.equals(this.f10143f)) {
            this.f10143f = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup viewGroup) {
        C0749a c0749a = this.f10140c;
        if (c0749a != null) {
            if (!this.f10144g) {
                try {
                    this.f10144g = true;
                    if (c0749a.f10168g) {
                        throw new IllegalStateException("This transaction is already being added to the back stack");
                    }
                    c0749a.f9987q.A(c0749a, true);
                } finally {
                    this.f10144g = false;
                }
            }
            this.f10140c = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i7) {
        Fragment pVar;
        I i9;
        Fragment fragment;
        ArrayList arrayList = this.f10142e;
        if (arrayList.size() > i7 && (fragment = (Fragment) arrayList.get(i7)) != null) {
            return fragment;
        }
        if (this.f10140c == null) {
            AbstractC0766i0 abstractC0766i0 = this.f10138a;
            abstractC0766i0.getClass();
            this.f10140c = new C0749a(abstractC0766i0);
        }
        if (i7 == 0) {
            pVar = new q3.p();
        } else if (i7 == 1) {
            EnumC4255a type = EnumC4255a.f36194a;
            Intrinsics.checkNotNullParameter(type, "type");
            pVar = new q3.y();
            Bundle bundle = new Bundle();
            bundle.putSerializable("type", type);
            pVar.setArguments(bundle);
        } else {
            if (i7 != 2) {
                throw new IllegalArgumentException("no item");
            }
            EnumC4255a type2 = EnumC4255a.f36195b;
            Intrinsics.checkNotNullParameter(type2, "type");
            pVar = new q3.y();
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable("type", type2);
            pVar.setArguments(bundle2);
        }
        ArrayList arrayList2 = this.f10141d;
        if (arrayList2.size() > i7 && (i9 = (I) arrayList2.get(i7)) != null) {
            pVar.setInitialSavedState(i9);
        }
        while (arrayList.size() <= i7) {
            arrayList.add(null);
        }
        pVar.setMenuVisibility(false);
        int i10 = this.f10139b;
        if (i10 == 0) {
            pVar.setUserVisibleHint(false);
        }
        arrayList.set(i7, pVar);
        this.f10140c.c(viewGroup.getId(), pVar, null, 1);
        if (i10 == 1) {
            this.f10140c.k(pVar, Lifecycle.State.STARTED);
        }
        return pVar;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            ArrayList arrayList = this.f10141d;
            arrayList.clear();
            ArrayList arrayList2 = this.f10142e;
            arrayList2.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    arrayList.add((I) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i7 = Integer.parseInt(str.substring(1));
                    Fragment fragmentG = this.f10138a.G(bundle, str);
                    if (fragmentG != null) {
                        while (arrayList2.size() <= i7) {
                            arrayList2.add(null);
                        }
                        fragmentG.setMenuVisibility(false);
                        arrayList2.set(i7, fragmentG);
                    } else {
                        Log.w("FragmentStatePagerAdapt", "Bad fragment at key ".concat(str));
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Parcelable saveState() {
        Bundle bundle;
        ArrayList arrayList = this.f10141d;
        if (arrayList.size() > 0) {
            bundle = new Bundle();
            I[] iArr = new I[arrayList.size()];
            arrayList.toArray(iArr);
            bundle.putParcelableArray("states", iArr);
        } else {
            bundle = null;
        }
        int i7 = 0;
        while (true) {
            ArrayList arrayList2 = this.f10142e;
            if (i7 >= arrayList2.size()) {
                return bundle;
            }
            Fragment fragment = (Fragment) arrayList2.get(i7);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f10138a.U(bundle, AbstractC3879d.k(i7, "f"), fragment);
            }
            i7++;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup viewGroup, int i7, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f10143f;
        if (fragment != fragment2) {
            AbstractC0766i0 abstractC0766i0 = this.f10138a;
            int i9 = this.f10139b;
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (i9 == 1) {
                    if (this.f10140c == null) {
                        abstractC0766i0.getClass();
                        this.f10140c = new C0749a(abstractC0766i0);
                    }
                    this.f10140c.k(this.f10143f, Lifecycle.State.STARTED);
                } else {
                    this.f10143f.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (i9 == 1) {
                if (this.f10140c == null) {
                    abstractC0766i0.getClass();
                    this.f10140c = new C0749a(abstractC0766i0);
                }
                this.f10140c.k(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f10143f = fragment;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void startUpdate(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }
}
