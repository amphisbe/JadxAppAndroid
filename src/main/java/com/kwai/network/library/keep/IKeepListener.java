package com.kwai.network.library.keep;

import android.annotation.SuppressLint;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.media3.common.Player$Listener;
import java.util.List;
import y0.C;
import y0.C4641c;
import y0.C4648j;
import y0.C4663z;
import y0.F;
import y0.J;
import y0.K;
import y0.L;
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

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"UnsafeOptInUsageError"})
public interface IKeepListener extends Player$Listener {
    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onAudioAttributesChanged(C4641c c4641c) {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onAudioSessionIdChanged(int i7) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    default void onAvailableCommandsChanged(L l9) {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onCues(List<C4737b> list) {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onDeviceInfoChanged(C4648j c4648j) {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onDeviceVolumeChanged(int i7, boolean z3) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    default void onEvents(P p7, N n10) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    default void onIsLoadingChanged(boolean z3) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    default void onIsPlayingChanged(boolean z3) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    @Deprecated
    default void onLoadingChanged(boolean z3) {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onMaxSeekToPreviousPositionChanged(long j) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    default void onMediaItemTransition(@Nullable C4663z c4663z, int i7) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    default void onMediaMetadataChanged(C c5) {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onMetadata(F f5) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    default void onPlayWhenReadyChanged(boolean z3, int i7) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    default void onPlaybackParametersChanged(K k) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    default void onPlaybackStateChanged(int i7) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    default void onPlaybackSuppressionReasonChanged(int i7) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    default void onPlayerError(J j) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    default void onPlayerErrorChanged(@Nullable J j) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    @Deprecated
    default void onPlayerStateChanged(boolean z3, int i7) {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onPlaylistMetadataChanged(C c5) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    @Deprecated
    default void onPositionDiscontinuity(int i7) {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onRenderedFirstFrame() {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onRepeatModeChanged(int i7) {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onSeekBackIncrementChanged(long j) {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onSeekForwardIncrementChanged(long j) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    @Deprecated
    default void onSeekProcessed() {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onShuffleModeEnabledChanged(boolean z3) {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onSkipSilenceEnabledChanged(boolean z3) {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onSurfaceSizeChanged(int i7, int i9) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    default void onTimelineChanged(X x3, int i7) {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onTrackSelectionParametersChanged(e0 e0Var) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    @Deprecated
    default void onTracksChanged(Z z3, a0 a0Var) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    default void onTracksInfoChanged(g0 g0Var) {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onVideoSizeChanged(h0 h0Var) {
    }

    @Override // androidx.media3.common.Player$Listener
    @Keep
    default void onVolumeChanged(float f5) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Keep
    default void onPositionDiscontinuity(O o9, O o10, int i7) {
    }
}
