package com.mbridge.msdk.playercommon.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackParameters;
import java.nio.ByteBuffer;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
public interface AudioSink {
    public static final long CURRENT_POSITION_NOT_SET = Long.MIN_VALUE;

    public static final class ConfigurationException extends Exception {
        public ConfigurationException(Throwable th) {
            super(th);
        }

        public ConfigurationException(String str) {
            super(str);
        }
    }

    public static final class InitializationException extends Exception {
        public final int audioTrackState;

        /* JADX WARN: Illegal instructions before constructor call */
        public InitializationException(int i7, int i9, int i10, int i11) {
            StringBuilder sbS = AbstractC3879d.s("AudioTrack init failed: ", i7, ", Config(", i9, ", ");
            sbS.append(i10);
            sbS.append(", ");
            sbS.append(i11);
            sbS.append(")");
            super(sbS.toString());
            this.audioTrackState = i7;
        }
    }

    public interface Listener {
        void onAudioSessionId(int i7);

        void onPositionDiscontinuity();

        void onUnderrun(int i7, long j, long j9);
    }

    public static final class WriteException extends Exception {
        public final int errorCode;

        public WriteException(int i7) {
            super(AbstractC3879d.k(i7, "AudioTrack write failed: "));
            this.errorCode = i7;
        }
    }

    void configure(int i7, int i9, int i10, int i11, @Nullable int[] iArr, int i12, int i13) throws ConfigurationException;

    void disableTunneling();

    void enableTunnelingV21(int i7);

    long getCurrentPositionUs(boolean z3);

    PlaybackParameters getPlaybackParameters();

    boolean handleBuffer(ByteBuffer byteBuffer, long j) throws InitializationException, WriteException;

    void handleDiscontinuity();

    boolean hasPendingData();

    boolean isEncodingSupported(int i7);

    boolean isEnded();

    void pause();

    void play();

    void playToEndOfStream() throws WriteException;

    void release();

    void reset();

    void setAudioAttributes(AudioAttributes audioAttributes);

    void setAudioSessionId(int i7);

    void setListener(Listener listener);

    PlaybackParameters setPlaybackParameters(PlaybackParameters playbackParameters);

    void setVolume(float f5);
}
