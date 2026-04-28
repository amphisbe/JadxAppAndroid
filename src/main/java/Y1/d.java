package Y1;

import I.i;
import android.content.Context;
import androidx.work.r;
import d2.InterfaceC3299a;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f8603f = r.e("ConstraintTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC3299a f8604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8606c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f8607d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8608e;

    public d(Context context, InterfaceC3299a interfaceC3299a) {
        this.f8605b = context.getApplicationContext();
        this.f8604a = interfaceC3299a;
    }

    public abstract Object a();

    public final void b(X1.b bVar) {
        synchronized (this.f8606c) {
            try {
                if (this.f8607d.remove(bVar) && this.f8607d.isEmpty()) {
                    e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(Object obj) {
        synchronized (this.f8606c) {
            try {
                Object obj2 = this.f8608e;
                if (obj2 != obj && (obj2 == null || !obj2.equals(obj))) {
                    this.f8608e = obj;
                    ((i) ((a2.f) this.f8604a).f9078d).execute(new j6.b(7, this, new ArrayList(this.f8607d), false));
                }
            } finally {
            }
        }
    }

    public abstract void d();

    public abstract void e();
}
