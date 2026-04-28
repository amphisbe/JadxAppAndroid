package org.libpag;

/* JADX INFO: loaded from: classes4.dex */
public abstract class VideoDecoder {
    static {
        com.bumptech.glide.d.m("pag");
    }

    public static native void RegisterSoftwareDecoderFactory(long j);

    public static native void SetMaxHardwareDecoderCount(int i7);
}
