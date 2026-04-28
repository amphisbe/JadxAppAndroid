package y0;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class K implements InterfaceC4644f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final K f38981d = new K(1.0f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f38982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f38983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38984c;

    public K(float f5, float f10) {
        A0.b.e(f5 > 0.0f);
        A0.b.e(f10 > 0.0f);
        this.f38982a = f5;
        this.f38983b = f10;
        this.f38984c = Math.round(f5 * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || K.class != obj.getClass()) {
            return false;
        }
        K k = (K) obj;
        return this.f38982a == k.f38982a && this.f38983b == k.f38983b;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f38983b) + ((Float.floatToRawIntBits(this.f38982a) + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f38982a), Float.valueOf(this.f38983b)};
        int i7 = A0.A.f7a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}
