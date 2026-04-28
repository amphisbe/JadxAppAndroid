package com.ss.texturerender;

import com.ss.texturerender.effect.PicoTextureObj;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public interface VideoSurfaceTexturePicoInterface {
    int[] getFovResult();

    void setIsPicoVRScene(boolean z3);

    void updatePicoTextureObj(HashMap<Integer, PicoTextureObj> map);
}
