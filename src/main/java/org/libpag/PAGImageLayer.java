package org.libpag;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class PAGImageLayer extends PAGLayer {
    static {
        com.bumptech.glide.d.m("pag");
        nativeInit();
    }

    public PAGImageLayer(long j) {
        super(j);
    }

    public static PAGImageLayer Make(int i7, int i9, long j) {
        long jNativeMake = nativeMake(i7, i9, j);
        if (jNativeMake == 0) {
            return null;
        }
        return new PAGImageLayer(jNativeMake);
    }

    private static native void nativeInit();

    private static native long nativeMake(int i7, int i9, long j);

    private native void replaceImage(long j);

    private native void setImage(long j);

    public native long contentDuration();

    public native PAGVideoRange[] getVideoRanges();

    public native ByteBuffer imageBytes();

    public void replaceImage(PAGImage pAGImage) {
        replaceImage(pAGImage == null ? 0L : pAGImage.nativeContext);
    }

    public void setImage(PAGImage pAGImage) {
        setImage(pAGImage == null ? 0L : pAGImage.nativeContext);
    }
}
