package com.ss.ttvideoengine;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public interface VideoBufferListener {
    public static final int BUFFERING_TYPE_DECODER = 1;
    public static final int BUFFERING_TYPE_NET = 0;

    @Deprecated
    void onBufferEnd(int i7);

    @Deprecated
    void onBufferStart(int i7);
}
