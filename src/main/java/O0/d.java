package O0;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f6008a;

    public /* synthetic */ d(e eVar) {
        this.f6008a = eVar;
    }

    public final void a(int i7) {
        e eVar = this.f6008a;
        synchronized (eVar) {
            int i9 = eVar.f6025i;
            if (i9 == 0 || eVar.f6021e) {
                if (i9 == i7) {
                    return;
                }
                eVar.f6025i = i7;
                if (i7 != 1 && i7 != 0 && i7 != 8) {
                    eVar.f6026l = eVar.a(i7);
                    eVar.f6020d.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    eVar.b(eVar.f6022f > 0 ? (int) (jElapsedRealtime - eVar.f6023g) : 0, eVar.f6024h, eVar.f6026l);
                    eVar.f6023g = jElapsedRealtime;
                    eVar.f6024h = 0L;
                    eVar.k = 0L;
                    eVar.j = 0L;
                    l lVar = eVar.f6019c;
                    lVar.f6050b.clear();
                    lVar.f6052d = -1;
                    lVar.f6053e = 0;
                    lVar.f6054f = 0;
                }
            }
        }
    }
}
