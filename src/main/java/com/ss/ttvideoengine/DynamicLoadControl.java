package com.ss.ttvideoengine;

import androidx.annotation.NonNull;
import com.ss.ttm.player.LoadControl;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.log.PortraitNetworkScore;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public class DynamicLoadControl extends LoadControl {
    private static final int CACHE_AUDIO_DURATION_MS = 40;
    private static final int CACHE_VIDEO_DURATION_MS = 30;
    private int mAudioTrackCacheDurationMs;
    private float mBeta;
    private int mCostTimeMaxMs;
    private float mGamma;
    protected MediaPlayer mMediaPlayer;
    private int mRebufferingDurationInitMs;
    private int mRebufferingDurationMaxMs;
    private float mRebufferingIncFactor;
    private int mRebufferingIncType;
    private int mRebufferingTimeEarlyMs;
    private int mStartupDurationMaxMs;
    private int mStartupDurationMinMs;
    private TTVideoEngine mVideoEngine;
    private int mVideoTrackCacheDurationMs;
    private int mRebufferingCount = 0;
    private long mNeedBuffer = 2000;
    private boolean mFirstCallBack = true;
    private boolean mIfStartup = true;
    private int mCaseType = 0;
    private int mCallbackCount = 0;

    public DynamicLoadControl(int i7, int i9, int i10, int i11, float f5, float f10, int i12, int i13, float f11, int i14, @NonNull TTVideoEngine tTVideoEngine) {
        this.mStartupDurationMinMs = i7;
        this.mStartupDurationMaxMs = i9;
        this.mRebufferingTimeEarlyMs = i10;
        this.mCostTimeMaxMs = i11;
        this.mBeta = f5;
        this.mGamma = f10;
        this.mRebufferingDurationInitMs = i12;
        this.mRebufferingDurationMaxMs = i13;
        this.mRebufferingIncFactor = f11;
        this.mRebufferingIncType = i14;
        this.mVideoEngine = tTVideoEngine;
    }

    @Override // com.ss.ttm.player.LoadControl
    public int onCodecStackSelected(int i7) {
        if (i7 == 1) {
            return this.mVideoTrackCacheDurationMs;
        }
        if (i7 != 2) {
            return -1;
        }
        return this.mAudioTrackCacheDurationMs;
    }

    @Override // com.ss.ttm.player.LoadControl
    public int onFilterStackSelected(int i7) {
        if (i7 == 1) {
            return this.mVideoTrackCacheDurationMs;
        }
        if (i7 != 2) {
            return -1;
        }
        return this.mAudioTrackCacheDurationMs;
    }

    @Override // com.ss.ttm.player.LoadControl
    public int onTrackSelected(int i7) {
        if (i7 == 1) {
            return this.mVideoTrackCacheDurationMs;
        }
        if (i7 != 2) {
            return -1;
        }
        return this.mAudioTrackCacheDurationMs;
    }

    @Override // com.ss.ttm.player.LoadControl
    public boolean shouldStartPlayback(long j, float f5, boolean z3) {
        String str;
        String str2;
        long jMin;
        int i7;
        long jMin2;
        if (z3) {
            int i9 = this.mRebufferingIncType;
            if (i9 == 0) {
                int i10 = this.mRebufferingDurationInitMs;
                jMin2 = (long) Math.min((this.mRebufferingCount * this.mRebufferingIncFactor * i10) + i10, this.mRebufferingDurationMaxMs);
            } else if (i9 == 1) {
                jMin2 = (long) Math.min(((Math.log1p(this.mRebufferingCount) * ((double) this.mRebufferingIncFactor)) + 1.0d) * ((double) this.mRebufferingDurationInitMs), this.mRebufferingDurationMaxMs);
            } else if (i9 != 2) {
                jMin2 = this.mRebufferingDurationInitMs;
            } else {
                int i11 = this.mRebufferingDurationMaxMs;
                int i12 = this.mRebufferingDurationInitMs;
                jMin2 = (long) ((((double) (i11 + i12)) / 2.0d) - (Math.cos((((double) this.mRebufferingIncFactor) * 6.283185307179586d) * ((double) this.mRebufferingCount)) * ((((double) (i11 + i12)) / 2.0d) - ((double) i12))));
            }
            if (j < jMin2) {
                return false;
            }
            this.mRebufferingCount++;
            TTVideoEngineLog.d("dynamiclc", " parameters:  rdi " + this.mRebufferingDurationInitMs + ", rdm " + this.mRebufferingDurationMaxMs + ", rif " + this.mRebufferingIncFactor + ", rit " + this.mRebufferingIncType);
            StringBuilder sb2 = new StringBuilder(" buffer end:  rebuf count ");
            sb2.append(this.mRebufferingCount);
            sb2.append(", need buf ");
            sb2.append(jMin2);
            sb2.append(", now buf ");
            sb2.append(j);
            TTVideoEngineLog.d("dynamiclc", sb2.toString());
            return true;
        }
        if (this.mFirstCallBack) {
            long lastTargetBitrate = (long) (PortraitNetworkScore.getInstance().getLastTargetBitrate() >= 0.0d ? PortraitNetworkScore.getInstance().getLastTargetBitrate() * 1024.0d * 1024.0d : -1.0d);
            MediaPlayer mediaPlayer = this.mVideoEngine.getMediaPlayer();
            long longOption = mediaPlayer != null ? mediaPlayer.getLongOption(171, -1L) : -1L;
            if (this.mIfStartup) {
                str = ", now buf ";
                str2 = ", need buf ";
                longOption = (long) (((Math.exp(1.0d - ((((double) this.mRebufferingTimeEarlyMs) * 1.0d) / 1000.0d)) * ((double) this.mGamma)) + ((double) this.mBeta)) * longOption);
            } else {
                str = ", now buf ";
                str2 = ", need buf ";
            }
            float f10 = (lastTargetBitrate * 1.0f) / longOption;
            int i13 = this.mRebufferingTimeEarlyMs;
            float f11 = ((((long) i13) - j) * 1.0f) / (i13 + this.mCostTimeMaxMs);
            StringBuilder sbR = AbstractC3879d.r(lastTargetBitrate, " targetBitrate: ", ", videoBitrate: ");
            sbR.append(longOption);
            sbR.append(", rate: ");
            sbR.append(f10);
            sbR.append(", threshold: ");
            sbR.append(f11);
            TTVideoEngineLog.d("dynamiclc", sbR.toString());
            int i14 = this.mRebufferingTimeEarlyMs;
            if (j >= i14) {
                jMin = this.mStartupDurationMinMs;
                i7 = 1;
            } else if (lastTargetBitrate <= 0 || longOption <= 0) {
                jMin = (long) Math.min(Math.max((1.0f - f11) * i14, this.mStartupDurationMinMs), this.mStartupDurationMaxMs);
                i7 = 5;
            } else if (f10 >= 1.0f) {
                jMin = this.mStartupDurationMinMs;
                i7 = 2;
            } else if (f10 >= 1.0f || f10 < f11) {
                jMin = (long) Math.min(Math.max((1.0f - f11) * i14, this.mStartupDurationMinMs), this.mStartupDurationMaxMs);
                i7 = 4;
            } else {
                jMin = (long) Math.min(Math.max((1.0f - f10) * i14, this.mStartupDurationMinMs), this.mStartupDurationMaxMs);
                i7 = 3;
            }
            this.mNeedBuffer = jMin;
            this.mCaseType = i7;
            this.mFirstCallBack = false;
        } else {
            str = ", now buf ";
            str2 = ", need buf ";
            jMin = this.mNeedBuffer;
        }
        boolean z7 = j >= jMin;
        this.mCallbackCount++;
        if (!z7) {
            return z7;
        }
        TTVideoEngineLog.d("dynamiclc", " parameters:  D_min " + this.mStartupDurationMinMs + ", D_max " + this.mStartupDurationMaxMs + ", T_min " + this.mRebufferingTimeEarlyMs + ", C_max " + this.mCostTimeMaxMs);
        StringBuilder sb3 = new StringBuilder(" start up: ifstartup ");
        sb3.append(this.mIfStartup);
        sb3.append(", case ");
        sb3.append(this.mCaseType);
        sb3.append(str2);
        sb3.append(jMin);
        AbstractC4549a.p(sb3, str, j, ", callback count ");
        com.mbridge.msdk.video.bt.component.e.B(sb3, this.mCallbackCount, "dynamiclc");
        this.mFirstCallBack = true;
        this.mIfStartup = false;
        this.mCallbackCount = 0;
        return z7;
    }
}
