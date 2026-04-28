package Wb;

import androidx.exifinterface.media.ExifInterface;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f8141b = new int[10];

    public final int a() {
        return (this.f8140a & 128) != 0 ? this.f8141b[7] : ExifInterface.COLOR_SPACE_UNCALIBRATED;
    }

    public final void b(C other) {
        Intrinsics.checkNotNullParameter(other, "other");
        for (int i7 = 0; i7 < 10; i7++) {
            if (((1 << i7) & other.f8140a) != 0) {
                c(i7, other.f8141b[i7]);
            }
        }
    }

    public final void c(int i7, int i9) {
        if (i7 >= 0) {
            int[] iArr = this.f8141b;
            if (i7 >= iArr.length) {
                return;
            }
            this.f8140a = (1 << i7) | this.f8140a;
            iArr[i7] = i9;
        }
    }
}
