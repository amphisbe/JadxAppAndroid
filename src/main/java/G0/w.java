package G0;

import B.L;
import B.RunnableC0324a;
import F0.C0459f;
import F0.C0460g;
import F0.C0464k;
import F0.C0467n;
import F0.C0470q;
import L0.A;
import L0.C0542n;
import L0.C0546s;
import L0.C0549v;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.media3.common.Player$Listener;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.ttm.player.MediaPlayer;
import h6.M;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArraySet;
import y0.AbstractC4645g;
import y0.C;
import y0.C4641c;
import y0.C4651m;
import y0.C4655q;
import y0.C4663z;
import y0.D;
import y0.F;
import y0.J;
import y0.K;
import y0.O;
import y0.P;
import y0.V;
import y0.W;
import y0.X;
import y0.Z;
import y0.a0;
import y0.e0;
import y0.g0;
import y0.h0;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Player$Listener, A, I0.e {
    private final A0.c clock;
    private final SparseArray<x> eventTimes;
    private A0.h handler;
    private boolean isSeeking;
    private A0.n listeners;
    private final v mediaPeriodQueueTracker;
    private final V period;
    private P player;
    private final W window;

    public w(A0.c cVar) {
        cVar.getClass();
        this.clock = cVar;
        int i7 = A0.A.f7a;
        Looper looperMyLooper = Looper.myLooper();
        this.listeners = new A0.n(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, cVar, new B4.b(6));
        V v10 = new V();
        this.period = v10;
        this.window = new W();
        this.mediaPeriodQueueTracker = new v(v10);
        this.eventTimes = new SparseArray<>();
    }

    private x generateLoadingMediaPeriodEventTime() {
        Object next;
        Object obj;
        C0549v c0549v;
        v vVar = this.mediaPeriodQueueTracker;
        if (vVar.f3210b.isEmpty()) {
            c0549v = null;
        } else {
            M m3 = vVar.f3210b;
            if (m3 == null) {
                Iterator<E> it = m3.iterator();
                do {
                    next = it.next();
                } while (it.hasNext());
                obj = next;
            } else {
                if (m3.isEmpty()) {
                    throw new NoSuchElementException();
                }
                obj = m3.get(m3.size() - 1);
            }
            c0549v = (C0549v) obj;
        }
        return generateEventTime(c0549v);
    }

    private x generateMediaPeriodEventTime(int i7, C0549v c0549v) {
        this.player.getClass();
        X x3 = X.f39025a;
        if (c0549v != null) {
            return ((X) this.mediaPeriodQueueTracker.f3211c.get(c0549v)) != null ? generateEventTime(c0549v) : generateEventTime(x3, i7, c0549v);
        }
        X currentTimeline = this.player.getCurrentTimeline();
        if (i7 < currentTimeline.n()) {
            x3 = currentTimeline;
        }
        return generateEventTime(x3, i7, null);
    }

    private x generatePlayingMediaPeriodEventTime() {
        return generateEventTime(this.mediaPeriodQueueTracker.f3213e);
    }

    private x generateReadingMediaPeriodEventTime() {
        return generateEventTime(this.mediaPeriodQueueTracker.f3214f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(y yVar, C4651m c4651m) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onAudioDecoderInitialized$4(x xVar, String str, long j, long j9, y yVar) {
        yVar.H();
        yVar.v();
        yVar.i0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onAudioDisabled$9(x xVar, C0459f c0459f, y yVar) {
        yVar.a();
        yVar.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onAudioEnabled$3(x xVar, C0459f c0459f, y yVar) {
        yVar.M();
        yVar.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onAudioInputFormatChanged$5(x xVar, C4655q c4655q, C0460g c0460g, y yVar) {
        yVar.B();
        yVar.t();
        yVar.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onDrmSessionAcquired$57(x xVar, int i7, y yVar) {
        yVar.J();
        yVar.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onIsLoadingChanged$37(x xVar, boolean z3, y yVar) {
        yVar.r();
        yVar.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onPositionDiscontinuity$47(x xVar, int i7, O o9, O o10, y yVar) {
        yVar.onPositionDiscontinuity();
        yVar.l0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onVideoDecoderInitialized$17(x xVar, String str, long j, long j9, y yVar) {
        yVar.X();
        yVar.c0();
        yVar.i0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onVideoDisabled$21(x xVar, C0459f c0459f, y yVar) {
        yVar.e();
        yVar.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onVideoEnabled$16(x xVar, C0459f c0459f, y yVar) {
        yVar.x();
        yVar.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onVideoInputFormatChanged$18(x xVar, C4655q c4655q, C0460g c0460g, y yVar) {
        yVar.n0();
        yVar.S();
        yVar.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onVideoSizeChanged$22(x xVar, h0 h0Var, y yVar) {
        yVar.p0();
        int i7 = h0Var.f39117a;
        yVar.h0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setPlayer$1(P p7, y yVar, C4651m c4651m) {
        SparseArray<x> sparseArray = this.eventTimes;
        SparseArray sparseArray2 = new SparseArray(c4651m.f39132a.size());
        for (int i7 = 0; i7 < c4651m.f39132a.size(); i7++) {
            int iA = c4651m.a(i7);
            x xVar = sparseArray.get(iA);
            xVar.getClass();
            sparseArray2.append(iA, xVar);
        }
        yVar.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseInternal() {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_IGNORE_SURFACE_CREATED, new d(xVarGenerateCurrentPlayerMediaPeriodEventTime, 6));
        A0.n nVar = this.listeners;
        CopyOnWriteArraySet<A0.m> copyOnWriteArraySet = nVar.f47d;
        for (A0.m mVar : copyOnWriteArraySet) {
            mVar.f43d = true;
            if (mVar.f42c) {
                C4651m c4651mD = mVar.f41b.d();
                nVar.f46c.c(mVar.f40a, c4651mD);
            }
        }
        copyOnWriteArraySet.clear();
        nVar.f50g = true;
    }

    public void addListener(y yVar) {
        yVar.getClass();
        A0.n nVar = this.listeners;
        if (nVar.f50g) {
            return;
        }
        nVar.f47d.add(new A0.m(yVar));
    }

    public final x generateCurrentPlayerMediaPeriodEventTime() {
        return generateEventTime(this.mediaPeriodQueueTracker.f3212d);
    }

    public final x generateEventTime(X x3, int i7, C0549v c0549v) {
        C0549v c0549v2 = x3.o() ? null : c0549v;
        ((B8.c) this.clock).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z3 = x3.equals(this.player.getCurrentTimeline()) && i7 == ((L) this.player).h0();
        long jC = 0;
        if (c0549v2 == null || !c0549v2.a()) {
            if (z3) {
                jC = this.player.getContentPosition();
            } else if (!x3.o()) {
                jC = AbstractC4645g.c(x3.m(i7, this.window, 0L).f39020l);
            }
        } else if (z3 && this.player.getCurrentAdGroupIndex() == c0549v2.f38969b && this.player.getCurrentAdIndexInAdGroup() == c0549v2.f38970c) {
            jC = this.player.getCurrentPosition();
        }
        return new x(jElapsedRealtime, x3, i7, c0549v2, jC, this.player.getCurrentTimeline(), ((L) this.player).h0(), this.mediaPeriodQueueTracker.f3212d, this.player.getCurrentPosition(), this.player.k());
    }

    public final void notifySeekStarted() {
        if (this.isSeeking) {
            return;
        }
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        this.isSeeking = true;
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, -1, new d(xVarGenerateCurrentPlayerMediaPeriodEventTime, 2));
    }

    @Override // androidx.media3.common.Player$Listener
    public final void onAudioAttributesChanged(C4641c c4641c) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_GS_GLOBAL_MUTE, new C0470q(1, xVarGenerateReadingMediaPeriodEventTime, c4641c));
    }

    public final void onAudioCodecError(Exception exc) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_SINGLE_MEDIA_CODEC, new a(xVarGenerateReadingMediaPeriodEventTime, exc, 2));
    }

    public final void onAudioDecoderInitialized(String str, long j, long j9) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, 1009, new h(xVarGenerateReadingMediaPeriodEventTime, str, j9, j, 0));
    }

    public final void onAudioDecoderReleased(String str) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, 1013, new b(xVarGenerateReadingMediaPeriodEventTime, str, 0));
    }

    public final void onAudioDisabled(C0459f c0459f) {
        x xVarGeneratePlayingMediaPeriodEventTime = generatePlayingMediaPeriodEventTime();
        sendEvent(xVarGeneratePlayingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_DYNAMIC_DROPPING_CHECK_COUNT, new i(xVarGeneratePlayingMediaPeriodEventTime, c0459f, 3));
    }

    public final void onAudioEnabled(C0459f c0459f) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, 1008, new i(xVarGenerateReadingMediaPeriodEventTime, c0459f, 2));
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(C4655q c4655q) {
    }

    public final void onAudioPositionAdvancing(long j) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, 1011, new o(xVarGenerateReadingMediaPeriodEventTime, j, 2));
    }

    @Override // androidx.media3.common.Player$Listener
    public final void onAudioSessionIdChanged(int i7) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_GS_ENABLE_GLOBAL_MUTE_FEATURE, new f(xVarGenerateReadingMediaPeriodEventTime, i7, 1));
    }

    public final void onAudioSinkError(Exception exc) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_DECISION_INFO_RECORD_MAX_COUNT, new a(xVarGenerateReadingMediaPeriodEventTime, exc, 3));
    }

    public final void onAudioUnderrun(int i7, long j, long j9) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, 1012, new l(xVarGenerateReadingMediaPeriodEventTime, i7, j, j9, 0));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public void onAvailableCommandsChanged(y0.L l9) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 13, new C0470q(3, xVarGenerateCurrentPlayerMediaPeriodEventTime, l9));
    }

    public final void onBandwidthSample(int i7, long j, long j9) {
        x xVarGenerateLoadingMediaPeriodEventTime = generateLoadingMediaPeriodEventTime();
        sendEvent(xVarGenerateLoadingMediaPeriodEventTime, 1006, new l(xVarGenerateLoadingMediaPeriodEventTime, i7, j, j9, 1));
    }

    @Override // L0.A
    public final void onDownstreamFormatChanged(int i7, C0549v c0549v, C0546s c0546s) {
        x xVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i7, c0549v);
        sendEvent(xVarGenerateMediaPeriodEventTime, 1004, new p(xVarGenerateMediaPeriodEventTime, c0546s, 0));
    }

    public final void onDrmKeysLoaded(int i7, C0549v c0549v) {
        x xVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i7, c0549v);
        sendEvent(xVarGenerateMediaPeriodEventTime, 1031, new d(xVarGenerateMediaPeriodEventTime, 4));
    }

    public final void onDrmKeysRemoved(int i7, C0549v c0549v) {
        x xVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i7, c0549v);
        sendEvent(xVarGenerateMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_DUMMYSURFACE_FORBID, new d(xVarGenerateMediaPeriodEventTime, 0));
    }

    public final void onDrmKeysRestored(int i7, C0549v c0549v) {
        x xVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i7, c0549v);
        sendEvent(xVarGenerateMediaPeriodEventTime, 1033, new d(xVarGenerateMediaPeriodEventTime, 1));
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onDrmSessionAcquired(int i7, C0549v c0549v) {
    }

    public final void onDrmSessionManagerError(int i7, C0549v c0549v, Exception exc) {
        x xVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i7, c0549v);
        sendEvent(xVarGenerateMediaPeriodEventTime, 1032, new a(xVarGenerateMediaPeriodEventTime, exc, 0));
    }

    public final void onDrmSessionReleased(int i7, C0549v c0549v) {
        x xVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i7, c0549v);
        sendEvent(xVarGenerateMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_FORBID_BUFFERING_VDEC_NOT_FINISHED, new d(xVarGenerateMediaPeriodEventTime, 5));
    }

    public final void onDroppedFrames(int i7, long j) {
        x xVarGeneratePlayingMediaPeriodEventTime = generatePlayingMediaPeriodEventTime();
        sendEvent(xVarGeneratePlayingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_SWITCH_DOWN_BUFFER_THRESHOLD, new c(xVarGeneratePlayingMediaPeriodEventTime, i7, j));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public final void onIsLoadingChanged(boolean z3) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 3, new k(xVarGenerateCurrentPlayerMediaPeriodEventTime, z3, 3));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public void onIsPlayingChanged(boolean z3) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 7, new k(xVarGenerateCurrentPlayerMediaPeriodEventTime, z3, 1));
    }

    @Override // L0.A
    public final void onLoadCanceled(int i7, C0549v c0549v, C0542n c0542n, C0546s c0546s) {
        x xVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i7, c0549v);
        sendEvent(xVarGenerateMediaPeriodEventTime, 1002, new n(xVarGenerateMediaPeriodEventTime, c0542n, c0546s, 1));
    }

    @Override // L0.A
    public final void onLoadCompleted(int i7, C0549v c0549v, C0542n c0542n, C0546s c0546s) {
        x xVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i7, c0549v);
        sendEvent(xVarGenerateMediaPeriodEventTime, 1001, new n(xVarGenerateMediaPeriodEventTime, c0542n, c0546s, 2));
    }

    @Override // L0.A
    public final void onLoadError(int i7, C0549v c0549v, final C0542n c0542n, final C0546s c0546s, final IOException iOException, final boolean z3) {
        final x xVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i7, c0549v);
        sendEvent(xVarGenerateMediaPeriodEventTime, 1003, new A0.k() { // from class: G0.s
            @Override // A0.k
            public final void invoke(Object obj) {
                if (obj != null) {
                    throw new ClassCastException();
                }
                IOException iOException2 = iOException;
                boolean z7 = z3;
                x xVar = xVarGenerateMediaPeriodEventTime;
                C0542n c0542n2 = c0542n;
                C0546s c0546s2 = c0546s;
                ((y) null).U();
            }
        });
    }

    @Override // L0.A
    public final void onLoadStarted(int i7, C0549v c0549v, C0542n c0542n, C0546s c0546s) {
        x xVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i7, c0549v);
        sendEvent(xVarGenerateMediaPeriodEventTime, 1000, new n(xVarGenerateMediaPeriodEventTime, c0542n, c0546s, 0));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z3) {
    }

    @Override // androidx.media3.common.Player$Listener
    public void onMaxSeekToPreviousPositionChanged(long j) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 18, new o(xVarGenerateCurrentPlayerMediaPeriodEventTime, j, 0));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public final void onMediaItemTransition(C4663z c4663z, int i7) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 1, new C0467n(xVarGenerateCurrentPlayerMediaPeriodEventTime, i7, 1, c4663z));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public void onMediaMetadataChanged(C c5) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 14, new r(xVarGenerateCurrentPlayerMediaPeriodEventTime, c5, 1));
    }

    @Override // androidx.media3.common.Player$Listener
    public final void onMetadata(F f5) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 1007, new C0470q(2, xVarGenerateCurrentPlayerMediaPeriodEventTime, f5));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public final void onPlayWhenReadyChanged(boolean z3, int i7) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 5, new g(xVarGenerateCurrentPlayerMediaPeriodEventTime, z3, i7, 1));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public final void onPlaybackParametersChanged(K k) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 12, new C0470q(8, xVarGenerateCurrentPlayerMediaPeriodEventTime, k));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public final void onPlaybackStateChanged(int i7) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 4, new f(xVarGenerateCurrentPlayerMediaPeriodEventTime, i7, 4));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public final void onPlaybackSuppressionReasonChanged(int i7) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 6, new f(xVarGenerateCurrentPlayerMediaPeriodEventTime, i7, 0));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public final void onPlayerError(J j) {
        C0549v c0549v;
        x xVarGenerateEventTime = (!(j instanceof C0464k) || (c0549v = ((C0464k) j).f2808h) == null) ? null : generateEventTime(new C0549v((D) c0549v));
        if (xVarGenerateEventTime == null) {
            xVarGenerateEventTime = generateCurrentPlayerMediaPeriodEventTime();
        }
        sendEvent(xVarGenerateEventTime, 10, new C0470q(7, xVarGenerateEventTime, j));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public final void onPlayerStateChanged(boolean z3, int i7) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, -1, new g(xVarGenerateCurrentPlayerMediaPeriodEventTime, z3, i7, 0));
    }

    @Override // androidx.media3.common.Player$Listener
    public void onPlaylistMetadataChanged(C c5) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 15, new r(xVarGenerateCurrentPlayerMediaPeriodEventTime, c5, 0));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i7) {
    }

    public final void onRenderedFirstFrame(Object obj, long j) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_THIRDPARTY_PROTOCOL_NAME, new t(xVarGenerateReadingMediaPeriodEventTime, j, obj));
    }

    @Override // androidx.media3.common.Player$Listener
    public final void onRepeatModeChanged(int i7) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 8, new f(xVarGenerateCurrentPlayerMediaPeriodEventTime, i7, 5));
    }

    @Override // androidx.media3.common.Player$Listener
    public void onSeekBackIncrementChanged(long j) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 16, new o(xVarGenerateCurrentPlayerMediaPeriodEventTime, j, 3));
    }

    @Override // androidx.media3.common.Player$Listener
    public void onSeekForwardIncrementChanged(long j) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 17, new o(xVarGenerateCurrentPlayerMediaPeriodEventTime, j, 1));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public final void onSeekProcessed() {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, -1, new d(xVarGenerateCurrentPlayerMediaPeriodEventTime, 3));
    }

    @Override // androidx.media3.common.Player$Listener
    public final void onShuffleModeEnabledChanged(boolean z3) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 9, new k(xVarGenerateCurrentPlayerMediaPeriodEventTime, z3, 0));
    }

    @Override // androidx.media3.common.Player$Listener
    public final void onSkipSilenceEnabledChanged(boolean z3) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_DECISION_INFO_CALLBACK, new k(xVarGenerateReadingMediaPeriodEventTime, z3, 2));
    }

    @Override // androidx.media3.common.Player$Listener
    public void onSurfaceSizeChanged(final int i7, final int i9) {
        final x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_CELLULAT_NET_ID, new A0.k() { // from class: G0.u
            @Override // A0.k
            public final void invoke(Object obj) {
                if (obj != null) {
                    throw new ClassCastException();
                }
                int i10 = i7;
                int i11 = i9;
                x xVar = xVarGenerateReadingMediaPeriodEventTime;
                ((y) null).onSurfaceSizeChanged();
            }
        });
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public final void onTimelineChanged(X x3, int i7) {
        v vVar = this.mediaPeriodQueueTracker;
        P p7 = this.player;
        p7.getClass();
        vVar.f3212d = v.b(p7, vVar.f3210b, vVar.f3213e, vVar.f3209a);
        vVar.d(p7.getCurrentTimeline());
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 0, new f(xVarGenerateCurrentPlayerMediaPeriodEventTime, i7, 3));
    }

    @Override // androidx.media3.common.Player$Listener
    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(e0 e0Var) {
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public final void onTracksChanged(Z z3, a0 a0Var) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 2, new m(0, xVarGenerateCurrentPlayerMediaPeriodEventTime, z3, a0Var));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public void onTracksInfoChanged(g0 g0Var) {
        x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 2, new C0470q(4, xVarGenerateCurrentPlayerMediaPeriodEventTime, g0Var));
    }

    public final void onUpstreamDiscarded(int i7, C0549v c0549v, C0546s c0546s) {
        x xVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i7, c0549v);
        sendEvent(xVarGenerateMediaPeriodEventTime, 1005, new p(xVarGenerateMediaPeriodEventTime, c0546s, 1));
    }

    public final void onVideoCodecError(Exception exc) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_ASYNC_MANAGE_RESOURCE, new a(xVarGenerateReadingMediaPeriodEventTime, exc, 1));
    }

    public final void onVideoDecoderInitialized(String str, long j, long j9) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_USER_AGENT, new h(xVarGenerateReadingMediaPeriodEventTime, str, j9, j, 1));
    }

    public final void onVideoDecoderReleased(String str) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, 1024, new b(xVarGenerateReadingMediaPeriodEventTime, str, 1));
    }

    public final void onVideoDisabled(C0459f c0459f) {
        x xVarGeneratePlayingMediaPeriodEventTime = generatePlayingMediaPeriodEventTime();
        sendEvent(xVarGeneratePlayingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_THIRDPARTY_PROTOCOL, new i(xVarGeneratePlayingMediaPeriodEventTime, c0459f, 1));
    }

    public final void onVideoEnabled(C0459f c0459f) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_ONLY_PLAY_AUDIO_FOR_BOTH_STREAM, new i(xVarGenerateReadingMediaPeriodEventTime, c0459f, 0));
    }

    public final void onVideoFrameProcessingOffset(long j, int i7) {
        x xVarGeneratePlayingMediaPeriodEventTime = generatePlayingMediaPeriodEventTime();
        sendEvent(xVarGeneratePlayingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_THIRDPARTY_PROTOCOL_PTR, new c(xVarGeneratePlayingMediaPeriodEventTime, j, i7));
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(C4655q c4655q) {
    }

    @Override // androidx.media3.common.Player$Listener
    public final void onVideoSizeChanged(h0 h0Var) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_THIRDPARTY_AVDICTIONARY_PTR, new C0470q(5, xVarGenerateReadingMediaPeriodEventTime, h0Var));
    }

    @Override // androidx.media3.common.Player$Listener
    public final void onVolumeChanged(final float f5) {
        final x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_STRATEGY_PARAMS_CALLBACK, new A0.k() { // from class: G0.e
            @Override // A0.k
            public final void invoke(Object obj) {
                if (obj != null) {
                    throw new ClassCastException();
                }
                x xVar = xVarGenerateReadingMediaPeriodEventTime;
                float f10 = f5;
                ((y) null).z();
            }
        });
    }

    public void release() {
        A0.h hVar = this.handler;
        A0.b.h(hVar);
        ((A0.w) hVar).f73a.post(new RunnableC0324a(this, 3));
    }

    public void removeListener(y yVar) {
        A0.n nVar = this.listeners;
        CopyOnWriteArraySet<A0.m> copyOnWriteArraySet = nVar.f47d;
        for (A0.m mVar : copyOnWriteArraySet) {
            if (mVar.f40a.equals(yVar)) {
                mVar.f43d = true;
                if (mVar.f42c) {
                    C4651m c4651mD = mVar.f41b.d();
                    nVar.f46c.c(mVar.f40a, c4651mD);
                }
                copyOnWriteArraySet.remove(mVar);
            }
        }
    }

    public final void sendEvent(x xVar, int i7, A0.k kVar) {
        this.eventTimes.put(i7, xVar);
        A0.n nVar = this.listeners;
        nVar.b(i7, kVar);
        nVar.a();
    }

    public void setPlayer(P p7, Looper looper) {
        A0.b.g(this.player == null || this.mediaPeriodQueueTracker.f3210b.isEmpty());
        p7.getClass();
        this.player = p7;
        this.handler = ((B8.c) this.clock).h(looper, null);
        A0.n nVar = this.listeners;
        this.listeners = new A0.n(nVar.f47d, looper, nVar.f44a, new C0470q(6, this, p7));
    }

    public final void updateMediaPeriodQueueInfo(List<C0549v> list, C0549v c0549v) {
        v vVar = this.mediaPeriodQueueTracker;
        P p7 = this.player;
        p7.getClass();
        vVar.getClass();
        vVar.f3210b = M.n(list);
        if (!list.isEmpty()) {
            vVar.f3213e = list.get(0);
            c0549v.getClass();
            vVar.f3214f = c0549v;
        }
        if (vVar.f3212d == null) {
            vVar.f3212d = v.b(p7, vVar.f3210b, vVar.f3213e, vVar.f3209a);
        }
        vVar.d(p7.getCurrentTimeline());
    }

    public final void onAudioInputFormatChanged(C4655q c4655q, C0460g c0460g) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, 1010, new j(xVarGenerateReadingMediaPeriodEventTime, c4655q, c0460g, 1));
    }

    public final void onDrmSessionAcquired(int i7, C0549v c0549v, int i9) {
        x xVarGenerateMediaPeriodEventTime = generateMediaPeriodEventTime(i7, c0549v);
        sendEvent(xVarGenerateMediaPeriodEventTime, AVMDLDataLoader.KeyIsPreloadStragetyWhenPlay, new f(xVarGenerateMediaPeriodEventTime, i9, 2));
    }

    @Override // androidx.media3.common.Player$Listener, y0.M
    public final void onPositionDiscontinuity(final O o9, final O o10, final int i7) {
        if (i7 == 1) {
            this.isSeeking = false;
        }
        v vVar = this.mediaPeriodQueueTracker;
        P p7 = this.player;
        p7.getClass();
        vVar.f3212d = v.b(p7, vVar.f3210b, vVar.f3213e, vVar.f3209a);
        final x xVarGenerateCurrentPlayerMediaPeriodEventTime = generateCurrentPlayerMediaPeriodEventTime();
        sendEvent(xVarGenerateCurrentPlayerMediaPeriodEventTime, 11, new A0.k() { // from class: G0.q
            @Override // A0.k
            public final void invoke(Object obj) {
                if (obj != null) {
                    throw new ClassCastException();
                }
                w.lambda$onPositionDiscontinuity$47(xVarGenerateCurrentPlayerMediaPeriodEventTime, i7, o9, o10, null);
            }
        });
    }

    public final void onVideoInputFormatChanged(C4655q c4655q, C0460g c0460g) {
        x xVarGenerateReadingMediaPeriodEventTime = generateReadingMediaPeriodEventTime();
        sendEvent(xVarGenerateReadingMediaPeriodEventTime, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_SWITCH_NUMBER_THRESHOLD, new j(xVarGenerateReadingMediaPeriodEventTime, c4655q, c0460g, 0));
    }

    private x generateEventTime(C0549v c0549v) {
        this.player.getClass();
        X x3 = c0549v == null ? null : (X) this.mediaPeriodQueueTracker.f3211c.get(c0549v);
        if (c0549v != null && x3 != null) {
            return generateEventTime(x3, x3.g(c0549v.f38968a, this.period).f39003c, c0549v);
        }
        int iH0 = ((L) this.player).h0();
        X currentTimeline = this.player.getCurrentTimeline();
        if (iH0 >= currentTimeline.n()) {
            currentTimeline = X.f39025a;
        }
        return generateEventTime(currentTimeline, iH0, null);
    }
}
