package org.libpag;

/* JADX INFO: loaded from: classes4.dex */
public class PAGSolidLayer extends PAGLayer {
    static {
        com.bumptech.glide.d.m("pag");
        nativeInit();
    }

    public PAGSolidLayer(long j) {
        super(j);
    }

    private static native void nativeInit();

    public native void setSolidColor(int i7);

    public native int solidColor();
}
