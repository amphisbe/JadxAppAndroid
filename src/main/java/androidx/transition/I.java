package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import m.AbstractC3879d;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f10247b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f10246a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f10248c = new ArrayList();

    public I(View view) {
        this.f10247b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof I)) {
            return false;
        }
        I i7 = (I) obj;
        return this.f10247b == i7.f10247b && this.f10246a.equals(i7.f10246a);
    }

    public final int hashCode() {
        return this.f10246a.hashCode() + (this.f10247b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbC = AbstractC4428f.c("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbC.append(this.f10247b);
        sbC.append("\n");
        String strM = AbstractC3879d.m(sbC.toString(), "    values:");
        HashMap map = this.f10246a;
        for (String str : map.keySet()) {
            strM = strM + "    " + str + ": " + map.get(str) + "\n";
        }
        return strM;
    }
}
