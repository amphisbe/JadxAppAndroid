package org.libpag;

/* JADX INFO: loaded from: classes4.dex */
public class PAGTextLayer extends PAGLayer {
    static {
        com.bumptech.glide.d.m("pag");
        nativeInit();
    }

    public PAGTextLayer(long j) {
        super(j);
    }

    private static native void nativeInit();

    private native void setFont(String str, String str2);

    public native int fillColor();

    public native PAGFont font();

    public native float fontSize();

    public native void reset();

    public native void setFillColor(int i7);

    public void setFont(PAGFont pAGFont) {
        setFont(pAGFont.fontFamily, pAGFont.fontStyle);
    }

    public native void setFontSize(float f5);

    public native void setStrokeColor(int i7);

    public native void setText(String str);

    public native int strokeColor();

    public native String text();
}
