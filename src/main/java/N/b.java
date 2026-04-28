package N;

import M.AbstractC0561e0;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import java.util.WeakHashMap;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes.dex */
public final class b implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ss.ttvideoengine.strategy.f f5831a;

    public b(com.ss.ttvideoengine.strategy.f fVar) {
        this.f5831a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f5831a.equals(((b) obj).f5831a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5831a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z3) {
        d6.i iVar = (d6.i) this.f5831a.f30788b;
        AutoCompleteTextView autoCompleteTextView = iVar.f31065h;
        if (autoCompleteTextView == null || AbstractC4550a.v(autoCompleteTextView)) {
            return;
        }
        int i7 = z3 ? 2 : 1;
        WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
        iVar.f31101d.setImportantForAccessibility(i7);
    }
}
