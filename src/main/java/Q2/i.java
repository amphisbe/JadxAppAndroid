package Q2;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f6666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A4.i f6667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f6668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.bumptech.glide.k f6669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f6670e;

    public i() {
        a aVar = new a();
        this.f6667b = new A4.i(this, 21);
        this.f6668c = new HashSet();
        this.f6666a = aVar;
    }

    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            i iVar = this.f6670e;
            if (iVar != null) {
                iVar.f6668c.remove(this);
                this.f6670e = null;
            }
            j jVar = com.bumptech.glide.b.b(activity).f16568f;
            jVar.getClass();
            i iVarD = jVar.d(activity.getFragmentManager());
            this.f6670e = iVarD;
            if (equals(iVarD)) {
                return;
            }
            this.f6670e.f6668c.add(this);
        } catch (IllegalStateException e2) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e2);
            }
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a aVar = this.f6666a;
        aVar.f6660c = true;
        Iterator it = X2.m.d(aVar.f6658a).iterator();
        while (it.hasNext()) {
            ((g) it.next()).onDestroy();
        }
        i iVar = this.f6670e;
        if (iVar != null) {
            iVar.f6668c.remove(this);
            this.f6670e = null;
        }
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        super.onDetach();
        i iVar = this.f6670e;
        if (iVar != null) {
            iVar.f6668c.remove(this);
            this.f6670e = null;
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        a aVar = this.f6666a;
        aVar.f6659b = true;
        Iterator it = X2.m.d(aVar.f6658a).iterator();
        while (it.hasNext()) {
            ((g) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a aVar = this.f6666a;
        aVar.f6659b = false;
        Iterator it = X2.m.d(aVar.f6658a).iterator();
        while (it.hasNext()) {
            ((g) it.next()).onStop();
        }
    }

    @Override // android.app.Fragment
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = null;
        }
        sb2.append(parentFragment);
        sb2.append("}");
        return sb2.toString();
    }
}
