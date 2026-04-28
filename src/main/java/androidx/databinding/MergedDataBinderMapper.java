package androidx.databinding;

import android.util.Log;
import android.view.View;
import h0.AbstractC3564c;
import h0.AbstractC3574m;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MergedDataBinderMapper extends AbstractC3564c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f9724a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f9725b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f9726c = new CopyOnWriteArrayList();

    @Override // h0.AbstractC3564c
    public final AbstractC3574m b(int i7, View view) {
        Iterator it = this.f9725b.iterator();
        while (it.hasNext()) {
            AbstractC3574m abstractC3574mB = ((AbstractC3564c) it.next()).b(i7, view);
            if (abstractC3574mB != null) {
                return abstractC3574mB;
            }
        }
        if (f()) {
            return b(i7, view);
        }
        return null;
    }

    @Override // h0.AbstractC3564c
    public final AbstractC3574m c(View[] viewArr, int i7) {
        Iterator it = this.f9725b.iterator();
        while (it.hasNext()) {
            AbstractC3574m abstractC3574mC = ((AbstractC3564c) it.next()).c(viewArr, i7);
            if (abstractC3574mC != null) {
                return abstractC3574mC;
            }
        }
        if (f()) {
            return c(viewArr, i7);
        }
        return null;
    }

    @Override // h0.AbstractC3564c
    public final int d(String str) {
        Iterator it = this.f9725b.iterator();
        while (it.hasNext()) {
            int iD = ((AbstractC3564c) it.next()).d(str);
            if (iD != 0) {
                return iD;
            }
        }
        if (f()) {
            return d(str);
        }
        return 0;
    }

    public final void e(AbstractC3564c abstractC3564c) {
        if (this.f9724a.add(abstractC3564c.getClass())) {
            this.f9725b.add(abstractC3564c);
            Iterator it = abstractC3564c.a().iterator();
            while (it.hasNext()) {
                e((AbstractC3564c) it.next());
            }
        }
    }

    public final boolean f() {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.f9726c;
        boolean z3 = false;
        for (String str : copyOnWriteArrayList) {
            try {
                Class<?> cls = Class.forName(str);
                if (AbstractC3564c.class.isAssignableFrom(cls)) {
                    e((AbstractC3564c) cls.newInstance());
                    copyOnWriteArrayList.remove(str);
                    z3 = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e2) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e2);
            } catch (InstantiationException e10) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e10);
            }
        }
        return z3;
    }
}
