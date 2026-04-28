package H0;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import h6.I;
import h6.M;

/* JADX INFO: renamed from: H0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0480a {
    public static int[] a() {
        I i7 = M.f32673b;
        h6.H h9 = new h6.H();
        for (int i9 : C0481b.f3596e) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(i9).setSampleRate(48000).build(), new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build())) {
                h9.a(Integer.valueOf(i9));
            }
        }
        h9.a(2);
        return com.facebook.appevents.n.z(h9.f());
    }
}
