package com.ss.texturerender.producer;

import android.os.Handler;
import com.ss.texturerender.IFrameAvailableListener;
import com.ss.texturerender.effect.EffectTexture;

/* JADX INFO: loaded from: classes3.dex */
public interface IFrameProducer {
    EffectTexture getEffectTexture();

    int getProducerType();

    long getTimestamp();

    void getTransformMatrix(float[] fArr);

    void release();

    void releaseOffScreenSurface();

    void setOnFrameAvailableListener(IFrameAvailableListener iFrameAvailableListener, Handler handler);

    void updateImage();

    void updateTexDimension(int i7, int i9);
}
