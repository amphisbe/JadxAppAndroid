package J0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface l {
    MediaFormat b();

    ByteBuffer d(int i7);

    void e(Surface surface);

    void flush();

    void g(int i7, E0.b bVar, long j);

    void h(Bundle bundle);

    void i(int i7, long j);

    int j();

    int k(MediaCodec.BufferInfo bufferInfo);

    void m(int i7, int i9, int i10, long j);

    void n(int i7, boolean z3);

    void p(P0.g gVar, Handler handler);

    void release();

    ByteBuffer s(int i7);

    void setVideoScalingMode(int i7);
}
