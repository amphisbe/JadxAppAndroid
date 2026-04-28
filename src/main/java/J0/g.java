package J0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class g extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HandlerThread f4211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f4212c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaFormat f4217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaFormat f4218i;
    public MediaCodec.CodecException j;
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4219l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public IllegalStateException f4220m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4210a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f4213d = new j();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f4214e = new j();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayDeque f4215f = new ArrayDeque();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque f4216g = new ArrayDeque();

    public g(HandlerThread handlerThread) {
        this.f4211b = handlerThread;
    }

    public final void a() {
        ArrayDeque arrayDeque = this.f4216g;
        if (!arrayDeque.isEmpty()) {
            this.f4218i = (MediaFormat) arrayDeque.getLast();
        }
        j jVar = this.f4213d;
        jVar.f4225a = 0;
        jVar.f4226b = -1;
        jVar.f4227c = 0;
        j jVar2 = this.f4214e;
        jVar2.f4225a = 0;
        jVar2.f4226b = -1;
        jVar2.f4227c = 0;
        this.f4215f.clear();
        arrayDeque.clear();
        this.j = null;
    }

    @Override // android.media.MediaCodec.Callback
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f4210a) {
            this.j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onInputBufferAvailable(MediaCodec mediaCodec, int i7) {
        synchronized (this.f4210a) {
            this.f4213d.b(i7);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i7, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f4210a) {
            try {
                MediaFormat mediaFormat = this.f4218i;
                if (mediaFormat != null) {
                    this.f4214e.b(-2);
                    this.f4216g.add(mediaFormat);
                    this.f4218i = null;
                }
                this.f4214e.b(i7);
                this.f4215f.add(bufferInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f4210a) {
            this.f4214e.b(-2);
            this.f4216g.add(mediaFormat);
            this.f4218i = null;
        }
    }
}
