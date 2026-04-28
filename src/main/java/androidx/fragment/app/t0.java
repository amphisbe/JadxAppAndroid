package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10147a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f10148b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f10149c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0774m0 f10150d;

    public final void a(Fragment fragment) {
        if (this.f10147a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f10147a) {
            this.f10147a.add(fragment);
        }
        fragment.mAdded = true;
    }

    public final Fragment b(String str) {
        r0 r0Var = (r0) this.f10148b.get(str);
        if (r0Var != null) {
            return r0Var.f10135c;
        }
        return null;
    }

    public final Fragment c(String str) {
        Fragment fragmentFindFragmentByWho;
        for (r0 r0Var : this.f10148b.values()) {
            if (r0Var != null && (fragmentFindFragmentByWho = r0Var.f10135c.findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (r0 r0Var : this.f10148b.values()) {
            if (r0Var != null) {
                arrayList.add(r0Var);
            }
        }
        return arrayList;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (r0 r0Var : this.f10148b.values()) {
            if (r0Var != null) {
                arrayList.add(r0Var.f10135c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final List f() {
        ArrayList arrayList;
        if (this.f10147a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f10147a) {
            arrayList = new ArrayList(this.f10147a);
        }
        return arrayList;
    }

    public final void g(r0 r0Var) {
        Fragment fragment = r0Var.f10135c;
        String str = fragment.mWho;
        HashMap map = this.f10148b;
        if (map.get(str) != null) {
            return;
        }
        map.put(fragment.mWho, r0Var);
        if (fragment.mRetainInstanceChangedWhileDetached) {
            if (fragment.mRetainInstance) {
                this.f10150d.a(fragment);
            } else {
                this.f10150d.e(fragment);
            }
            fragment.mRetainInstanceChangedWhileDetached = false;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragment);
        }
    }

    public final void h(r0 r0Var) {
        Fragment fragment = r0Var.f10135c;
        if (fragment.mRetainInstance) {
            this.f10150d.e(fragment);
        }
        HashMap map = this.f10148b;
        if (map.get(fragment.mWho) == r0Var && ((r0) map.put(fragment.mWho, null)) != null && Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragment);
        }
    }

    public final Bundle i(Bundle bundle, String str) {
        HashMap map = this.f10149c;
        return bundle != null ? (Bundle) map.put(str, bundle) : (Bundle) map.remove(str);
    }
}
