package y0;

/* JADX INFO: loaded from: classes.dex */
public interface M {
    default void onAvailableCommandsChanged(L l9) {
    }

    default void onEvents(P p7, N n10) {
    }

    void onIsLoadingChanged(boolean z3);

    default void onIsPlayingChanged(boolean z3) {
    }

    default void onLoadingChanged(boolean z3) {
    }

    default void onMediaItemTransition(C4663z c4663z, int i7) {
    }

    default void onMediaMetadataChanged(C c5) {
    }

    void onPlayWhenReadyChanged(boolean z3, int i7);

    default void onPlaybackParametersChanged(K k) {
    }

    void onPlaybackStateChanged(int i7);

    default void onPlaybackSuppressionReasonChanged(int i7) {
    }

    default void onPlayerError(J j) {
    }

    default void onPlayerErrorChanged(J j) {
    }

    default void onPlayerStateChanged(boolean z3, int i7) {
    }

    default void onPositionDiscontinuity(int i7) {
    }

    default void onSeekProcessed() {
    }

    default void onTimelineChanged(X x3, int i7) {
    }

    default void onTracksChanged(Z z3, a0 a0Var) {
    }

    default void onTracksInfoChanged(g0 g0Var) {
    }

    default void onPositionDiscontinuity(O o9, O o10, int i7) {
    }
}
