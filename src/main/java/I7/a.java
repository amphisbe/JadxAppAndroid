package I7;

import G7.j;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f4075f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public B8.c f4076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Date f4077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f4079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4080e;

    static {
        e eVar = new e(0);
        a aVar = new a();
        aVar.f4076a = new B8.c(10);
        aVar.f4079d = eVar;
        f4075f = aVar;
    }

    @Override // I7.d, S7.d, y7.d
    public final void a(boolean z3) {
        if (!this.f4080e && z3) {
            this.f4076a.getClass();
            Date date = new Date();
            Date date2 = this.f4077b;
            if (date2 == null || date.after(date2)) {
                this.f4077b = date;
                if (this.f4078c) {
                    Iterator it = Collections.unmodifiableCollection(c.f4082c.f4084b).iterator();
                    while (it.hasNext()) {
                        K7.a aVar = ((j) it.next()).f3300e;
                        Date date3 = this.f4077b;
                        aVar.e(date3 != null ? (Date) date3.clone() : null);
                    }
                }
            }
        }
        this.f4080e = z3;
    }
}
