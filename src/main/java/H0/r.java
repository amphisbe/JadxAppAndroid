package H0;

import android.media.AudioTrack;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f3639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f3641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f3643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f3644f;

    public r(AudioTrack audioTrack) {
        if (A0.A.f7a >= 19) {
            this.f3639a = new q(audioTrack);
            a();
        } else {
            this.f3639a = null;
            b(3);
        }
    }

    public final void a() {
        if (this.f3639a != null) {
            b(0);
        }
    }

    public final void b(int i7) {
        this.f3640b = i7;
        if (i7 == 0) {
            this.f3643e = 0L;
            this.f3644f = -1L;
            this.f3641c = System.nanoTime() / 1000;
            this.f3642d = 10000L;
            return;
        }
        if (i7 == 1) {
            this.f3642d = 10000L;
            return;
        }
        if (i7 == 2 || i7 == 3) {
            this.f3642d = 10000000L;
        } else {
            if (i7 != 4) {
                throw new IllegalStateException();
            }
            this.f3642d = 500000L;
        }
    }
}
