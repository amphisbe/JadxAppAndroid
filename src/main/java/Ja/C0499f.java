package Ja;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: renamed from: Ja.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0499f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0495b f4545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4546b;

    public C0499f(int i7, AbstractC0495b abstractC0495b) {
        this.f4545a = abstractC0495b;
        this.f4546b = i7;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0499f)) {
            return false;
        }
        C0499f c0499f = (C0499f) obj;
        return this.f4545a == c0499f.f4545a && this.f4546b == c0499f.f4546b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f4545a) * ExifInterface.COLOR_SPACE_UNCALIBRATED) + this.f4546b;
    }
}
