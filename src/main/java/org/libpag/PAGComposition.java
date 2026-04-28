package org.libpag;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class PAGComposition extends PAGLayer {
    static {
        com.bumptech.glide.d.m("pag");
        nativeInit();
    }

    public PAGComposition(long j) {
        super(j);
    }

    public static native PAGComposition Make(int i7, int i9);

    private static native void nativeInit();

    public native void addLayer(PAGLayer pAGLayer);

    public native void addLayerAt(PAGLayer pAGLayer, int i7);

    public native ByteBuffer audioBytes();

    public native PAGMarker[] audioMarkers();

    public native long audioStartTime();

    public native boolean contains(PAGLayer pAGLayer);

    public native PAGLayer getLayerAt(int i7);

    public native int getLayerIndex(PAGLayer pAGLayer);

    public native PAGLayer[] getLayersByName(String str);

    public native PAGLayer[] getLayersUnderPoint(float f5, float f10);

    public native int height();

    public native int numChildren();

    public native void removeAllLayers();

    public native PAGLayer removeLayer(PAGLayer pAGLayer);

    public native PAGLayer removeLayerAt(int i7);

    public native void setContentSize(int i7, int i9);

    public native void setLayerIndex(PAGLayer pAGLayer, int i7);

    public native void swapLayer(PAGLayer pAGLayer, PAGLayer pAGLayer2);

    public native void swapLayerAt(int i7, int i9);

    public native int width();
}
