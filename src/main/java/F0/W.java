package F0;

import android.os.SystemClock;
import java.util.UUID;
import y0.AbstractC4645g;

/* JADX INFO: loaded from: classes.dex */
public final class W implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f2736e;

    public W(long j, int i7) {
        this.f2732a = j;
        this.f2733b = j + ((long) i7);
    }

    @Override // F0.C
    public void a(y0.K k) {
        if (this.f2734c) {
            b(getPositionUs());
        }
        this.f2736e = k;
    }

    public void b(long j) {
        this.f2732a = j;
        if (this.f2734c) {
            ((B8.c) this.f2735d).getClass();
            this.f2733b = SystemClock.elapsedRealtime();
        }
    }

    public void c() {
        if (this.f2734c) {
            return;
        }
        ((B8.c) this.f2735d).getClass();
        this.f2733b = SystemClock.elapsedRealtime();
        this.f2734c = true;
    }

    @Override // F0.C
    public y0.K getPlaybackParameters() {
        return (y0.K) this.f2736e;
    }

    @Override // F0.C
    public long getPositionUs() {
        long jV;
        long j = this.f2732a;
        if (!this.f2734c) {
            return j;
        }
        ((B8.c) this.f2735d).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f2733b;
        y0.K k = (y0.K) this.f2736e;
        if (k.f38982a == 1.0f) {
            UUID uuid = AbstractC4645g.f39107a;
            jV = A0.A.v(jElapsedRealtime);
        } else {
            jV = jElapsedRealtime * ((long) k.f38984c);
        }
        return j + jV;
    }
}
