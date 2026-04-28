package S7;

import java.util.Collections;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f7311f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Rb.c f7312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Date f7313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I7.e f7315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7316e;

    static {
        I7.e eVar = new I7.e(1);
        a aVar = new a();
        aVar.f7312a = new Rb.c(15);
        aVar.f7315d = eVar;
        f7311f = aVar;
    }

    @Override // S7.d, y7.d
    public final void a(boolean z3) {
        if (!this.f7316e && z3) {
            this.f7312a.getClass();
            Date date = new Date();
            Date date2 = this.f7313b;
            if (date2 == null || date.after(date2)) {
                this.f7313b = date;
                if (this.f7314c) {
                    Iterator it = Collections.unmodifiableCollection(c.f7318c.f7320b).iterator();
                    while (it.hasNext()) {
                        K7.a aVar = ((Q7.h) it.next()).f6745e;
                        Date date3 = this.f7313b;
                        aVar.e(date3 != null ? (Date) date3.clone() : null);
                    }
                }
            }
        }
        this.f7316e = z3;
    }
}
