package com.ss.texturerender.effect.vr.director;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public interface IDirector {
    void getView(float[] fArr, int i7);

    void reset();

    void setParam(Bundle bundle);

    void start();

    void stop();
}
