package y0;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class S extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f38997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f38998c;

    public S(int i7) {
        A0.b.d("maxStars must be a positive integer", i7 > 0);
        this.f38997b = i7;
        this.f38998c = -1.0f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof S)) {
            return false;
        }
        S s3 = (S) obj;
        return this.f38997b == s3.f38997b && this.f38998c == s3.f38998c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f38997b), Float.valueOf(this.f38998c)});
    }

    public S(int i7, float f5) {
        boolean z3 = false;
        A0.b.d("maxStars must be a positive integer", i7 > 0);
        if (f5 >= 0.0f && f5 <= i7) {
            z3 = true;
        }
        A0.b.d("starRating is out of range [0, maxStars]", z3);
        this.f38997b = i7;
        this.f38998c = f5;
    }
}
