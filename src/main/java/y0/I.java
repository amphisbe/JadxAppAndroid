package y0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class I extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f38978b;

    public I() {
        this.f38978b = -1.0f;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof I) {
            return this.f38978b == ((I) obj).f38978b;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f38978b)});
    }

    public I(float f5) {
        A0.b.d("percent must be in the range of [0, 100]", f5 >= 0.0f && f5 <= 100.0f);
        this.f38978b = f5;
    }
}
