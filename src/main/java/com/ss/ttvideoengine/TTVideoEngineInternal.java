package com.ss.ttvideoengine;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttm.player.TTPlayerConfiger;
import com.ss.ttvideoengine.configcenter.IEngineConfig;
import com.ss.ttvideoengine.configcenter.PlayerConfigExecutor;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.IPlayDurationManager;
import com.ss.ttvideoengine.utils.TTVideoEngineInternalHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineInternalLog;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TTVideoEngineInternal implements ITTVideoEngineInternal, ITTVideoEngineEventSource {
    protected static final int MAX_ERROR_COUNT = 3;
    private static final String TAG = "TTVideoEngine";
    private static int sIsColdStart = 1;
    protected int mAllowAllExtensions;
    protected int mConfigCenterVersion;
    protected Context mContext;
    protected int mEnableMasterM3u8Optimize;
    protected int mEnablePlaySpeedExtend;
    protected IEngineConfig mEngineConfig;
    protected String mInitialURL;
    protected boolean mIsMute;
    protected boolean mLooping;
    protected MediaPlayer mMediaPlayer;
    protected MyMediaPlayerListener mMediaPlayerListener;
    protected IPlayDurationManager mPlayDuration;
    protected PlaybackParams mPlaybackParams;
    protected PlayerConfigExecutor mPlayerConfigExecutor;
    protected int mPlayerType;
    protected SeekCompletionListener mSeekCompletionListener;
    protected Surface mSurface;
    protected SurfaceHolder mSurfaceHolder;
    protected String mTag = "";
    protected String mSubTag = "";
    protected HashMap<Integer, Integer> mConfigParams = null;
    protected int mSurfaceHolderByKernel = 0;
    protected int mState = 0;
    protected int mPlaybackState = 0;
    protected int mLoadState = 0;
    protected int mExtVoiceFormat = -1;
    protected int mBufferingType = -1;
    private String mSourceTypeStr = "";
    protected boolean mIsDirectURL = false;
    protected String mDirectURL = "";
    protected String mDirectUrlSrc = "";
    protected String[] mOriginalUrls = null;
    protected boolean mIsLocal = false;
    protected String mLocalURL = "";
    protected int mConfigParamsOption = 1;
    protected int mForbidOSPlayer = 0;
    protected int mFallbackExoFirst = -1;
    protected int mPlayerDegradeMode = 0;
    protected int mDisableThreadPoolUsing = 0;
    protected int mIsColdStart = 0;
    protected boolean mShouldPlay = false;
    protected boolean mShouldStop = false;
    protected boolean mUserStopped = false;
    protected boolean mPausedBeforePrepared = false;
    protected boolean mStarted = false;
    protected boolean mPrepared = false;
    protected boolean mReleased = false;
    protected boolean mHasComplete = false;
    protected boolean mErrorEnd = false;
    protected boolean mEngineHasUsed = false;
    protected long mPlayTime = 0;
    protected boolean mRetrying = false;
    protected boolean mRetryingNotHandleError = false;
    protected int mAccumulatedErrorCount = 0;
    protected boolean mIsPlayComplete = false;
    protected boolean mHasFirstFrameShown = false;
    protected boolean mTexNotifyFirstFrame = false;
    protected boolean mFirstGetWidthHeight = true;
    protected boolean mSeeking = false;
    protected long mSeekingStartTime = 0;
    protected int mLastPlaybackTime = 0;
    protected float mLeftVolume = -1.0f;
    protected float mRightVolume = -1.0f;
    protected int mDuration = 0;
    protected int mCurPlayBackTime = 0;
    protected int mLoadedProgress = 0;
    protected int mWidth = 0;
    protected int mHeight = 0;
    protected int mCodecId = 0;
    protected int mAsyncInitEnable = 0;
    protected int mSetTrackVolume = 0;
    protected boolean mIsStartPlayAutomatically = true;
    protected int mCleanWhenStop = 0;
    protected int mMaxAccumulatedCountSetByUser = 30;
    protected int mRadioModeEnable = 0;
    protected long mLastSwitchRadioModeTime = 0;
    protected int mHardwareDecodeEnablePlayer2 = 0;
    protected int mDisableResetSystemVolume = 0;
    protected int mVideoCodecType = -1;
    protected int mAudioCodecType = -1;
    protected int mVideoCodecID = -1;
    protected int mAudioCodecID = -1;
    protected String mExoLoadControlParameters = null;
    protected int mExoRenderReadyMs = -1;
    protected int mExoConsecutiveFailNum = -1;
    protected int mExoCodecReusable = 0;
    protected int mExoCodecAsyncInitEnable = 0;
    protected int mExoAllowMediaCodecHelper = 0;
    protected boolean mExoEnableNativeMdl = false;
    protected int mErrorCount = 0;
    protected Error mError = null;
    protected String mPlayLoadConfig = "";
    protected String mPlayRangeConfig = "";
    protected String mPlayBufferConfig = "";

    public static class MyMediaPlayerListener implements MediaPlayer.OnPreparedListener, MediaPlayer.OnInfoListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener, MediaPlayer.onSARChangedListener {
        private final WeakReference<TTVideoEngineInternal> mVideoEngineInternalRef;

        public MyMediaPlayerListener(TTVideoEngineInternal tTVideoEngineInternal) {
            this.mVideoEngineInternalRef = new WeakReference<>(tTVideoEngineInternal);
        }

        @Override // com.ss.ttm.player.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i7) {
            TTVideoEngineInternal tTVideoEngineInternal = this.mVideoEngineInternalRef.get();
            if (tTVideoEngineInternal == null) {
                return;
            }
            tTVideoEngineInternal.onMediaPlayerBufferingUpdate(mediaPlayer, i7);
        }

        @Override // com.ss.ttm.player.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            TTVideoEngineInternal tTVideoEngineInternal = this.mVideoEngineInternalRef.get();
            if (tTVideoEngineInternal == null) {
                return;
            }
            tTVideoEngineInternal.onMediaPlayerCompletion(mediaPlayer);
        }

        @Override // com.ss.ttm.player.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i7, int i9) {
            TTVideoEngineInternal tTVideoEngineInternal = this.mVideoEngineInternalRef.get();
            if (tTVideoEngineInternal == null) {
                return false;
            }
            return tTVideoEngineInternal.onMediaPlayerError(mediaPlayer, i7, i9);
        }

        @Override // com.ss.ttm.player.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i7, int i9) {
            TTVideoEngineInternal tTVideoEngineInternal = this.mVideoEngineInternalRef.get();
            if (tTVideoEngineInternal == null) {
                return false;
            }
            return tTVideoEngineInternal.onMediaPlayerInfo(mediaPlayer, i7, i9);
        }

        @Override // com.ss.ttm.player.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            TTVideoEngineInternal tTVideoEngineInternal = this.mVideoEngineInternalRef.get();
            if (tTVideoEngineInternal == null) {
                return;
            }
            tTVideoEngineInternal.onMediaPlayerPrepared(mediaPlayer);
        }

        @Override // com.ss.ttm.player.MediaPlayer.onSARChangedListener
        public void onSARChanged(MediaPlayer mediaPlayer, int i7, int i9) {
            TTVideoEngineInternal tTVideoEngineInternal = this.mVideoEngineInternalRef.get();
            if (tTVideoEngineInternal == null) {
                return;
            }
            tTVideoEngineInternal.onMediaPlayerSARChanged(mediaPlayer, i7, i9);
        }

        @Override // com.ss.ttm.player.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            TTVideoEngineInternal tTVideoEngineInternal = this.mVideoEngineInternalRef.get();
            if (tTVideoEngineInternal == null) {
                return;
            }
            tTVideoEngineInternal.onMediaPlayerSeekComplete(mediaPlayer, true);
        }

        @Override // com.ss.ttm.player.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i7, int i9) {
            TTVideoEngineInternal tTVideoEngineInternal = this.mVideoEngineInternalRef.get();
            if (tTVideoEngineInternal == null) {
                return;
            }
            tTVideoEngineInternal.onMediaPlayerVideoSizeChanged(mediaPlayer, i7, i9);
        }
    }

    public static String logcatTag(TTVideoEngineInternal tTVideoEngineInternal) {
        return tTVideoEngineInternal == null ? TAG : tTVideoEngineInternal.logcatTag();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setIntOption2(int i7, int i9) {
        if (i7 == 3) {
            this.mForbidOSPlayer = i9;
            TTPlayerConfiger.setValue(11, i9);
        }
        if (i7 == 100) {
            boolean z3 = i9 != 0 ? 1 : 0;
            this.mIsStartPlayAutomatically = z3;
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, 1 ^ z3);
                return;
            }
            return;
        }
        if (i7 == 117) {
            TTPlayerConfiger.setValue(4, i9);
            return;
        }
        if (i7 == 480) {
            this.mRadioModeEnable = i9;
            this.mLastSwitchRadioModeTime = System.currentTimeMillis();
            MediaPlayer mediaPlayer2 = this.mMediaPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_RADIO_MODE, i9);
                return;
            }
            return;
        }
        switch (i7) {
            case 5001:
                this.mExoRenderReadyMs = i9;
                MediaPlayer mediaPlayer3 = this.mMediaPlayer;
                if (mediaPlayer3 != null && mediaPlayer3.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(5001, i9);
                    break;
                }
                break;
            case 5002:
                this.mExoConsecutiveFailNum = i9;
                MediaPlayer mediaPlayer4 = this.mMediaPlayer;
                if (mediaPlayer4 != null && mediaPlayer4.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(5002, i9);
                    break;
                }
                break;
            case 5003:
                this.mExoCodecReusable = i9;
                MediaPlayer mediaPlayer5 = this.mMediaPlayer;
                if (mediaPlayer5 != null && mediaPlayer5.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(5003, i9);
                    break;
                }
                break;
            case ITTVideoEngineInternal.PLAYER_OPTION_EXO_CODEC_ASYNC_INIT_ENABLE /* 5004 */:
                this.mExoCodecAsyncInitEnable = i9;
                MediaPlayer mediaPlayer6 = this.mMediaPlayer;
                if (mediaPlayer6 != null && mediaPlayer6.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(ITTVideoEngineInternal.PLAYER_OPTION_EXO_CODEC_ASYNC_INIT_ENABLE, i9);
                    break;
                }
                break;
            case ITTVideoEngineInternal.PLAYER_OPTION_EXO_ALLOW_MEDIACODECHELPER /* 5005 */:
                this.mExoAllowMediaCodecHelper = i9;
                MediaPlayer mediaPlayer7 = this.mMediaPlayer;
                if (mediaPlayer7 != null && mediaPlayer7.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(ITTVideoEngineInternal.PLAYER_OPTION_EXO_ALLOW_MEDIACODECHELPER, i9);
                    break;
                }
                break;
            default:
                this.mPlayerConfigExecutor.execute(this.mEngineConfig.setIntOption(i7, i9));
                break;
        }
    }

    public static int transMediaPlayerType(MediaPlayer mediaPlayer) {
        if (mediaPlayer == null) {
            return 0;
        }
        int playerType = mediaPlayer.getPlayerType();
        if (playerType == 0) {
            return 2;
        }
        if (playerType == 2) {
            return 1;
        }
        int i7 = 3;
        if (playerType != 3) {
            i7 = 4;
            if (playerType != 4) {
                i7 = 5;
                if (playerType != 5) {
                    return 0;
                }
            }
        }
        return i7;
    }

    public abstract MediaPlayer createMediaPlayer();

    @Override // com.ss.ttvideoengine.log.EventSource
    public Object get(String str) {
        str.getClass();
        switch (str) {
            case "chiphardware":
                try {
                    return Build.HARDWARE;
                } catch (Exception e2) {
                    TTVideoEngineInternalLog.d(e2);
                    return "";
                }
            case "render_type":
                MediaPlayer mediaPlayer = this.mMediaPlayer;
                if (mediaPlayer == null) {
                    return null;
                }
                int intOption = mediaPlayer.getIntOption(139, -1);
                if (intOption == 0) {
                    return "opengl";
                }
                if (intOption != 1) {
                    return null;
                }
                return "nativewindow";
            case "async_codec_id":
                return Integer.valueOf(this.mCodecId);
            case "async_init":
                return Integer.valueOf(this.mAsyncInitEnable);
            case "video_codec_nameid":
                MediaPlayer mediaPlayer2 = this.mMediaPlayer;
                if (mediaPlayer2 == null) {
                    return 0;
                }
                if (this.mVideoCodecType < 0) {
                    this.mVideoCodecType = mediaPlayer2.getIntOption(157, -1);
                }
                return Integer.valueOf(this.mVideoCodecType);
            case "height":
                return Integer.valueOf(this.mHeight);
            case "audio_codec_nameid":
                MediaPlayer mediaPlayer3 = this.mMediaPlayer;
                if (mediaPlayer3 == null) {
                    return 0;
                }
                if (this.mAudioCodecType < 0) {
                    this.mAudioCodecType = mediaPlayer3.getIntOption(158, -1);
                }
                return Integer.valueOf(this.mAudioCodecType);
            case "subtag":
                return this.mSubTag;
            case "volume":
                return Float.valueOf(getVolume());
            case "cold_start":
                return Integer.valueOf(this.mIsColdStart);
            case "source_type":
                return this.mSourceTypeStr;
            case "radio_mode":
                return Integer.valueOf(this.mRadioModeEnable);
            case "cp":
                return Integer.valueOf(this.mExoAllowMediaCodecHelper);
            case "hw":
                MediaPlayer mediaPlayer4 = this.mMediaPlayer;
                if (mediaPlayer4 == null) {
                    return 0;
                }
                if (this.mVideoCodecType < 0) {
                    this.mVideoCodecType = mediaPlayer4.getIntOption(157, -1);
                }
                return this.mVideoCodecType != 2 ? 0 : 1;
            case "vd":
                return Integer.valueOf(this.mDuration);
            case "tag":
                return this.mTag;
            case "mute":
                MediaPlayer mediaPlayer5 = this.mMediaPlayer;
                if (mediaPlayer5 != null) {
                    return mediaPlayer5.isMute() ? 1 : 0;
                }
                return -1;
            case "chipboard":
                try {
                    return Build.BOARD;
                } catch (Exception e10) {
                    TTVideoEngineInternalLog.d(e10);
                    return "";
                }
            case "device_id":
                return BaseAppInfo.mDeviceId;
            case "codec":
                MediaPlayer mediaPlayer6 = this.mMediaPlayer;
                if (mediaPlayer6 == null) {
                    return null;
                }
                if (this.mVideoCodecID < 0) {
                    this.mVideoCodecID = mediaPlayer6.getIntOption(141, -1);
                }
                int i7 = this.mVideoCodecID;
                if (i7 == 0) {
                    return "h264";
                }
                if (i7 == 1) {
                    return "h265";
                }
                if (i7 == 33) {
                    return Integer.valueOf(i7);
                }
                return null;
            case "width":
                return Integer.valueOf(this.mWidth);
            case "cur_play_pos":
                return Integer.valueOf(this.mCurPlayBackTime);
            case "engine_state":
                return Integer.valueOf(this.mState);
            case "initial_url":
                return this.mInitialURL;
            case "hw_user":
                return Integer.valueOf(this.mHardwareDecodeEnablePlayer2);
            case "format_type":
                MediaPlayer mediaPlayer7 = this.mMediaPlayer;
                return mediaPlayer7 != null ? mediaPlayer7.getStringOption(516) : "";
            default:
                return null;
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getBufferingType() {
        return this.mBufferingType;
    }

    public float getConfigFloat(int i7, float f5) {
        return this.mConfigCenterVersion > 0 ? this.mEngineConfig.getFloatOption(i7) : f5;
    }

    public int getConfigInt(int i7, int i9) {
        return this.mConfigCenterVersion > 0 ? this.mEngineConfig.getIntOption(i7) : i9;
    }

    public String getConfigString(int i7, String str) {
        return this.mConfigCenterVersion > 0 ? this.mEngineConfig.getStringOption(i7) : str;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getCurrentPlaybackTimeAsync() {
        return getCurrentPlaybackTime();
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getDuration() {
        return this.mDuration;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public float getFloatOption(int i7) {
        return 0.0f;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getIntOption(int i7) {
        int streamMaxVolume;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        try {
            if (i7 == 480) {
                return this.mRadioModeEnable;
            }
            switch (i7) {
                case 43:
                    if (this.mVideoCodecType < 0 && mediaPlayer != null) {
                        this.mVideoCodecType = mediaPlayer.getIntOption(157, -1);
                    }
                    return this.mVideoCodecType;
                case 44:
                    if (this.mAudioCodecType < 0 && mediaPlayer != null) {
                        this.mAudioCodecType = mediaPlayer.getIntOption(158, -1);
                    }
                    return this.mAudioCodecType;
                case 45:
                    if (this.mVideoCodecID < 0 && mediaPlayer != null) {
                        this.mVideoCodecID = mediaPlayer.getIntOption(141, -1);
                    }
                    return this.mVideoCodecID;
                case 46:
                    if (this.mAudioCodecID < 0 && mediaPlayer != null) {
                        this.mAudioCodecID = mediaPlayer.getIntOption(140, -1);
                    }
                    return this.mAudioCodecID;
                case 47:
                    return this.mPlayerType;
                case 48:
                    Context context = this.mContext;
                    if (context == null) {
                        return -1;
                    }
                    AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                    streamMaxVolume = audioManager != null ? audioManager.getStreamMaxVolume(3) : -1;
                    if (streamMaxVolume >= 0) {
                        return streamMaxVolume;
                    }
                    break;
                    break;
                case 49:
                    Context context2 = this.mContext;
                    if (context2 == null) {
                        return -1;
                    }
                    AudioManager audioManager2 = (AudioManager) context2.getSystemService("audio");
                    streamMaxVolume = audioManager2 != null ? audioManager2.getStreamVolume(3) : -1;
                    if (streamMaxVolume >= 0) {
                        return streamMaxVolume;
                    }
                    break;
                    break;
                case 50:
                    return this.mDuration;
                case 51:
                    return this.mLoadedProgress;
                case 52:
                    if (mediaPlayer != null) {
                        return mediaPlayer.getCurrentPosition();
                    }
                    break;
                case 53:
                    IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
                    if (iPlayDurationManager != null) {
                        return iPlayDurationManager.getPlayedDuration();
                    }
                    return -1;
                case 54:
                    return this.mBufferingType;
                case 55:
                    return this.mPlaybackState;
                case 56:
                    return this.mLoadState;
                case 57:
                    return this.mState;
                default:
                    if (this.mConfigCenterVersion > 0) {
                        return this.mEngineConfig.getIntOption(i7);
                    }
                    return -1;
            }
            return 0;
        } catch (Throwable th) {
            TTVideoEngineInternalLog.d(th);
            return -1;
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getLoadState() {
        return this.mLoadState;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getLoadedProgress() {
        return this.mLoadedProgress;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public long getLongOption(int i7) {
        if (this.mConfigCenterVersion > 0) {
            return this.mEngineConfig.getLongOption(i7);
        }
        return -1L;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getPlaybackState() {
        return this.mPlaybackState;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public String getStringOption(int i7) {
        return "";
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public Surface getSurface() {
        return this.mSurface;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getVideoHeight() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getVideoWidth() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public float getVolume() {
        return TTVideoEngineInternalHelper.getVolume(this.mContext);
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public int getWatchedDuration() {
        IPlayDurationManager iPlayDurationManager = this.mPlayDuration;
        if (iPlayDurationManager != null) {
            return iPlayDurationManager.getPlayedDuration();
        }
        return 0;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void initEngine(Context context, int i7) {
        this.mContext = context;
        this.mPlayerType = i7;
        this.mConfigParams = new HashMap<>();
        this.mIsMute = false;
        this.mIsColdStart = sIsColdStart;
        sIsColdStart = 0;
        TTPlayerConfiger.setValue(6, false);
        TTPlayerConfiger.setValue(1, (i7 == 2 || i7 == 5) ? 0 : 1);
        TTPlayerConfiger.setValue(2, i7 == 1);
        TTPlayerConfiger.setValue(26, i7 == 5);
        TTPlayerConfiger.setValue(11, false);
        TTPlayerConfiger.setValue(4, false);
    }

    public boolean isInHousePlayer() {
        return isPlayerType(0) || isPlayerType(1) || isPlayerType(3) || isPlayerType(4);
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public boolean isLooping() {
        return this.mLooping;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public boolean isMute() {
        if (this.mState != 3 || (!this.mShouldPlay && this.mPlaybackState != 2)) {
            return this.mIsMute;
        }
        boolean z3 = this.mIsMute;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        return mediaPlayer != null ? mediaPlayer.isMute() : z3;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public boolean isOSPlayer() {
        return isPlayerType(2);
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public boolean isPlayerType(int i7) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        return (mediaPlayer != null ? transMediaPlayerType(mediaPlayer.getPlayerType()) : this.mPlayerType) == i7;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public boolean isShouldPlay() {
        return this.mShouldPlay;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public boolean isStarted() {
        return this.mStarted;
    }

    public abstract String logcatTag();

    public boolean needReleaseMediaPlayer() {
        return this.mMediaPlayer.getPlayerType() == 0 || this.mMediaPlayer.getPlayerType() == 5 || this.mMediaPlayer.getPlayerType() == 3 || this.mMediaPlayer.getPlayerType() == 4;
    }

    public void notifyBufferEnd(int i7) {
    }

    public void notifyBufferStart(int i7, int i9, int i10) {
    }

    public void notifyBufferingUpdate(int i7) {
    }

    public void notifyCompletion() {
    }

    public void notifyError(Error error) {
    }

    public void notifyInfoIdChanged(int i7) {
    }

    public void notifyLoadStateChanged(int i7) {
    }

    public void notifyPlaybackStateChanged(int i7) {
    }

    public void notifyPrepare() {
    }

    public void notifyPrepared() {
    }

    public void notifyReadyForDisplay() {
    }

    public void notifyRenderStart() {
    }

    public void notifySARChanged(int i7, int i9) {
    }

    public void notifySeekCompletion(boolean z3) {
    }

    public void notifyStreamChanged(int i7) {
    }

    public void notifyVideoSizeChanged(int i7, int i9) {
    }

    public void onMediaPlayerBufferingUpdate(MediaPlayer mediaPlayer, int i7) {
    }

    public void onMediaPlayerCompletion(MediaPlayer mediaPlayer) {
    }

    public boolean onMediaPlayerError(MediaPlayer mediaPlayer, int i7, int i9) {
        return false;
    }

    public boolean onMediaPlayerInfo(MediaPlayer mediaPlayer, int i7, int i9) {
        return false;
    }

    public void onMediaPlayerPrepared(MediaPlayer mediaPlayer) {
    }

    public void onMediaPlayerSARChanged(MediaPlayer mediaPlayer, int i7, int i9) {
    }

    public void onMediaPlayerSeekComplete(MediaPlayer mediaPlayer, boolean z3) {
    }

    public void onMediaPlayerVideoSizeChanged(MediaPlayer mediaPlayer, int i7, int i9) {
    }

    public void receivedError(Error error) {
    }

    public void refreshEnginePara(Context context, int i7, Map map) {
        this.mIsColdStart = sIsColdStart;
    }

    public void registerListenerMediaPlayer() {
        if (this.mMediaPlayer == null) {
            return;
        }
        MyMediaPlayerListener myMediaPlayerListener = new MyMediaPlayerListener(this);
        this.mMediaPlayerListener = myMediaPlayerListener;
        this.mMediaPlayer.setOnPreparedListener(myMediaPlayerListener);
        this.mMediaPlayer.setOnInfoListener(this.mMediaPlayerListener);
        this.mMediaPlayer.setOnBufferingUpdateListener(this.mMediaPlayerListener);
        this.mMediaPlayer.setOnCompletionListener(this.mMediaPlayerListener);
        this.mMediaPlayer.setOnErrorListener(this.mMediaPlayerListener);
        this.mMediaPlayer.setOnSeekCompleteListener(this.mMediaPlayerListener);
        this.mMediaPlayer.setOnVideoSizeChangedListener(this.mMediaPlayerListener);
        this.mMediaPlayer.setOnSARChangedListener(this.mMediaPlayerListener);
    }

    public void releaseMediaPlayer() {
        this.mMediaPlayer.release();
        this.mMediaPlayer = null;
        this.mTexNotifyFirstFrame = false;
    }

    public void resetAllOptions() {
        this.mTag = "";
        this.mSubTag = "";
        this.mContext = null;
        this.mMediaPlayerListener = null;
        this.mPlayerType = 0;
        this.mConfigParams = new HashMap<>();
        this.mSurface = null;
        this.mSurfaceHolder = null;
        this.mSurfaceHolderByKernel = 0;
        this.mState = 0;
        this.mPlaybackState = 0;
        this.mLoadState = 0;
        this.mPlaybackParams = null;
        this.mEnablePlaySpeedExtend = 0;
        this.mAllowAllExtensions = 0;
        this.mEnableMasterM3u8Optimize = 0;
        this.mBufferingType = -1;
        this.mSourceTypeStr = "";
        this.mInitialURL = null;
        this.mIsDirectURL = false;
        this.mDirectURL = "";
        this.mDirectUrlSrc = "";
        this.mIsLocal = false;
        this.mLocalURL = "";
        this.mConfigParamsOption = 1;
        this.mForbidOSPlayer = 0;
        this.mFallbackExoFirst = -1;
        this.mPlayerDegradeMode = 0;
        this.mIsColdStart = 0;
        this.mShouldPlay = false;
        this.mUserStopped = false;
        this.mPausedBeforePrepared = false;
        this.mStarted = false;
        this.mPrepared = false;
        this.mHasComplete = false;
        this.mErrorEnd = false;
        this.mPlayTime = 0L;
        this.mRetrying = false;
        this.mRetryingNotHandleError = false;
        this.mAccumulatedErrorCount = 0;
        this.mIsPlayComplete = false;
        this.mHasFirstFrameShown = false;
        this.mTexNotifyFirstFrame = false;
        this.mFirstGetWidthHeight = true;
        this.mSeeking = false;
        this.mSeekingStartTime = 0L;
        this.mSeekCompletionListener = null;
        this.mLastPlaybackTime = 0;
        this.mLooping = false;
        this.mLeftVolume = -1.0f;
        this.mRightVolume = -1.0f;
        this.mIsMute = false;
        this.mDuration = 0;
        this.mCurPlayBackTime = 0;
        this.mLoadedProgress = 0;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mCodecId = 0;
        this.mAsyncInitEnable = 0;
        this.mSetTrackVolume = 0;
        this.mIsStartPlayAutomatically = true;
        this.mCleanWhenStop = 0;
        this.mMaxAccumulatedCountSetByUser = 30;
        this.mRadioModeEnable = 0;
        this.mLastSwitchRadioModeTime = 0L;
        this.mPlayLoadConfig = "";
        this.mPlayRangeConfig = "";
        this.mPlayBufferConfig = "";
        this.mHardwareDecodeEnablePlayer2 = 0;
        this.mDisableResetSystemVolume = 0;
        this.mVideoCodecType = -1;
        this.mAudioCodecType = -1;
        this.mVideoCodecID = -1;
        this.mAudioCodecID = -1;
        this.mExoLoadControlParameters = null;
        this.mExoRenderReadyMs = -1;
        this.mExoConsecutiveFailNum = -1;
        this.mExoCodecReusable = 0;
        this.mExoCodecAsyncInitEnable = 0;
        this.mExoAllowMediaCodecHelper = 0;
        this.mErrorCount = 0;
        this.mError = null;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void resetEngine() {
    }

    public void resetMediaPlayerOptions() {
        this.mMediaPlayer.setIntOption(59, this.mHardwareDecodeEnablePlayer2);
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setFloatOption(int i7, float f5) {
        if (this.mConfigCenterVersion > 0) {
            this.mPlayerConfigExecutor.execute(this.mEngineConfig.setFloatOption(i7, f5));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setIntOption(int i7, int i9) {
        if (this.mConfigCenterVersion > 0) {
            setIntOption2(i7, i9);
        }
        if (i7 == 3) {
            this.mForbidOSPlayer = i9;
            TTPlayerConfiger.setValue(11, i9);
            return;
        }
        if (i7 == 7) {
            this.mHardwareDecodeEnablePlayer2 = i9;
            TTVideoEngineInternalLog.i(logcatTag(), "hardware enable = " + this.mHardwareDecodeEnablePlayer2);
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setIntOption(59, i9);
                return;
            }
            return;
        }
        if (i7 == 85) {
            this.mFallbackExoFirst = i9;
            return;
        }
        if (i7 == 100) {
            boolean z3 = i9 != 0 ? 1 : 0;
            this.mIsStartPlayAutomatically = z3;
            MediaPlayer mediaPlayer2 = this.mMediaPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, !z3);
                return;
            }
            return;
        }
        if (i7 == 117) {
            TTPlayerConfiger.setValue(4, i9);
            return;
        }
        if (i7 == 340) {
            this.mDisableResetSystemVolume = i9;
            MediaPlayer mediaPlayer3 = this.mMediaPlayer;
            if (mediaPlayer3 != null) {
                mediaPlayer3.setIntOption(98, i9);
                return;
            }
            return;
        }
        if (i7 == 415) {
            this.mSetTrackVolume = i9;
            MediaPlayer mediaPlayer4 = this.mMediaPlayer;
            if (mediaPlayer4 != null) {
                mediaPlayer4.setIntOption(94, i9);
                return;
            }
            return;
        }
        if (i7 == 480) {
            this.mRadioModeEnable = i9;
            this.mLastSwitchRadioModeTime = System.currentTimeMillis();
            MediaPlayer mediaPlayer5 = this.mMediaPlayer;
            if (mediaPlayer5 != null) {
                mediaPlayer5.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_RADIO_MODE, i9);
                return;
            }
            return;
        }
        if (i7 == 5010) {
            this.mExoEnableNativeMdl = i9 != 0;
            return;
        }
        if (i7 == 27) {
            this.mCleanWhenStop = i9;
            return;
        }
        if (i7 == 28) {
            this.mMaxAccumulatedCountSetByUser = i9;
            return;
        }
        switch (i7) {
            case 5001:
                this.mExoRenderReadyMs = i9;
                MediaPlayer mediaPlayer6 = this.mMediaPlayer;
                if (mediaPlayer6 != null && mediaPlayer6.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(5001, i9);
                    break;
                }
                break;
            case 5002:
                this.mExoConsecutiveFailNum = i9;
                MediaPlayer mediaPlayer7 = this.mMediaPlayer;
                if (mediaPlayer7 != null && mediaPlayer7.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(5002, i9);
                    break;
                }
                break;
            case 5003:
                this.mExoCodecReusable = i9;
                MediaPlayer mediaPlayer8 = this.mMediaPlayer;
                if (mediaPlayer8 != null && mediaPlayer8.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(5003, i9);
                    break;
                }
                break;
            case ITTVideoEngineInternal.PLAYER_OPTION_EXO_CODEC_ASYNC_INIT_ENABLE /* 5004 */:
                this.mExoCodecAsyncInitEnable = i9;
                MediaPlayer mediaPlayer9 = this.mMediaPlayer;
                if (mediaPlayer9 != null && mediaPlayer9.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(ITTVideoEngineInternal.PLAYER_OPTION_EXO_CODEC_ASYNC_INIT_ENABLE, i9);
                    break;
                }
                break;
            case ITTVideoEngineInternal.PLAYER_OPTION_EXO_ALLOW_MEDIACODECHELPER /* 5005 */:
                this.mExoAllowMediaCodecHelper = i9;
                MediaPlayer mediaPlayer10 = this.mMediaPlayer;
                if (mediaPlayer10 != null && mediaPlayer10.getPlayerType() == 5) {
                    this.mMediaPlayer.setIntOption(ITTVideoEngineInternal.PLAYER_OPTION_EXO_ALLOW_MEDIACODECHELPER, i9);
                    break;
                }
                break;
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setIsMute(boolean z3) {
        TTVideoEngineInternalLog.i(logcatTag(), "setIsMute:" + z3);
        this.mIsMute = z3;
        setPlayerMute(z3);
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setLongOption(int i7, long j) {
        if (this.mConfigCenterVersion > 0) {
            this.mPlayerConfigExecutor.execute(this.mEngineConfig.setLongOption(i7, j));
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setLooping(boolean z3) {
        TTVideoEngineInternalLog.i(logcatTag(), "setLooping:" + z3);
        this.mLooping = z3;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(z3);
        }
    }

    public void setMediaPlayerOptions() {
        this.mMediaPlayer.setIntOption(94, getConfigInt(415, this.mSetTrackVolume));
        this.mMediaPlayer.setIntOption(98, getConfigInt(340, this.mDisableResetSystemVolume));
        this.mMediaPlayer.setIntOption(MediaPlayer.MEDIA_PLAYER_OPTION_SET_RADIO_MODE, this.mRadioModeEnable);
        setPlayerMute(this.mIsMute);
        float f5 = this.mLeftVolume;
        if (f5 >= 0.0f) {
            float f10 = this.mRightVolume;
            if (f10 >= 0.0f) {
                setPlayerVolume(f5, f10);
            }
        }
        if (this.mHardwareDecodeEnablePlayer2 == 1) {
            this.mMediaPlayer.setIntOption(182, this.mCodecId);
            this.mMediaPlayer.setIntOption(181, this.mAsyncInitEnable);
        }
        if (this.mPlayerType == 5) {
            String str = this.mExoLoadControlParameters;
            if (str != null) {
                this.mMediaPlayer.setStringOption(5000, str);
            }
            int i7 = this.mExoRenderReadyMs;
            if (i7 >= 0) {
                this.mMediaPlayer.setIntOption(5001, i7);
            }
            int i9 = this.mExoConsecutiveFailNum;
            if (i9 >= 0) {
                this.mMediaPlayer.setIntOption(5002, i9);
            }
            int i10 = this.mExoCodecReusable;
            if (i10 >= 0) {
                this.mMediaPlayer.setIntOption(5003, i10);
            }
            int i11 = this.mExoCodecAsyncInitEnable;
            if (i11 >= 0) {
                this.mMediaPlayer.setIntOption(ITTVideoEngineInternal.PLAYER_OPTION_EXO_CODEC_ASYNC_INIT_ENABLE, i11);
            }
            int i12 = this.mExoAllowMediaCodecHelper;
            if (i12 >= 0) {
                this.mMediaPlayer.setIntOption(ITTVideoEngineInternal.PLAYER_OPTION_EXO_ALLOW_MEDIACODECHELPER, i12);
            }
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setPlaybackParams(PlaybackParams playbackParams) {
        this.mPlaybackParams = playbackParams;
        if (this.mMediaPlayer != null) {
            try {
                if (!isOSPlayer() || this.mPrepared) {
                    this.mMediaPlayer.setPlaybackParams(playbackParams);
                }
            } catch (NullPointerException unused) {
            }
        }
    }

    public void setPlayerMute(boolean z3) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            if (!mediaPlayer.isOSPlayer()) {
                mediaPlayer.setIsMute(z3);
                return;
            }
            float f5 = z3 ? 0.0f : 1.0f;
            try {
                mediaPlayer.setVolume(f5, f5);
            } catch (Exception e2) {
                TTVideoEngineInternalLog.d(e2);
            }
        }
    }

    public void setPlayerVolume(float f5, float f10) {
        float f11;
        float f12;
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer == null) {
            return;
        }
        if (getConfigInt(415, this.mSetTrackVolume) == 0 && !isInHousePlayer()) {
            if (f5 != 0.0f) {
                f12 = 1.0f;
                f11 = 1.0f;
            } else {
                f11 = f10;
                f12 = f5;
            }
            AudioManager audioManager = (AudioManager) this.mContext.getSystemService("audio");
            if (audioManager != null) {
                audioManager.setStreamVolume(3, (int) f5, 0);
            }
            f5 = f12;
            f10 = f11;
        }
        mediaPlayer.setVolume(f5, f10);
    }

    public void setSourceType(int i7) {
        switch (i7) {
            case 0:
                this.mSourceTypeStr = "local_url";
                break;
            case 1:
                this.mSourceTypeStr = "dir_url";
                break;
            case 2:
                this.mSourceTypeStr = "playitem";
                break;
            case 3:
                this.mSourceTypeStr = "preload";
                break;
            case 4:
                this.mSourceTypeStr = "feed";
                break;
            case 5:
                this.mSourceTypeStr = "vid";
                break;
            case 6:
                this.mSourceTypeStr = "fd";
                break;
            case 7:
                this.mSourceTypeStr = "mds";
                break;
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setStringOption(int i7, String str) {
        if (i7 != 5000) {
            if (this.mConfigCenterVersion > 0) {
                this.mPlayerConfigExecutor.execute(this.mEngineConfig.setStringOption(i7, str));
            }
        } else {
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null && mediaPlayer.getPlayerType() == 5) {
                this.mMediaPlayer.setStringOption(5000, str);
            }
            this.mExoLoadControlParameters = str;
        }
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setSubTag(String str) {
        TTVideoEngineInternalLog.i(logcatTag(), "setSubTag: " + str);
        this.mSubTag = str;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setTag(String str) {
        TTVideoEngineInternalLog.i(logcatTag(), "setTag: " + str);
        this.mTag = str;
    }

    @Override // com.ss.ttvideoengine.ITTVideoEngineInternal
    public void setVolume(float f5, float f10) {
        TTVideoEngineInternalLog.i(logcatTag(), "setVolume left:" + f5 + " right:" + f10);
        this.mLeftVolume = f5;
        this.mRightVolume = f10;
        setPlayerVolume(f5, f10);
    }

    public boolean shouldPrepare() {
        int i7 = this.mPlaybackState;
        if ((i7 == 0 || i7 == 3) && !this.mPrepared) {
            return true;
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        return (mediaPlayer == null || mediaPlayer.getPlayerType() != 0 || this.mPrepared) ? false : true;
    }

    public void updateConfigParams(Map<Integer, Integer> map) {
        if (map == null) {
            return;
        }
        map.put(2, Integer.valueOf(this.mPlayerType == 1 ? 1 : 0));
        int i7 = this.mPlayerType;
        map.put(1, Integer.valueOf((i7 == 2 || i7 == 5) ? 0 : 1));
        this.mConfigParams.put(26, Integer.valueOf(this.mPlayerType == 5 ? 1 : 0));
        map.put(11, Integer.valueOf(this.mForbidOSPlayer));
        map.put(100, Integer.valueOf(this.mConfigParamsOption));
        map.put(43, Integer.valueOf(this.mDisableThreadPoolUsing));
        if (getConfigInt(85, this.mFallbackExoFirst) >= 0) {
            map.put(27, Integer.valueOf(getConfigInt(85, this.mFallbackExoFirst)));
        }
    }

    public void updateLoadState(int i7, int i9) {
    }

    public void updatePlaybackState(int i7) {
    }

    public static int transMediaPlayerType(int i7) {
        if (i7 == 0) {
            return 2;
        }
        if (i7 == 1) {
            return 0;
        }
        if (i7 == 2) {
            return 1;
        }
        if (i7 == 3) {
            return 3;
        }
        if (i7 == 4) {
            return 4;
        }
        if (i7 == 5) {
            return 5;
        }
        throw new RuntimeException(AbstractC3879d.k(i7, "unknown internal player type: "));
    }
}
