package H0;

import android.media.AudioTrack;
import android.os.SystemClock;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public long f3645A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f3646B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public long f3647C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f3648D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f3649E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f3650F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A4.i f3651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f3652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AudioTrack f3653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r f3656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3658h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3659i;
    public float j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f3660l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f3661m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Method f3662n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f3663o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3664p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3665q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f3666r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f3667s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f3668t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f3669u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3670v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3671w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f3672x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f3673y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f3674z;

    public s(A4.i iVar) {
        this.f3651a = iVar;
        if (A0.A.f7a >= 18) {
            try {
                this.f3662n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f3652b = new long[10];
    }

    public final long a() {
        AudioTrack audioTrack = this.f3653c;
        audioTrack.getClass();
        if (this.f3672x != -9223372036854775807L) {
            return Math.min(this.f3645A, this.f3674z + ((((SystemClock.elapsedRealtime() * 1000) - this.f3672x) * ((long) this.f3657g)) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.f3658h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f3669u = this.f3667s;
            }
            playbackHeadPosition += this.f3669u;
        }
        if (A0.A.f7a <= 29) {
            if (playbackHeadPosition == 0 && this.f3667s > 0 && playState == 3) {
                if (this.f3673y == -9223372036854775807L) {
                    this.f3673y = SystemClock.elapsedRealtime();
                }
                return this.f3667s;
            }
            this.f3673y = -9223372036854775807L;
        }
        if (this.f3667s > playbackHeadPosition) {
            this.f3668t++;
        }
        this.f3667s = playbackHeadPosition;
        return playbackHeadPosition + (this.f3668t << 32);
    }

    public final boolean b(long j) {
        if (j <= a()) {
            if (this.f3658h) {
                AudioTrack audioTrack = this.f3653c;
                audioTrack.getClass();
                if (audioTrack.getPlayState() != 2 || a() != 0) {
                }
            }
            return false;
        }
        return true;
    }
}
