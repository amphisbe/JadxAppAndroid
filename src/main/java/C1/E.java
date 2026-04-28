package C1;

import java.util.concurrent.atomic.AtomicBoolean;
import ka.InterfaceC3803S;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f739a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f742d;

    public E(Fa.f fVar, Fa.g gVar, InterfaceC3803S interfaceC3803S) {
        this.f740b = fVar;
        this.f741c = gVar;
        this.f742d = interfaceC3803S;
    }

    public H1.k a() {
        v vVar = (v) this.f740b;
        vVar.a();
        if (((AtomicBoolean) this.f741c).compareAndSet(false, true)) {
            return (H1.k) ((J9.n) this.f742d).getValue();
        }
        String sql = b();
        vVar.getClass();
        Intrinsics.checkNotNullParameter(sql, "sql");
        vVar.a();
        vVar.b();
        return vVar.g().getWritableDatabase().i(sql);
    }

    public abstract String b();

    public abstract Ia.c c();

    public void d(H1.k statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        if (statement == ((H1.k) ((J9.n) this.f742d).getValue())) {
            ((AtomicBoolean) this.f741c).set(false);
        }
    }

    public String toString() {
        switch (this.f739a) {
            case 1:
                return getClass().getSimpleName() + ": " + c();
            default:
                return super.toString();
        }
    }

    public E(v database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.f740b = database;
        this.f741c = new AtomicBoolean(false);
        this.f742d = C8.a.l(new Ab.f(this, 1));
    }
}
