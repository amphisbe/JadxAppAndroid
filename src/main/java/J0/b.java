package J0;

import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements g6.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4189b;

    public /* synthetic */ b(int i7, int i9) {
        this.f4188a = i9;
        this.f4189b = i7;
    }

    @Override // g6.i
    public final Object get() {
        switch (this.f4188a) {
            case 0:
                return new HandlerThread(c.c(this.f4189b, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(c.c(this.f4189b, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
