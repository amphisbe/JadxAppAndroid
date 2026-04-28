package Z5;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8764a;

    public a(float f5) {
        this.f8764a = f5;
    }

    @Override // Z5.c
    public final float a(RectF rectF) {
        return this.f8764a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f8764a == ((a) obj).f8764a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f8764a)});
    }
}
