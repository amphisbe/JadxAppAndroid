package com.ss.ttm.player;

import Z1.a;
import android.annotation.SuppressLint;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.SystemClock;
import com.ss.ttm.utils.AVLogger;
import com.ss.ttm.utils.Util;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Locale;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class AJVoice implements AudioTrack.OnPlaybackPositionUpdateListener {
    private static final int DISCONTINGUNITY_MS = 200;
    private static final int ERROR_FORMAT_ILLEGAL = -12;
    private static final int ERROR_NULL_BUFFER = -10;
    private static final int ERROR_SIZE_ILLEGAL = -11;
    private static final long FORCE_RESET_WORKAROUND_TIMEOUT_MS = 200;
    private static final int MAX_LATENCY_MS = 5000;
    private static final long MAX_PCM_BUFFER_DURATION_US = 750000;
    private static final int MIN_LATENCY_CHECK_MS = 500;
    private static final long MIN_PCM_BUFFER_DURATION_US = 250000;
    private static final int MS_UNIT = 1000;
    private static final int PCM_BUFFER_MULTIPLICATION_FACTOR = 4;
    private static final long RELEASE_WORKAROUND_TIME_MS = 80;
    private static final int SDK_INT = Build.VERSION.SDK_INT;
    private static final int START_NO_SET = -1;
    private static final int S_FAIL = -1;
    private static final int S_OK = 0;
    private static final String TAG = "JAJVoice";
    private static final long TIME_UNSET = -9223372036854775807L;
    private static final int kNoSettingVolume = -1;
    private static String mDeviceName = null;
    private static boolean mNeedReleaseWorkAround = false;
    private AudioTrackPositionTracker audioTrackPositionTracker;
    private byte[] mMinBytes;
    private int mOutputPcmFrameSize;
    private long mRawPlaybackHeadWrapCount;
    private ConditionVariable mReleasingConditionVariable;
    private int mStartMediaTimeMs;
    private AudioTrack mAudioTrack = null;
    private TTPlayer mPlayer = null;
    private int mBlockSize = 2048;
    private int mSampleRate = 44100;
    private int mChannels = 2;
    private int mSampleBytes = 2;
    private int mSampleFormat = 0;
    private int mFrameSamples = 0;
    private AudioManager mAudioManager = null;
    private int mChannelsLayout = 0;
    private int mAudioFormat = 2;
    private float mLeftVolume = -1.0f;
    private int mMaxVolume = 0;
    private volatile boolean mStoped = true;
    private int mSerial = -1;
    private Method getLatencyMethod = null;
    private int mTrackBufferSize = 0;
    private int mLatencyMs = 0;
    private int mBufferSizeMs = 0;
    private long mLastGetLatencyMs = 0;
    private long mWrittenPcmBytes = 0;
    private long lastRawPlaybackHeadPosition = 0;
    private long forceResetWorkaroundTimeMs = -9223372036854775807L;
    private long mStartTime = 0;
    private int mStreamType = 3;
    private int mEnableAudioTrackSmoothClock = 0;
    private int mSessionId = -1;
    private int mContentType = -1;
    private ByteBuffer mPCMFrameBuffer = null;
    private boolean mUseDirectBuffer = false;
    private int mCalibrationType = 0;
    private AudioTrackPool mAudioTrackPool = null;
    private boolean mEnableAudioTrackPool = false;
    private boolean mForceReleaseAudioTrackByPool = false;
    private boolean mBufferSizeError = false;

    @Keep
    private long mNativeObject = 0;

    @CalledByNative
    public AJVoice() {
        AVLogger.InfoTrackLife(TAG, this, "JAJVoice#^");
        this.mStartMediaTimeMs = -1;
        if (mDeviceName == null) {
            String str = Build.DEVICE;
            mDeviceName = str;
            if (str.equals("OnePlus6T")) {
                AVLogger.Debug(TAG, this, "device need workaround");
                mNeedReleaseWorkAround = true;
            }
        }
    }

    private int calTrackBufferSize(int i7) {
        int i9 = i7 * 4;
        int pcmFrameSize = getPcmFrameSize(this.mAudioFormat, this.mChannels);
        long jDurationUsToBytes = durationUsToBytes(MIN_PCM_BUFFER_DURATION_US, this.mSampleRate, pcmFrameSize);
        long jDurationUsToBytes2 = durationUsToBytes(MAX_PCM_BUFFER_DURATION_US, this.mSampleRate, pcmFrameSize);
        long j = i9;
        if (j < jDurationUsToBytes) {
            i9 = (int) jDurationUsToBytes;
        } else if (j > jDurationUsToBytes2) {
            i9 = (int) jDurationUsToBytes2;
        }
        if (i9 >= i7) {
            i7 = i9;
        }
        return (((i7 + pcmFrameSize) - 1) / pcmFrameSize) * pcmFrameSize;
    }

    private AudioTrack createAudioTrack() {
        int i7 = Util.SDK_INT;
        return (i7 < 26 || this.mCalibrationType != 3) ? (i7 < 21 || this.mContentType == -1) ? createAudioTrackV9() : createAudioTrackV21() : createAudioTrackV26();
    }

    @SuppressLint({"WrongConstant"})
    private AudioTrack createAudioTrackV21() {
        AudioAttributes.Builder builder = new AudioAttributes.Builder();
        builder.setLegacyStreamType(this.mStreamType);
        int i7 = this.mContentType;
        if (i7 != -1) {
            builder.setContentType(i7);
        }
        AudioAttributes audioAttributesBuild = builder.build();
        AudioFormat audioFormatBuild = new AudioFormat.Builder().setChannelMask(this.mChannelsLayout).setEncoding(this.mAudioFormat).setSampleRate(this.mSampleRate).build();
        int i9 = this.mTrackBufferSize;
        int i10 = this.mSessionId;
        if (i10 == -1) {
            i10 = 0;
        }
        return new AudioTrack(audioAttributesBuild, audioFormatBuild, i9, 1, i10);
    }

    @SuppressLint({"WrongConstant"})
    private AudioTrack createAudioTrackV26() {
        AudioTrack.Builder builder = new AudioTrack.Builder();
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setUsage(1);
        int i7 = this.mContentType;
        if (i7 == -1) {
            i7 = 3;
        }
        return builder.setAudioAttributes(usage.setContentType(i7).setLegacyStreamType(this.mStreamType).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(this.mAudioFormat).setSampleRate(this.mSampleRate).setChannelMask(this.mChannelsLayout).build()).setBufferSizeInBytes(this.mTrackBufferSize).build();
    }

    private AudioTrack createAudioTrackV9() {
        return this.mSessionId == -1 ? new AudioTrack(this.mStreamType, this.mSampleRate, this.mChannelsLayout, this.mAudioFormat, this.mTrackBufferSize, 1) : new AudioTrack(this.mStreamType, this.mSampleRate, this.mChannelsLayout, this.mAudioFormat, this.mTrackBufferSize, 1, this.mSessionId);
    }

    public static long durationUsToBytes(long j, int i7, int i9) {
        return ((j * ((long) i7)) * ((long) i9)) / 1000000;
    }

    public static int getAudioTrackChannelConfig(int i7) {
        switch (i7) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                return 6396;
            default:
                return 0;
        }
    }

    public static int getPcmFrameSize(int i7, int i9) {
        if (i7 == 2) {
            return i9 * 2;
        }
        if (i7 == 3) {
            return i9;
        }
        throw new IllegalArgumentException();
    }

    private long getPlaybackBytes() {
        return getPlaybackHeadPosition() * ((long) getPcmFrameSize(this.mAudioFormat, this.mChannels));
    }

    private long getPlaybackHeadPosition() {
        int playState = this.mAudioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) this.mAudioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (playbackHeadPosition == 0 && this.lastRawPlaybackHeadPosition > 0 && playState == 3) {
            if (this.forceResetWorkaroundTimeMs == -9223372036854775807L) {
                this.forceResetWorkaroundTimeMs = SystemClock.elapsedRealtime();
            }
            return this.lastRawPlaybackHeadPosition;
        }
        this.forceResetWorkaroundTimeMs = -9223372036854775807L;
        this.lastRawPlaybackHeadPosition = playbackHeadPosition;
        return playbackHeadPosition;
    }

    private long getPlaybackHeadPositionV2() {
        int playState = this.mAudioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = ((long) this.mAudioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (Util.SDK_INT <= 29) {
            if (playbackHeadPosition == 0 && this.lastRawPlaybackHeadPosition > 0 && playState == 3) {
                if (this.forceResetWorkaroundTimeMs == -9223372036854775807L) {
                    this.forceResetWorkaroundTimeMs = SystemClock.elapsedRealtime();
                }
                return this.lastRawPlaybackHeadPosition;
            }
            this.forceResetWorkaroundTimeMs = -9223372036854775807L;
        }
        if (this.lastRawPlaybackHeadPosition > playbackHeadPosition) {
            this.mRawPlaybackHeadWrapCount++;
        }
        this.lastRawPlaybackHeadPosition = playbackHeadPosition;
        return playbackHeadPosition + (this.mRawPlaybackHeadWrapCount << 32);
    }

    private long getPlaybackPositionMs() {
        return (getPlaybackHeadPosition() * 1000) / ((long) this.mSampleRate);
    }

    private long getWrittenDurationMs() {
        return ((this.mWrittenPcmBytes / ((long) getPcmFrameSize(this.mAudioFormat, this.mChannels))) * 1000) / ((long) this.mSampleRate);
    }

    private int initAudioTrack() {
        int bufferSizeInFrames;
        if (this.mEnableAudioTrackPool) {
            AudioTrack reuseAudioTrack = this.mAudioTrackPool.getReuseAudioTrack(this.mStreamType, this.mSampleRate, this.mChannelsLayout, this.mAudioFormat, this.mTrackBufferSize, this.mSessionId, this.mContentType);
            if (reuseAudioTrack != null) {
                this.mAudioTrack = reuseAudioTrack;
            }
            AVLogger.Debug(TAG, this, "AudioTrackPool log: initAudioTrack, try get reuse AudioTrack: " + this.mAudioTrack);
        }
        if (this.mAudioTrack == null) {
            try {
                this.mAudioTrack = createAudioTrack();
                if (this.mEnableAudioTrackPool) {
                    AVLogger.Debug(TAG, this, "AudioTrackPool log: create new AudioTrack:" + this.mAudioTrack);
                }
            } catch (Throwable th) {
                AVLogger.Error(TAG, this, "create audio track failed ,detail = " + th);
                return -1;
            }
        }
        if (this.mCalibrationType > 1 && (bufferSizeInFrames = this.mAudioTrack.getBufferSizeInFrames() * this.mOutputPcmFrameSize) != this.mTrackBufferSize) {
            AVLogger.Error(TAG, this, "trackBufferSize error, mTrackBufferSize:" + this.mTrackBufferSize + ", actualBufferSize:" + bufferSizeInFrames);
        }
        if (this.mAudioTrack.getState() == 1) {
            return 0;
        }
        try {
            this.mAudioTrack.release();
        } catch (Throwable unused) {
        }
        this.mAudioTrack = null;
        AVLogger.Error(TAG, this, "create audiotrack but failed to initialize");
        return -3;
    }

    private boolean needsReset() {
        return this.forceResetWorkaroundTimeMs != -9223372036854775807L && this.mWrittenPcmBytes > 0 && SystemClock.elapsedRealtime() - this.forceResetWorkaroundTimeMs >= FORCE_RESET_WORKAROUND_TIMEOUT_MS;
    }

    private int reconfigure() {
        AudioManager audioManager = (AudioManager) this.mPlayer.getContext().getSystemService("audio");
        this.mAudioManager = audioManager;
        if (audioManager != null) {
            this.mMaxVolume = audioManager.getStreamMaxVolume(this.mStreamType);
        }
        int audioTrackChannelConfig = getAudioTrackChannelConfig(this.mChannels);
        this.mChannelsLayout = audioTrackChannelConfig;
        if (audioTrackChannelConfig == 0) {
            Locale locale = Locale.US;
            AVLogger.Debug(TAG, this, "not supoort channel:" + this.mChannels);
            return -1;
        }
        int i7 = this.mSampleBytes;
        if (i7 == 1) {
            this.mAudioFormat = 3;
        } else {
            if (i7 != 2) {
                Locale locale2 = Locale.US;
                AVLogger.Debug(TAG, this, "not supoort format:" + i7);
                return ERROR_FORMAT_ILLEGAL;
            }
            this.mAudioFormat = 2;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(this.mSampleRate, audioTrackChannelConfig, this.mAudioFormat);
        if (minBufferSize <= 0) {
            AVLogger.Error(TAG, this, "getMinBufferSize failed, trace: sampleRate = " + this.mSampleRate + ", mChannelsLayout = " + this.mChannelsLayout + ", mAudioFormat = " + this.mAudioFormat);
            return minBufferSize;
        }
        this.mTrackBufferSize = minBufferSize;
        int i9 = this.mCalibrationType > 1 ? this.mBlockSize : minBufferSize;
        boolean z3 = this.mUseDirectBuffer;
        if (!z3 || Util.SDK_INT < 21) {
            try {
                this.mMinBytes = new byte[i9];
            } catch (OutOfMemoryError unused) {
                AVLogger.Error(TAG, this, "out of memory error when new audio buffer for audiotrack");
                return ERROR_NULL_BUFFER;
            }
        }
        if (z3 && this.mPCMFrameBuffer == null) {
            try {
                this.mPCMFrameBuffer = ByteBuffer.allocateDirect(i9);
            } catch (Exception unused2) {
                AVLogger.Error(TAG, this, "out of memory error when new audio buffer for audiotrack");
                return ERROR_NULL_BUFFER;
            }
        }
        int pcmFrameSize = getPcmFrameSize(this.mAudioFormat, this.mChannels);
        this.mOutputPcmFrameSize = pcmFrameSize;
        this.mBufferSizeMs = ((this.mTrackBufferSize / pcmFrameSize) * 1000) / this.mSampleRate;
        Locale locale3 = Locale.US;
        AVLogger.Debug(TAG, this, "mNativeObject:" + this.mNativeObject + ",mBlockSize:" + this.mBlockSize + ",mSampleRate:" + this.mSampleRate + ",mChannels:" + this.mChannelsLayout + ",mSampBit:" + this.mSampleBytes + ",minBufSize:" + minBufferSize + ",mFrameSamples:" + this.mFrameSamples + ",format:" + this.mAudioFormat);
        this.mRawPlaybackHeadWrapCount = 0L;
        this.mBufferSizeError = false;
        return initAudioTrack();
    }

    private int reset() {
        this.mWrittenPcmBytes = 0L;
        this.mLatencyMs = 0;
        this.forceResetWorkaroundTimeMs = -9223372036854775807L;
        this.mLastGetLatencyMs = 0L;
        this.lastRawPlaybackHeadPosition = 0L;
        this.mLeftVolume = -1.0f;
        if (this.mEnableAudioTrackPool) {
            AVLogger.Debug(TAG, this, "AudioTrackPool log: reset try pushback AudioTrack: " + this.mAudioTrack);
            this.mAudioTrack.stop();
            this.mAudioTrackPool.pushAudioTrackBack(this.mAudioTrack, this.mForceReleaseAudioTrackByPool, this.mStreamType, this.mSampleRate, this.mChannelsLayout, this.mAudioFormat, this.mTrackBufferSize, this.mSessionId, this.mContentType);
            this.mAudioTrack = null;
        } else {
            AudioTrack audioTrack = this.mAudioTrack;
            this.mAudioTrack = null;
            try {
                audioTrack.flush();
                audioTrack.release();
            } catch (Exception unused) {
            }
        }
        return reconfigure();
    }

    @CalledByNative
    public void close() {
        if (this.mEnableAudioTrackPool) {
            this.mAudioTrackPool.pushAudioTrackBack(this.mAudioTrack, this.mForceReleaseAudioTrackByPool, this.mStreamType, this.mSampleRate, this.mChannelsLayout, this.mAudioFormat, this.mTrackBufferSize, this.mSessionId, this.mContentType);
            this.mAudioTrack = null;
        }
        final AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack != null) {
            this.mAudioTrack = null;
            try {
                AVThreadPool.addTask(new Runnable() { // from class: com.ss.ttm.player.AJVoice.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AVLogger.Debug(AJVoice.TAG, this, "start release task");
                        AJVoice.this.releaseTrack(audioTrack);
                    }
                });
            } catch (Throwable th) {
                AVLogger.Warn(TAG, this, "create close thread fail = " + th);
                releaseTrack(audioTrack);
            }
        }
        AVLogger.InfoTrackLife(TAG, this, "JAJVoice#$");
    }

    @CalledByNative
    public void flush() {
        try {
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            if (audioTrackPositionTracker != null) {
                audioTrackPositionTracker.reset();
            }
            this.mStartMediaTimeMs = -1;
            if (this.mCalibrationType >= 1) {
                this.lastRawPlaybackHeadPosition = 0L;
                this.mRawPlaybackHeadWrapCount = 0L;
            }
            this.mAudioTrack.flush();
            if (this.mWrittenPcmBytes > 0) {
                this.mWrittenPcmBytes = 0L;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @CalledByNative
    public int getAvailableBufferSize() {
        int playbackHeadPositionV2 = (int) (this.mWrittenPcmBytes - (getPlaybackHeadPositionV2() * ((long) this.mOutputPcmFrameSize)));
        if (this.mCalibrationType <= 1) {
            return this.mTrackBufferSize - playbackHeadPositionV2;
        }
        int bufferSizeInFrames = this.mAudioTrack.getBufferSizeInFrames() * this.mOutputPcmFrameSize;
        if (bufferSizeInFrames != this.mTrackBufferSize && !this.mBufferSizeError) {
            AVLogger.Error(TAG, this, "trackBufferSize error, mTrackBufferSize:" + this.mTrackBufferSize + ", actualBufferSize:" + bufferSizeInFrames);
            this.mBufferSizeError = true;
        }
        return bufferSizeInFrames - playbackHeadPositionV2;
    }

    @CalledByNative
    public int getCurrentPositionMs() {
        AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
        if (audioTrackPositionTracker != null) {
            return this.mStartMediaTimeMs + ((int) (audioTrackPositionTracker.getCurrentPositionUs(false) / 1000));
        }
        return 0;
    }

    @CalledByNative
    public int getEOSDelayMs() {
        return (int) ((getWrittenDurationMs() - getPlaybackPositionMs()) + (getLatency() > 0 ? this.mLatencyMs - this.mBufferSizeMs : 0L));
    }

    @CalledByNative
    public int getLatency() {
        if (this.mCalibrationType == 0) {
            getPlaybackHeadPosition();
        }
        if (this.getLatencyMethod != null) {
            long jNanoTime = System.nanoTime() / 1000000;
            if (jNanoTime - this.mLastGetLatencyMs > 500) {
                try {
                    int iIntValue = ((Integer) this.getLatencyMethod.invoke(this.mAudioTrack, null)).intValue();
                    this.mLatencyMs = iIntValue;
                    int iMax = Math.max(iIntValue, 0);
                    this.mLatencyMs = iMax;
                    if (iMax > 5000) {
                        AVLogger.Warn(TAG, this, "Ignoring impossibly large audio latency: " + this.mLatencyMs);
                        this.mLatencyMs = 0;
                    }
                } catch (Exception unused) {
                    this.getLatencyMethod = null;
                }
                this.mLastGetLatencyMs = jNanoTime;
            }
        }
        return this.mLatencyMs;
    }

    @CalledByNative
    public int getMaxVolume() {
        AVLogger.d("ttmn", "getMaxVolume:" + this.mMaxVolume);
        return this.mMaxVolume;
    }

    @CalledByNative
    public ByteBuffer getPCMFrameBuffer() {
        return this.mPCMFrameBuffer;
    }

    @CalledByNative
    public int getSessionId() {
        AudioTrack audioTrack;
        int i7 = this.mSessionId;
        return (i7 != -1 || (audioTrack = this.mAudioTrack) == null) ? i7 : audioTrack.getAudioSessionId();
    }

    @CalledByNative
    public int getTrackBufferSize() {
        return this.mCalibrationType > 1 ? this.mAudioTrack.getBufferSizeInFrames() * this.mOutputPcmFrameSize : this.mTrackBufferSize;
    }

    @CalledByNative
    public int getUnderRunCount() {
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack != null) {
            return audioTrack.getUnderrunCount();
        }
        return -1;
    }

    @CalledByNative
    public float getVolume() {
        int streamMaxVolume;
        AudioManager audioManager;
        int streamVolume = 0;
        if (this.mPlayer == null || this.mLeftVolume != -1.0f || (audioManager = this.mAudioManager) == null) {
            streamMaxVolume = 0;
        } else {
            try {
                streamMaxVolume = audioManager.getStreamMaxVolume(this.mStreamType);
                try {
                    streamVolume = this.mAudioManager.getStreamVolume(this.mStreamType);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                streamMaxVolume = 0;
            }
        }
        if (streamVolume >= 0) {
            return streamVolume;
        }
        if (streamMaxVolume > 0) {
            return streamMaxVolume / 4;
        }
        return 10.0f;
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public void onMarkerReached(AudioTrack audioTrack) {
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public void onPeriodicNotification(AudioTrack audioTrack) {
    }

    @CalledByNative
    public int open(long j, TTPlayer tTPlayer) {
        if (this.mEnableAudioTrackPool) {
            this.mAudioTrackPool = AudioTrackPool.getInstance();
        }
        this.mNativeObject = j;
        Locale locale = Locale.US;
        AVLogger.Debug(TAG, this, "native object:" + j);
        this.mPlayer = tTPlayer;
        int iReconfigure = reconfigure();
        if (iReconfigure == 0) {
            float f5 = this.mLeftVolume;
            if (f5 != -1.0f) {
                setVolume(f5, f5);
            }
            try {
                this.getLatencyMethod = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        return iReconfigure;
    }

    @CalledByNative
    public void pause() {
        try {
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            if (audioTrackPositionTracker != null) {
                audioTrackPositionTracker.pause();
            }
            this.mAudioTrack.pause();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void releaseTrack(AudioTrack audioTrack) {
        if (audioTrack == null) {
            return;
        }
        try {
            if (mNeedReleaseWorkAround) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.mStartTime;
                if (jElapsedRealtime <= RELEASE_WORKAROUND_TIME_MS) {
                    Thread.sleep(RELEASE_WORKAROUND_TIME_MS - jElapsedRealtime);
                }
            }
        } catch (Exception unused) {
        }
        try {
            audioTrack.release();
        } catch (Exception e2) {
            AVLogger.Warn(TAG, this, "release in invalid state = " + e2);
        }
    }

    @CalledByNative
    public void resume() {
        try {
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            if (audioTrackPositionTracker != null) {
                AudioTrack audioTrack = this.mAudioTrack;
                int i7 = this.mAudioFormat;
                audioTrackPositionTracker.setAudioTrack(audioTrack, i7, getPcmFrameSize(i7, this.mChannels), this.mTrackBufferSize);
                this.audioTrackPositionTracker.start();
            }
            this.mAudioTrack.play();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @CalledByNative
    public void setAudioTrackSmoothClock(int i7) {
        if (Util.SDK_INT >= 21) {
            this.mEnableAudioTrackSmoothClock = i7;
            if (i7 > 0) {
                this.audioTrackPositionTracker = new AudioTrackPositionTracker(null);
                this.mReleasingConditionVariable = new ConditionVariable(true);
            }
        }
    }

    @CalledByNative
    public void setCalibrationType(int i7) {
        AVLogger.Debug(TAG, this, "type: " + i7);
        this.mCalibrationType = i7;
    }

    @CalledByNative
    public void setContentType(int i7) {
        AVLogger.Debug(TAG, this, "setContentType contentType=" + i7);
        this.mContentType = i7;
        if (this.mPlayer != null && reset() == 0) {
            start();
        }
    }

    @CalledByNative
    public void setEnableAudioTrackPool(boolean z3) {
        AVLogger.Debug(TAG, this, "enableAudioTrackPool: " + z3);
        this.mEnableAudioTrackPool = z3;
    }

    @CalledByNative
    public void setSampleInfo(int i7, int i9, int i10, int i11, int i12, int i13) {
        this.mSampleRate = i9;
        this.mChannels = i10;
        this.mBlockSize = i11;
        this.mSampleBytes = i13;
        this.mSampleFormat = i7;
        this.mFrameSamples = i12;
        AVLogger.Debug(TAG, this, "mBlockSize:" + this.mBlockSize);
    }

    @CalledByNative
    public void setSessionId(int i7) {
        AVLogger.Debug(TAG, this, "setSessionId : " + i7);
        this.mSessionId = i7;
        if (this.mPlayer != null && reset() == 0) {
            start();
        }
    }

    @CalledByNative
    public void setStreamType(int i7) {
        AVLogger.Debug(TAG, this, "set Stream type : " + i7);
        this.mStreamType = i7;
        if (this.mPlayer != null && reset() == 0) {
            start();
        }
    }

    @CalledByNative
    public void setTrackVolume(float f5, float f10) {
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack != null) {
            this.mForceReleaseAudioTrackByPool = true;
            if (SDK_INT < 21) {
                audioTrack.setStereoVolume(f5, f10);
            } else {
                audioTrack.setVolume(f5);
            }
        }
    }

    @CalledByNative
    public void setUseDirectBuffer(boolean z3) {
        AVLogger.Debug(TAG, this, "useDirectBuffer: " + z3);
        this.mUseDirectBuffer = z3;
    }

    @CalledByNative
    public void setVolume(float f5, float f10) {
        AudioTrack audioTrack;
        try {
            int i7 = this.mMaxVolume;
            if (i7 < f5) {
                f5 = i7;
            }
            if (f10 != -1048575.0f || (audioTrack = this.mAudioTrack) == null) {
                AudioManager audioManager = this.mAudioManager;
                if (audioManager != null) {
                    audioManager.setStreamVolume(this.mStreamType, (int) f5, 0);
                }
            } else {
                this.mForceReleaseAudioTrackByPool = true;
                audioTrack.setStereoVolume(f5, f10);
            }
            this.mLeftVolume = f5;
        } catch (Exception unused) {
        }
    }

    @CalledByNative
    public int start() {
        AVLogger.Debug(TAG, this, "start--->");
        if (this.mAudioTrack == null) {
            AVLogger.Error(TAG, this, "audiotrack start before created");
            return -2;
        }
        this.mStoped = false;
        try {
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            if (audioTrackPositionTracker != null) {
                AudioTrack audioTrack = this.mAudioTrack;
                int i7 = this.mAudioFormat;
                audioTrackPositionTracker.setAudioTrack(audioTrack, i7, getPcmFrameSize(i7, this.mChannels), this.mTrackBufferSize);
            }
            this.mAudioTrack.play();
            this.mSerial = -1;
            AVLogger.Debug(TAG, this, "end---->");
            if (mNeedReleaseWorkAround) {
                this.mStartTime = SystemClock.elapsedRealtime();
            }
            return 0;
        } catch (Throwable th) {
            AVLogger.Error(TAG, this, "audioTrack start failed = " + th);
            return -3;
        }
    }

    @CalledByNative
    public void stop() {
        AVLogger.Debug(TAG, this, "stop");
        if (this.mStoped) {
            return;
        }
        this.mStoped = true;
        try {
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            if (audioTrackPositionTracker != null) {
                audioTrackPositionTracker.pause();
            }
            if (this.mEnableAudioTrackPool) {
                this.mAudioTrack.stop();
            } else {
                this.mAudioTrack.pause();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        AVLogger.Debug(TAG, this, "stop");
    }

    @CalledByNative
    public int write(byte[] bArr, int i7, int i9, int i10) {
        if (bArr == null || bArr.length == 0) {
            AVLogger.Error(TAG, this, "buffer is nullpoint");
            return ERROR_NULL_BUFFER;
        }
        int iStart = 0;
        if (this.mStoped) {
            return 0;
        }
        if (this.mSerial != i10) {
            this.mSerial = i10;
            if (this.mWrittenPcmBytes > 0) {
                this.mAudioTrack.flush();
            }
        }
        try {
            int iWrite = this.mAudioTrack.write(bArr, i7, i9);
            if (iWrite < 0) {
                AVLogger.Error(TAG, this, a.e(iWrite, i9, "write failed : ret: ", ", size = "));
                return iWrite;
            }
            this.mWrittenPcmBytes += (long) iWrite;
            if (needsReset() && reset() == 0) {
                iStart = start();
            }
            return iStart == 0 ? iWrite : iStart;
        } catch (Exception e2) {
            AVLogger.Debug(TAG, this, "write fail = " + e2);
            e2.printStackTrace();
            return -1;
        }
    }

    @CalledByNative
    public int write(byte[] bArr, int i7, int i9, int i10, long j) {
        if (bArr == null || bArr.length == 0) {
            AVLogger.Error(TAG, this, "buffer is nullpoint");
            return ERROR_NULL_BUFFER;
        }
        int iStart = 0;
        if (this.mStoped) {
            return 0;
        }
        if (this.mSerial != i10) {
            this.mSerial = i10;
            AudioTrackPositionTracker audioTrackPositionTracker = this.audioTrackPositionTracker;
            if (audioTrackPositionTracker == null || this.mReleasingConditionVariable == null) {
                if (this.mWrittenPcmBytes > 0) {
                    this.mAudioTrack.flush();
                }
            } else if (this.mWrittenPcmBytes > 0) {
                if (audioTrackPositionTracker.isPlaying()) {
                    this.mAudioTrack.pause();
                }
                this.audioTrackPositionTracker.reset();
                this.mStartMediaTimeMs = -1;
                this.mReleasingConditionVariable.close();
                this.mWrittenPcmBytes = 0L;
                final AudioTrack audioTrack = this.mAudioTrack;
                this.mAudioTrack = null;
                AVThreadPool.addTask(new Runnable() { // from class: com.ss.ttm.player.AJVoice.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            AVLogger.Debug(AJVoice.TAG, this, "release old track");
                            audioTrack.flush();
                            audioTrack.release();
                            AVLogger.Debug(AJVoice.TAG, this, "release old track done");
                        } finally {
                            if (AJVoice.this.mReleasingConditionVariable != null) {
                                AJVoice.this.mReleasingConditionVariable.open();
                            }
                        }
                    }
                });
                this.mReleasingConditionVariable.block();
                reconfigure();
                start();
                this.mSerial = i10;
            }
        }
        int i11 = this.mStartMediaTimeMs;
        if (i11 == -1) {
            this.mStartMediaTimeMs = (int) Math.max(0L, j);
        } else {
            long writtenDurationMs = ((long) i11) + getWrittenDurationMs();
            if (Math.abs(writtenDurationMs - j) > FORCE_RESET_WORKAROUND_TIMEOUT_MS) {
                AVLogger.Error(TAG, this, a.g(j, "]", AbstractC3879d.r(writtenDurationMs, "Discontinuity detected [expected ", ", got ")));
                this.mStartMediaTimeMs = (int) (((long) this.mStartMediaTimeMs) + (j - writtenDurationMs));
            }
        }
        try {
            int iWrite = this.mAudioTrack.write(bArr, i7, i9);
            if (iWrite < 0) {
                AVLogger.Error(TAG, this, a.e(iWrite, i9, "write failed : ret: ", ", size = "));
                return iWrite;
            }
            this.mWrittenPcmBytes += (long) iWrite;
            if (needsReset() && reset() == 0) {
                iStart = start();
                this.mSerial = i10;
            }
            return iStart == 0 ? iWrite : iStart;
        } catch (Exception e2) {
            AVLogger.Debug(TAG, this, "write fail = " + e2);
            e2.printStackTrace();
            return -1;
        }
    }

    @SuppressLint({"NewApi"})
    public int write(ByteBuffer byteBuffer, int i7) {
        if (byteBuffer == null) {
            AVLogger.Error(TAG, this, "buffer is nullpoint");
            return -1;
        }
        if (this.mAudioTrack.write(byteBuffer, 0, byteBuffer.capacity()) != byteBuffer.capacity()) {
            return -1;
        }
        byteBuffer.flip();
        return 0;
    }

    @CalledByNative
    public int write(int i7, int i9, int i10) {
        int iWrite;
        int iStart = 0;
        if (this.mStoped) {
            return 0;
        }
        if (this.mSerial != i10) {
            this.mSerial = i10;
            if (this.mWrittenPcmBytes > 0) {
                this.mAudioTrack.flush();
            }
        }
        try {
            if (Util.SDK_INT >= 21) {
                iWrite = this.mAudioTrack.write(this.mPCMFrameBuffer, i9, 0);
            } else {
                this.mPCMFrameBuffer.get(this.mMinBytes, i7, i9);
                iWrite = this.mAudioTrack.write(this.mMinBytes, 0, i9);
            }
            if (iWrite < 0) {
                AVLogger.Error(TAG, this, a.e(iWrite, i9, "write failed : ret: ", ", size = "));
                return iWrite;
            }
            this.mWrittenPcmBytes += (long) iWrite;
            if (needsReset() && reset() == 0) {
                iStart = start();
            }
            this.mPCMFrameBuffer.clear();
            return iStart == 0 ? iWrite : iStart;
        } catch (Exception e2) {
            AVLogger.Debug(TAG, this, "write fail = " + e2);
            e2.printStackTrace();
            return -1;
        }
    }
}
