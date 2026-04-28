package u2;

import android.os.SystemClock;
import h2.C3594h;
import q2.C4244a;
import q2.C4249f;

/* JADX INFO: loaded from: classes.dex */
public final class k implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f37775a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C3594h f37776b;

    @Override // u2.i
    public boolean a(C4249f c4249f) {
        I4.d dVar = c4249f.f36173a;
        if ((dVar instanceof C4244a ? ((C4244a) dVar).f36167b : Integer.MAX_VALUE) > 100) {
            I4.d dVar2 = c4249f.f36174b;
            if ((dVar2 instanceof C4244a ? ((C4244a) dVar2).f36167b : Integer.MAX_VALUE) > 100) {
                return true;
            }
        }
        return false;
    }

    @Override // u2.i
    public boolean b() {
        boolean z3;
        synchronized (h.f37765a) {
            try {
                int i7 = h.f37767c;
                h.f37767c = i7 + 1;
                if (i7 >= 30 || SystemClock.uptimeMillis() > h.f37768d + ((long) 30000)) {
                    h.f37767c = 0;
                    h.f37768d = SystemClock.uptimeMillis();
                    String[] list = h.f37766b.list();
                    if (list == null) {
                        list = new String[0];
                    }
                    h.f37769e = list.length < 800;
                }
                z3 = h.f37769e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z3;
    }
}
