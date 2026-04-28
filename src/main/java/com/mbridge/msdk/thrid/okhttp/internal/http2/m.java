package com.mbridge.msdk.thrid.okhttp.internal.http2;

import androidx.exifinterface.media.ExifInterface;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f28529b = new int[10];

    public void a() {
        this.f28528a = 0;
        Arrays.fill(this.f28529b, 0);
    }

    public int b() {
        if ((this.f28528a & 2) != 0) {
            return this.f28529b[1];
        }
        return -1;
    }

    public int c(int i7) {
        return (this.f28528a & 32) != 0 ? this.f28529b[5] : i7;
    }

    public boolean d(int i7) {
        return ((1 << i7) & this.f28528a) != 0;
    }

    public int b(int i7) {
        return (this.f28528a & 16) != 0 ? this.f28529b[4] : i7;
    }

    public int c() {
        return (this.f28528a & 128) != 0 ? this.f28529b[7] : ExifInterface.COLOR_SPACE_UNCALIBRATED;
    }

    public int d() {
        return Integer.bitCount(this.f28528a);
    }

    public m a(int i7, int i9) {
        if (i7 >= 0) {
            int[] iArr = this.f28529b;
            if (i7 < iArr.length) {
                this.f28528a = (1 << i7) | this.f28528a;
                iArr[i7] = i9;
            }
        }
        return this;
    }

    public int a(int i7) {
        return this.f28529b[i7];
    }

    public void a(m mVar) {
        for (int i7 = 0; i7 < 10; i7++) {
            if (mVar.d(i7)) {
                a(i7, mVar.a(i7));
            }
        }
    }
}
