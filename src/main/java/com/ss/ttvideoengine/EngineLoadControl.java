package com.ss.ttvideoengine;

import com.ss.ttm.player.LoadControl;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;

/* JADX INFO: loaded from: classes4.dex */
public class EngineLoadControl extends LoadControl {
    private static final int CACHE_AUDIO_DURATION_MS = 40;
    private static final int CACHE_VIDEO_DURATION_MS = 30;
    private int mAudioTrackCacheDurationMs;
    private int mRebufferingCount = 0;
    private int mRebufferingDurationInitMs;
    private int mRebufferingDurationMaxMs;
    private float mRebufferingIncFactor;
    private int mRebufferingIncType;
    private int mStartupDurationNonpreloadedMs;
    private int mStartupDurationPreloadedMs;
    private TTVideoEngine mVideoEngine;
    private int mVideoTrackCacheDurationMs;

    public EngineLoadControl(int i7, int i9, int i10, int i11, float f5, int i12, TTVideoEngine tTVideoEngine) {
        this.mStartupDurationPreloadedMs = i7;
        this.mStartupDurationNonpreloadedMs = i9;
        this.mRebufferingDurationInitMs = i10;
        this.mRebufferingDurationMaxMs = i11;
        this.mRebufferingIncFactor = f5;
        this.mRebufferingIncType = i12;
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
        boolean z7;
        String str;
        String str2;
        long jMin;
        if (z3) {
            int i7 = this.mRebufferingIncType;
            if (i7 == 0) {
                str = ", now buf ";
                str2 = ", need buf ";
                int i9 = this.mRebufferingDurationInitMs;
                jMin = (long) Math.min((this.mRebufferingCount * this.mRebufferingIncFactor * i9) + i9, this.mRebufferingDurationMaxMs);
            } else if (i7 != 1) {
                jMin = this.mRebufferingDurationInitMs;
                str = ", now buf ";
                str2 = ", need buf ";
            } else {
                str = ", now buf ";
                str2 = ", need buf ";
                jMin = (long) Math.min(((Math.log1p(this.mRebufferingCount) * ((double) this.mRebufferingIncFactor)) + 1.0d) * ((double) this.mRebufferingDurationInitMs), this.mRebufferingDurationMaxMs);
            }
            if (j < jMin) {
                return false;
            }
            z7 = true;
            this.mRebufferingCount++;
            TTVideoEngineLog.d("defaultlc", " parameters:  sdp " + this.mStartupDurationPreloadedMs + " sdnp " + this.mStartupDurationNonpreloadedMs + " rdi " + this.mRebufferingDurationInitMs + " rdm " + this.mRebufferingDurationMaxMs + " rif " + this.mRebufferingIncFactor + " rit " + this.mRebufferingIncType);
            StringBuilder sb2 = new StringBuilder(" buffer end:  rebuf count ");
            sb2.append(this.mRebufferingCount);
            sb2.append(str2);
            sb2.append(jMin);
            sb2.append(str);
            sb2.append(j);
            TTVideoEngineLog.d("defaultlc", sb2.toString());
        } else {
            z7 = true;
            boolean z10 = this.mVideoEngine.getLongOption(461) > 0;
            if (j < (z10 ? this.mStartupDurationPreloadedMs : this.mStartupDurationNonpreloadedMs)) {
                z7 = false;
            }
            if (z7) {
                TTVideoEngineLog.d("defaultlc", " parameters:  sdp " + this.mStartupDurationPreloadedMs + " sdnp " + this.mStartupDurationNonpreloadedMs + " rdi " + this.mRebufferingDurationInitMs + " rdm " + this.mRebufferingDurationMaxMs + " rif " + this.mRebufferingIncFactor + " rit " + this.mRebufferingIncType);
                StringBuilder sb3 = new StringBuilder(" start up:    preloaded ");
                sb3.append(z10);
                sb3.append(", need buf ");
                sb3.append(z10 ? this.mStartupDurationPreloadedMs : this.mStartupDurationNonpreloadedMs);
                sb3.append(", now buf ");
                sb3.append(j);
                TTVideoEngineLog.d("defaultlc", sb3.toString());
            }
        }
        return z7;
    }
}
