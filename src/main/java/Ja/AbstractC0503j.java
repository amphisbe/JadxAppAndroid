package Ja;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: Ja.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0503j extends AbstractC0502i implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0501h f4553b = C0501h.f4549c;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4554c;

    public final void d(AbstractC0504k abstractC0504k) {
        A a3;
        if (!this.f4554c) {
            this.f4553b = this.f4553b.clone();
            this.f4554c = true;
        }
        C0501h c0501h = this.f4553b;
        C0501h c0501h2 = abstractC0504k.f4555a;
        c0501h.getClass();
        int i7 = 0;
        while (true) {
            int size = c0501h2.f4550a.f4499b.size();
            a3 = c0501h2.f4550a;
            if (i7 >= size) {
                break;
            }
            c0501h.g((Map.Entry) a3.f4499b.get(i7));
            i7++;
        }
        Iterator it = a3.d().iterator();
        while (it.hasNext()) {
            c0501h.g((Map.Entry) it.next());
        }
    }
}
