package com.mbridge.msdk.playercommon.exoplayer2.upstream;

/* JADX INFO: loaded from: classes3.dex */
public interface TransferListener<S> {
    void onBytesTransferred(S s3, int i7);

    void onTransferEnd(S s3);

    void onTransferStart(S s3, DataSpec dataSpec);
}
