package androidx.fragment.app;

import android.util.Log;
import androidx.view.ViewModel;
import androidx.view.ViewModelStore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.fragment.app.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0774m0 extends ViewModel {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0772l0 f10084g = new C0772l0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f10088d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f10085a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f10086b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f10087c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10089e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10090f = false;

    public C0774m0(boolean z3) {
        this.f10088d = z3;
    }

    public final void a(Fragment fragment) {
        if (this.f10090f) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        HashMap map = this.f10085a;
        if (map.containsKey(fragment.mWho)) {
            return;
        }
        map.put(fragment.mWho, fragment);
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
        }
    }

    public final void b(Fragment fragment, boolean z3) {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        d(fragment.mWho, z3);
    }

    public final void c(String str, boolean z3) {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        d(str, z3);
    }

    public final void d(String str, boolean z3) {
        HashMap map = this.f10086b;
        C0774m0 c0774m0 = (C0774m0) map.get(str);
        if (c0774m0 != null) {
            if (z3) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(c0774m0.f10086b.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c0774m0.c((String) it.next(), true);
                }
            }
            c0774m0.onCleared();
            map.remove(str);
        }
        HashMap map2 = this.f10087c;
        ViewModelStore viewModelStore = (ViewModelStore) map2.get(str);
        if (viewModelStore != null) {
            viewModelStore.clear();
            map2.remove(str);
        }
    }

    public final void e(Fragment fragment) {
        if (this.f10090f) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f10085a.remove(fragment.mWho) == null || !Log.isLoggable("FragmentManager", 2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0774m0.class != obj.getClass()) {
            return false;
        }
        C0774m0 c0774m0 = (C0774m0) obj;
        return this.f10085a.equals(c0774m0.f10085a) && this.f10086b.equals(c0774m0.f10086b) && this.f10087c.equals(c0774m0.f10087c);
    }

    public final int hashCode() {
        return this.f10087c.hashCode() + ((this.f10086b.hashCode() + (this.f10085a.hashCode() * 31)) * 31);
    }

    @Override // androidx.view.ViewModel
    public final void onCleared() {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f10089e = true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator it = this.f10085a.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator it2 = this.f10086b.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append((String) it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator it3 = this.f10087c.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append((String) it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
