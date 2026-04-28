package com.mbridge.msdk.playercommon.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public interface ControlDispatcher {
    boolean dispatchSeekTo(Player player, int i7, long j);

    boolean dispatchSetPlayWhenReady(Player player, boolean z3);

    boolean dispatchSetRepeatMode(Player player, int i7);

    boolean dispatchSetShuffleModeEnabled(Player player, boolean z3);

    boolean dispatchStop(Player player, boolean z3);
}
