package J0;

import A0.A;
import B.RunnableC0324a;
import android.app.Activity;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustEvent;
import com.example.shortsky.ad.model.AdInfoModel;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;

/* JADX INFO: loaded from: classes.dex */
public final class c implements l, N3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f4193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f4194e;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public c(android.content.Context r10) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: J0.c.<init>(android.content.Context):void");
    }

    public static void a(c cVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto) {
        g gVar = (g) cVar.f4193d;
        A0.b.g(gVar.f4212c == null);
        HandlerThread handlerThread = gVar.f4211b;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MediaCodec mediaCodec = (MediaCodec) cVar.f4192c;
        mediaCodec.setCallback(gVar, handler);
        gVar.f4212c = handler;
        A0.b.b("configureCodec");
        mediaCodec.configure(mediaFormat, surface, mediaCrypto, 0);
        A0.b.k();
        f fVar = (f) cVar.f4194e;
        if (!fVar.f4209f) {
            HandlerThread handlerThread2 = fVar.f4205b;
            handlerThread2.start();
            fVar.f4206c = new d(fVar, handlerThread2.getLooper(), 0);
            fVar.f4209f = true;
        }
        A0.b.b("startCodec");
        mediaCodec.start();
        A0.b.k();
        cVar.f4191b = 1;
    }

    public static String c(int i7, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i7 == 1) {
            sb2.append("Audio");
        } else if (i7 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i7);
            sb2.append(")");
        }
        return sb2.toString();
    }

    @Override // J0.l
    public MediaFormat b() {
        MediaFormat mediaFormat;
        g gVar = (g) this.f4193d;
        synchronized (gVar.f4210a) {
            try {
                mediaFormat = gVar.f4217h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    @Override // J0.l
    public ByteBuffer d(int i7) {
        return ((MediaCodec) this.f4192c).getInputBuffer(i7);
    }

    @Override // J0.l
    public void e(Surface surface) {
        ((MediaCodec) this.f4192c).setOutputSurface(surface);
    }

    @Override // N3.a
    public void f(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ad.setZhanshi(true);
        M3.c.a();
        ((N3.a) this.f4192c).f(ad);
        Adjust.trackEvent(new AdjustEvent("ua5kef"));
    }

    @Override // J0.l
    public void flush() {
        ((f) this.f4194e).a();
        ((MediaCodec) this.f4192c).flush();
        g gVar = (g) this.f4193d;
        MediaCodec mediaCodec = (MediaCodec) this.f4192c;
        Objects.requireNonNull(mediaCodec);
        RunnableC0324a runnableC0324a = new RunnableC0324a(mediaCodec, 5);
        synchronized (gVar.f4210a) {
            gVar.k++;
            Handler handler = gVar.f4212c;
            int i7 = A.f7a;
            handler.post(new A0.p(9, gVar, runnableC0324a));
        }
    }

    @Override // J0.l
    public void g(int i7, E0.b bVar, long j) {
        f fVar = (f) this.f4194e;
        RuntimeException runtimeException = (RuntimeException) fVar.f4207d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
        e eVarB = f.b();
        eVarB.f4197a = i7;
        eVarB.f4198b = 0;
        eVarB.f4200d = j;
        eVarB.f4201e = 0;
        int i9 = bVar.f2054f;
        MediaCodec.CryptoInfo cryptoInfo = eVarB.f4199c;
        cryptoInfo.numSubSamples = i9;
        int[] iArr = bVar.f2052d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = bVar.f2053e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = bVar.f2050b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = bVar.f2049a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = bVar.f2051c;
        if (A.f7a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(bVar.f2055g, bVar.f2056h));
        }
        fVar.f4206c.obtainMessage(1, eVarB).sendToTarget();
    }

    @Override // J0.l
    public void h(Bundle bundle) {
        ((MediaCodec) this.f4192c).setParameters(bundle);
    }

    @Override // J0.l
    public void i(int i7, long j) {
        ((MediaCodec) this.f4192c).releaseOutputBuffer(i7, j);
    }

    @Override // J0.l
    public int j() {
        int iC;
        g gVar = (g) this.f4193d;
        synchronized (gVar.f4210a) {
            try {
                boolean z3 = true;
                iC = -1;
                if (!(gVar.k > 0 || gVar.f4219l)) {
                    IllegalStateException illegalStateException = gVar.f4220m;
                    if (illegalStateException != null) {
                        gVar.f4220m = null;
                        throw illegalStateException;
                    }
                    MediaCodec.CodecException codecException = gVar.j;
                    if (codecException != null) {
                        gVar.j = null;
                        throw codecException;
                    }
                    j jVar = gVar.f4213d;
                    if (jVar.f4227c != 0) {
                        z3 = false;
                    }
                    if (!z3) {
                        iC = jVar.c();
                    }
                }
            } finally {
            }
        }
        return iC;
    }

    @Override // J0.l
    public int k(MediaCodec.BufferInfo bufferInfo) {
        int iC;
        g gVar = (g) this.f4193d;
        synchronized (gVar.f4210a) {
            try {
                boolean z3 = true;
                iC = -1;
                if (!(gVar.k > 0 || gVar.f4219l)) {
                    IllegalStateException illegalStateException = gVar.f4220m;
                    if (illegalStateException != null) {
                        gVar.f4220m = null;
                        throw illegalStateException;
                    }
                    MediaCodec.CodecException codecException = gVar.j;
                    if (codecException != null) {
                        gVar.j = null;
                        throw codecException;
                    }
                    j jVar = gVar.f4214e;
                    if (jVar.f4227c != 0) {
                        z3 = false;
                    }
                    if (!z3) {
                        iC = jVar.c();
                        if (iC >= 0) {
                            A0.b.h(gVar.f4217h);
                            MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) gVar.f4215f.remove();
                            bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                        } else if (iC == -2) {
                            gVar.f4217h = (MediaFormat) gVar.f4216g.remove();
                        }
                    }
                }
            } finally {
            }
        }
        return iC;
    }

    @Override // J0.l
    public void m(int i7, int i9, int i10, long j) {
        f fVar = (f) this.f4194e;
        RuntimeException runtimeException = (RuntimeException) fVar.f4207d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
        e eVarB = f.b();
        eVarB.f4197a = i7;
        eVarB.f4198b = i9;
        eVarB.f4200d = j;
        eVarB.f4201e = i10;
        d dVar = fVar.f4206c;
        int i11 = A.f7a;
        dVar.obtainMessage(0, eVarB).sendToTarget();
    }

    @Override // J0.l
    public void n(int i7, boolean z3) {
        ((MediaCodec) this.f4192c).releaseOutputBuffer(i7, z3);
    }

    @Override // N3.a
    public void o(AdInfoModel adInfoModel, boolean z3) {
        com.bumptech.glide.d.i0(adInfoModel);
    }

    @Override // J0.l
    public void p(P0.g gVar, Handler handler) {
        ((MediaCodec) this.f4192c).setOnFrameRenderedListener(new a(this, gVar, 0), handler);
    }

    @Override // N3.a
    public void q(AdInfoModel model, String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "error");
        M3.c.f5635b = false;
        if (model != null) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new O3.a(model, 1, errMsg, null), 3);
        }
        M3.c.b(this.f4191b + 1, (N3.a) this.f4192c, (Activity) this.f4193d, (String) this.f4194e);
    }

    @Override // N3.a
    public void r(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ad.setWancheng(true);
        this.f4190a = true;
        ((N3.a) this.f4192c).r(ad);
    }

    @Override // J0.l
    public void release() {
        try {
            if (this.f4191b == 1) {
                f fVar = (f) this.f4194e;
                if (fVar.f4209f) {
                    fVar.a();
                    fVar.f4205b.quit();
                }
                fVar.f4209f = false;
                g gVar = (g) this.f4193d;
                synchronized (gVar.f4210a) {
                    gVar.f4219l = true;
                    gVar.f4211b.quit();
                    gVar.a();
                }
            }
            this.f4191b = 2;
        } finally {
            if (!this.f4190a) {
                ((MediaCodec) this.f4192c).release();
                this.f4190a = true;
            }
        }
    }

    @Override // J0.l
    public ByteBuffer s(int i7) {
        return ((MediaCodec) this.f4192c).getOutputBuffer(i7);
    }

    @Override // J0.l
    public void setVideoScalingMode(int i7) {
        ((MediaCodec) this.f4192c).setVideoScalingMode(i7);
    }

    @Override // N3.a
    public void t(AdInfoModel model) {
        Intrinsics.checkNotNullParameter(model, "ad");
        M3.c.f5635b = false;
        M3.c.a();
        N3.a aVar = (N3.a) this.f4192c;
        aVar.t(model);
        if (this.f4190a) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(" ", "errMsg");
            AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new O3.a(model, 1, " ", null), 3);
        }
        aVar.o(model, this.f4190a);
    }

    @Override // N3.a
    public void v(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ad.setLaqu(true);
        M3.c.f5635b = true;
        ((N3.a) this.f4192c).v(ad);
    }

    @Override // N3.a
    public void w(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ad.setClick(true);
        ((N3.a) this.f4192c).w(ad);
    }

    public c(int i7, N3.a aVar, Activity activity, String str) {
        this.f4192c = aVar;
        this.f4193d = activity;
        this.f4194e = str;
        this.f4191b = i7;
    }

    public c(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2) {
        this.f4192c = mediaCodec;
        this.f4193d = new g(handlerThread);
        this.f4194e = new f(mediaCodec, handlerThread2);
        this.f4191b = 0;
    }
}
