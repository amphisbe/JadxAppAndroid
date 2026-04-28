package Q2;

import R1.q;
import android.content.Context;
import android.util.Log;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.Fragment;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class l extends Fragment {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final a f6678E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final q f6679F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final HashSet f6680G;
    public l H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public com.bumptech.glide.k f6681I;

    public l() {
        a aVar = new a();
        this.f6679F = new q(this, 28);
        this.f6680G = new HashSet();
        this.f6678E = aVar;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        Fragment parentFragment = this;
        while (parentFragment.getParentFragment() != null) {
            parentFragment = parentFragment.getParentFragment();
        }
        AbstractC0766i0 fragmentManager = parentFragment.getFragmentManager();
        if (fragmentManager == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
                return;
            }
            return;
        }
        try {
            Context context2 = getContext();
            l lVar = this.H;
            if (lVar != null) {
                lVar.f6680G.remove(this);
                this.H = null;
            }
            l lVarE = com.bumptech.glide.b.b(context2).f16568f.e(fragmentManager);
            this.H = lVarE;
            if (equals(lVarE)) {
                return;
            }
            this.H.f6680G.add(this);
        } catch (IllegalStateException e2) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root", e2);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a aVar = this.f6678E;
        aVar.f6660c = true;
        Iterator it = X2.m.d(aVar.f6658a).iterator();
        while (it.hasNext()) {
            ((g) it.next()).onDestroy();
        }
        l lVar = this.H;
        if (lVar != null) {
            lVar.f6680G.remove(this);
            this.H = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        l lVar = this.H;
        if (lVar != null) {
            lVar.f6680G.remove(this);
            this.H = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        a aVar = this.f6678E;
        aVar.f6659b = true;
        Iterator it = X2.m.d(aVar.f6658a).iterator();
        while (it.hasNext()) {
            ((g) it.next()).onStart();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        a aVar = this.f6678E;
        aVar.f6659b = false;
        Iterator it = X2.m.d(aVar.f6658a).iterator();
        while (it.hasNext()) {
            ((g) it.next()).onStop();
        }
    }

    @Override // androidx.fragment.app.Fragment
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
