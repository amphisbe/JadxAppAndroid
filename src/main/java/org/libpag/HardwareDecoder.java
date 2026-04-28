package org.libpag;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import com.applovin.impl.N;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.libpag.d;

/* JADX INFO: loaded from: classes4.dex */
class HardwareDecoder {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicInteger f35685f = new AtomicInteger();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediaCodec f35687b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private VideoSurface f35686a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35688c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MediaCodec.BufferInfo f35689d = new MediaCodec.BufferInfo();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f35690e = -1;

    public class a implements d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MediaCodec f35691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f35692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MediaFormat f35693c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ VideoSurface f35694d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ MediaCodec[] f35695e;

        public a(MediaFormat mediaFormat, VideoSurface videoSurface, MediaCodec[] mediaCodecArr) {
            this.f35693c = mediaFormat;
            this.f35694d = videoSurface;
            this.f35695e = mediaCodecArr;
        }

        @Override // org.libpag.d.b
        public void a(boolean z3) {
            if (z3 && this.f35691a != null) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f35692b;
                try {
                    this.f35691a.stop();
                } catch (Exception unused) {
                }
                try {
                    this.f35691a.release();
                } catch (Exception unused2) {
                }
                this.f35691a = null;
                this.f35694d.a();
                new RuntimeException(N.k(jUptimeMillis, "init decoder timeout. cost: ", "ms")).printStackTrace();
            }
            if (!z3) {
                this.f35695e[0] = this.f35691a;
            }
            HardwareDecoder.f35685f.getAndDecrement();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f35692b = SystemClock.uptimeMillis();
            try {
                MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(this.f35693c.getString("mime"));
                this.f35691a = mediaCodecCreateDecoderByType;
                mediaCodecCreateDecoderByType.configure(this.f35693c, this.f35694d.getInputSurface(), (MediaCrypto) null, 0);
                this.f35691a.start();
            } catch (Exception unused) {
                Log.e("HardwareDecoder", "create and config hardware decoder have exception");
                MediaCodec mediaCodec = this.f35691a;
                if (mediaCodec != null) {
                    mediaCodec.release();
                    this.f35691a = null;
                    this.f35694d.a();
                }
            }
        }
    }

    private static HardwareDecoder Create(MediaFormat mediaFormat) {
        VideoSurface videoSurfaceA;
        AtomicInteger atomicInteger = f35685f;
        if (atomicInteger.get() >= 10 || (videoSurfaceA = VideoSurface.a(mediaFormat.getInteger("width"), mediaFormat.getInteger("height"))) == null) {
            return null;
        }
        atomicInteger.getAndIncrement();
        HandlerThread handlerThread = new HandlerThread("libpag_GPUDecoder_init_decoder");
        try {
            handlerThread.start();
            MediaCodec[] mediaCodecArr = {null};
            boolean zA = new d(handlerThread.getLooper()).a(new a(mediaFormat, videoSurfaceA, mediaCodecArr), 2000L);
            handlerThread.quitSafely();
            if (!zA) {
                return null;
            }
            HardwareDecoder hardwareDecoder = new HardwareDecoder();
            hardwareDecoder.f35686a = videoSurfaceA;
            hardwareDecoder.f35687b = mediaCodecArr[0];
            return hardwareDecoder;
        } catch (Error | Exception e2) {
            e2.printStackTrace();
            f35685f.getAndDecrement();
            return null;
        }
    }

    private int dequeueInputBuffer() {
        try {
            return this.f35687b.dequeueInputBuffer(1000L);
        } catch (Error | Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    private int dequeueOutputBuffer() {
        try {
            return this.f35687b.dequeueOutputBuffer(this.f35689d, 1000L);
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    private ByteBuffer getInputBuffer(int i7) {
        try {
            return this.f35687b.getInputBuffer(i7);
        } catch (Error | Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private VideoSurface getVideoSurface() {
        return this.f35686a;
    }

    private int onDecodeFrame() {
        releaseOutputBuffer();
        try {
            int iDequeueOutputBuffer = dequeueOutputBuffer();
            if ((this.f35689d.flags & 4) == 0) {
                if (iDequeueOutputBuffer >= 0) {
                    this.f35690e = iDequeueOutputBuffer;
                }
                return this.f35690e != -1 ? 0 : -1;
            }
            if (iDequeueOutputBuffer < 0) {
                return -3;
            }
            this.f35690e = iDequeueOutputBuffer;
            return -3;
        } catch (Exception e2) {
            e2.printStackTrace();
            return -2;
        }
    }

    private int onEndOfStream() {
        int iDequeueInputBuffer = dequeueInputBuffer();
        if (iDequeueInputBuffer >= 0) {
            return queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
        }
        return -1;
    }

    private void onFlush() {
        if (this.f35688c) {
            return;
        }
        try {
            this.f35687b.flush();
            this.f35689d = new MediaCodec.BufferInfo();
            this.f35690e = -1;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void onRelease() {
        if (this.f35687b == null) {
            return;
        }
        releaseOutputBuffer();
        try {
            this.f35687b.stop();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            this.f35687b.release();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.f35687b = null;
        this.f35686a.a();
    }

    private boolean onRenderFrame() {
        int i7 = this.f35690e;
        if (i7 == -1) {
            return false;
        }
        int iReleaseOutputBuffer = releaseOutputBuffer(i7, true);
        this.f35690e = -1;
        return iReleaseOutputBuffer == 0;
    }

    private int onSendBytes(ByteBuffer byteBuffer, long j) {
        int iDequeueInputBuffer = dequeueInputBuffer();
        if (iDequeueInputBuffer < 0) {
            return -1;
        }
        ByteBuffer inputBuffer = getInputBuffer(iDequeueInputBuffer);
        if (inputBuffer == null) {
            return -2;
        }
        inputBuffer.clear();
        byteBuffer.position(0);
        inputBuffer.put(byteBuffer);
        return queueInputBuffer(iDequeueInputBuffer, 0, byteBuffer.limit(), j, 0);
    }

    private long presentationTime() {
        return this.f35689d.presentationTimeUs;
    }

    private int queueInputBuffer(int i7, int i9, int i10, long j, int i11) {
        try {
            this.f35687b.queueInputBuffer(i7, i9, i10, j, i11);
            this.f35688c = false;
            return 0;
        } catch (Error | Exception e2) {
            e2.printStackTrace();
            return -2;
        }
    }

    private void releaseOutputBuffer() {
        int i7 = this.f35690e;
        if (i7 != -1) {
            releaseOutputBuffer(i7, false);
            this.f35690e = -1;
        }
    }

    private int releaseOutputBuffer(int i7, boolean z3) {
        try {
            this.f35687b.releaseOutputBuffer(i7, z3);
            return 0;
        } catch (Error | Exception e2) {
            e2.printStackTrace();
            return -2;
        }
    }
}
