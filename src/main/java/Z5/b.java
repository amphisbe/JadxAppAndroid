package Z5;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f8765a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8766b;

    public b(float f5, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f8765a;
            f5 += ((b) cVar).f8766b;
        }
        this.f8765a = cVar;
        this.f8766b = f5;
    }

    @Override // Z5.c
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f8765a.a(rectF) + this.f8766b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f8765a.equals(bVar.f8765a) && this.f8766b == bVar.f8766b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8765a, Float.valueOf(this.f8766b)});
    }
}
