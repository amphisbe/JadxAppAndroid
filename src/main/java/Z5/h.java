package Z5;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8804a;

    public h(float f5) {
        this.f8804a = f5;
    }

    @Override // Z5.c
    public final float a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f8804a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f8804a == ((h) obj).f8804a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f8804a)});
    }
}
