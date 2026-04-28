package Pb;

import dc.C3340k;
import dc.InterfaceC3338i;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class V {
    public static final U Companion = new U();

    public static final V create(J j, C3340k content) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(content, "<this>");
        return new S(j, content, 2);
    }

    public abstract long contentLength();

    public abstract J contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(InterfaceC3338i interfaceC3338i);

    public static final V create(J j, File file) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(file, "<this>");
        return new S(j, file, 0);
    }

    public static final V create(J j, String content) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return U.b(content, j);
    }

    public static final V create(J j, byte[] content) {
        U u10 = Companion;
        u10.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return U.c(u10, j, content, 0, 12);
    }

    public static final V create(J j, byte[] content, int i7) {
        U u10 = Companion;
        u10.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return U.c(u10, j, content, i7, 8);
    }

    public static final V create(String str, J j) {
        Companion.getClass();
        return U.b(str, j);
    }

    public static final V create(byte[] bArr) {
        U u10 = Companion;
        u10.getClass();
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return U.d(u10, bArr, null, 0, 7);
    }

    public static final V create(byte[] bArr, J j) {
        U u10 = Companion;
        u10.getClass();
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return U.d(u10, bArr, j, 0, 6);
    }

    public static final V create(byte[] bArr, J j, int i7) {
        U u10 = Companion;
        u10.getClass();
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return U.d(u10, bArr, j, i7, 4);
    }

    public static final V create(byte[] bArr, J j, int i7, int i9) {
        Companion.getClass();
        return U.a(j, bArr, i7, i9);
    }

    public static final V create(C3340k c3340k, J j) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(c3340k, "<this>");
        return new S(j, c3340k, 2);
    }

    public static final V create(File file, J j) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(file, "<this>");
        return new S(j, file, 0);
    }

    public static final V create(J j, byte[] content, int i7, int i9) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return U.a(j, content, i7, i9);
    }
}
