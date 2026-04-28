package I5;

import M.L0;
import M.x0;
import android.view.View;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f4071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Serializable f4072e;

    public void a(L0 l0, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if ((((x0) it.next()).f5576a.c() & 8) != 0) {
                ((View) this.f4071d).setTranslationY(D5.a.c(r3.f5576a.b(), this.f4069b, 0));
                return;
            }
        }
    }
}
