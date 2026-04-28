package F0;

import java.util.UUID;
import y0.AbstractC4645g;

/* JADX INFO: renamed from: F0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0462i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.c f2788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f2792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f2794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2795h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2796i;

    public C0462i() {
        O0.c cVar = new O0.c();
        a(2500, 0, "bufferForPlaybackMs", "0");
        a(5000, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(50000, 2500, "minBufferMs", "bufferForPlaybackMs");
        a(50000, 5000, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(50000, 50000, "maxBufferMs", "minBufferMs");
        a(0, 0, "backBufferDurationMs", "0");
        this.f2788a = cVar;
        long j = 50000;
        UUID uuid = AbstractC4645g.f39107a;
        this.f2789b = A0.A.v(j);
        this.f2790c = A0.A.v(j);
        this.f2791d = A0.A.v(2500);
        this.f2792e = A0.A.v(5000);
        this.f2793f = -1;
        this.f2795h = com.mbridge.msdk.playercommon.exoplayer2.C.DEFAULT_VIDEO_BUFFER_SIZE;
        this.f2794g = A0.A.v(0);
    }

    public static void a(int i7, int i9, String str, String str2) {
        boolean z3 = i7 >= i9;
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length() + 21);
        sb2.append(str);
        sb2.append(" cannot be less than ");
        sb2.append(str2);
        A0.b.d(sb2.toString(), z3);
    }

    public final void b(boolean z3) {
        int i7 = this.f2793f;
        if (i7 == -1) {
            i7 = com.mbridge.msdk.playercommon.exoplayer2.C.DEFAULT_VIDEO_BUFFER_SIZE;
        }
        this.f2795h = i7;
        this.f2796i = false;
        if (z3) {
            O0.c cVar = this.f2788a;
            synchronized (cVar) {
                if (cVar.f6001a) {
                    cVar.b(0);
                }
            }
        }
    }
}
