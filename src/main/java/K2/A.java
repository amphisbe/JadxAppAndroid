package K2;

import android.graphics.Bitmap;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class A implements D2.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4616a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4617b;

    public A(byte[] bArr) {
        X2.g.c(bArr, "Argument must not be null");
        this.f4617b = bArr;
    }

    private final void a() {
    }

    private final void c() {
    }

    private final void d() {
    }

    @Override // D2.B
    public final Class b() {
        switch (this.f4616a) {
            case 0:
                return Bitmap.class;
            case 1:
                return byte[].class;
            default:
                return ((File) this.f4617b).getClass();
        }
    }

    @Override // D2.B
    public final Object get() {
        switch (this.f4616a) {
            case 0:
                return (Bitmap) this.f4617b;
            case 1:
                return (byte[]) this.f4617b;
            default:
                return (File) this.f4617b;
        }
    }

    @Override // D2.B
    public final int getSize() {
        switch (this.f4616a) {
            case 0:
                return X2.m.c((Bitmap) this.f4617b);
            case 1:
                return ((byte[]) this.f4617b).length;
            default:
                return 1;
        }
    }

    @Override // D2.B
    public final void recycle() {
        int i7 = this.f4616a;
    }

    public A(File file) {
        X2.g.c(file, "Argument must not be null");
        this.f4617b = file;
    }

    public A(Bitmap bitmap) {
        this.f4617b = bitmap;
    }
}
