package androidx.media3.common;

import java.util.List;
import y0.C;
import y0.C4641c;
import y0.C4648j;
import y0.C4663z;
import y0.F;
import y0.J;
import y0.K;
import y0.L;
import y0.M;
import y0.N;
import y0.O;
import y0.P;
import y0.X;
import y0.Z;
import y0.a0;
import y0.e0;
import y0.g0;
import y0.h0;
import z0.C4737b;

/* JADX INFO: loaded from: classes.dex */
public interface Player$Listener extends M {
    default void onAudioAttributesChanged(C4641c c4641c) {
    }

    default void onAudioSessionIdChanged(int i7) {
    }

    @Override // y0.M
    default void onAvailableCommandsChanged(L l9) {
    }

    default void onCues(List<C4737b> list) {
    }

    default void onDeviceInfoChanged(C4648j c4648j) {
    }

    default void onDeviceVolumeChanged(int i7, boolean z3) {
    }

    @Override // y0.M
    default void onEvents(P p7, N n10) {
    }

    @Override // y0.M
    default void onIsLoadingChanged(boolean z3) {
    }

    @Override // y0.M
    default void onIsPlayingChanged(boolean z3) {
    }

    @Override // y0.M
    @Deprecated
    /* bridge */ /* synthetic */ default void onLoadingChanged(boolean z3) {
    }

    /* bridge */ /* synthetic */ default void onMaxSeekToPreviousPositionChanged(long j) {
    }

    @Override // y0.M
    default void onMediaItemTransition(C4663z c4663z, int i7) {
    }

    @Override // y0.M
    default void onMediaMetadataChanged(C c5) {
    }

    default void onMetadata(F f5) {
    }

    @Override // y0.M
    default void onPlayWhenReadyChanged(boolean z3, int i7) {
    }

    @Override // y0.M
    default void onPlaybackParametersChanged(K k) {
    }

    @Override // y0.M
    default void onPlaybackStateChanged(int i7) {
    }

    @Override // y0.M
    default void onPlaybackSuppressionReasonChanged(int i7) {
    }

    @Override // y0.M
    default void onPlayerError(J j) {
    }

    @Override // y0.M
    default void onPlayerErrorChanged(J j) {
    }

    @Override // y0.M
    @Deprecated
    /* bridge */ /* synthetic */ default void onPlayerStateChanged(boolean z3, int i7) {
    }

    default void onPlaylistMetadataChanged(C c5) {
    }

    @Override // y0.M
    @Deprecated
    /* bridge */ /* synthetic */ default void onPositionDiscontinuity(int i7) {
    }

    default void onRenderedFirstFrame() {
    }

    default void onRepeatModeChanged(int i7) {
    }

    default void onSeekBackIncrementChanged(long j) {
    }

    default void onSeekForwardIncrementChanged(long j) {
    }

    @Override // y0.M
    @Deprecated
    /* bridge */ /* synthetic */ default void onSeekProcessed() {
    }

    default void onShuffleModeEnabledChanged(boolean z3) {
    }

    default void onSkipSilenceEnabledChanged(boolean z3) {
    }

    default void onSurfaceSizeChanged(int i7, int i9) {
    }

    @Override // y0.M
    default void onTimelineChanged(X x3, int i7) {
    }

    /* bridge */ /* synthetic */ default void onTrackSelectionParametersChanged(e0 e0Var) {
    }

    @Override // y0.M
    @Deprecated
    /* bridge */ /* synthetic */ default void onTracksChanged(Z z3, a0 a0Var) {
    }

    @Override // y0.M
    default void onTracksInfoChanged(g0 g0Var) {
    }

    default void onVideoSizeChanged(h0 h0Var) {
    }

    default void onVolumeChanged(float f5) {
    }

    @Override // y0.M
    default void onPositionDiscontinuity(O o9, O o10, int i7) {
    }
}
