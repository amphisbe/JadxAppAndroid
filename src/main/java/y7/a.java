package y7;

import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import r6.C4350b;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f39769f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C4350b f39770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Date f39771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f39772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I7.e f39773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f39774e;

    static {
        I7.e eVar = new I7.e(2);
        a aVar = new a();
        aVar.f39770a = new C4350b();
        aVar.f39773d = eVar;
        f39769f = aVar;
    }

    @Override // y7.d
    public final void a(boolean z3) {
        if (!this.f39774e && z3) {
            this.f39770a.getClass();
            Date date = new Date();
            Date date2 = this.f39771b;
            if (date2 == null || date.after(date2)) {
                this.f39771b = date;
                if (this.f39772c) {
                    Iterator it = Collections.unmodifiableCollection(c.f39776c.f39778b).iterator();
                    while (it.hasNext()) {
                        A7.a aVar = ((v7.i) it.next()).f38338e;
                        Date date3 = this.f39771b;
                        aVar.b(date3 != null ? (Date) date3.clone() : null);
                    }
                }
            }
        }
        this.f39774e = z3;
    }
}
