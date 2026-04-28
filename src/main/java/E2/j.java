package E2;

import X2.m;
import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f2115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap.Config f2117c;

    public j(e eVar) {
        this.f2115a = eVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f2116b == jVar.f2116b && m.a(this.f2117c, jVar.f2117c);
    }

    public final int hashCode() {
        int i7 = this.f2116b * 31;
        Bitmap.Config config = this.f2117c;
        return i7 + (config != null ? config.hashCode() : 0);
    }

    @Override // E2.h
    public final void offer() {
        this.f2115a.B0(this);
    }

    public final String toString() {
        return k.c(this.f2116b, this.f2117c);
    }
}
