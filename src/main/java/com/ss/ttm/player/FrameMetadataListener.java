package com.ss.ttm.player;

import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface FrameMetadataListener {
    default void didReceivePacket(int i7, long j, long j9, Map<Integer, String> map) {
    }

    void frameDTSNotify(int i7, long j, long j9);

    default void onAbrDecisionInfo(long j, String str) {
    }

    void onFrameAboutToBeRendered(int i7, long j, long j9, Map<Integer, String> map);

    default void receiveBinarySei(ByteBuffer byteBuffer) {
    }

    void updateFrameTerminatedDTS(int i7, long j, long j9);
}
