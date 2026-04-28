package com.ss.ttvideoengine;

import com.ss.texturerender.VideoSurface;
import java.io.Serializable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements VideoSurface.SaveFrameCallback, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnapshotListener f30762a;

    public /* synthetic */ e(SnapshotListener snapshotListener) {
        this.f30762a = snapshotListener;
    }

    @Override // com.ss.texturerender.VideoSurface.SaveFrameCallback
    public final int onFrame(ByteBuffer byteBuffer, int i7, int i9) {
        return TTVideoEngineImpl.lambda$snapshot$d0aa4498$1(this.f30762a, byteBuffer, i7, i9);
    }
}
