package com.ss.ttvideoengine.preload;

import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class PreloadUtil {
    private static final String CancelReasonByBuffering = "buffering";
    private static final String CancelReasonByLowPlayBuffer = "low_buffer";
    private static final String TAG = "PreloadUtil";
    private static final int mMaxPlayCount = 2;
    public long mPlayBufferLowerBound = 0;
    public long mPlayBufferUpperBound = 0;
    private final ReentrantLock mPlayInfoLock = new ReentrantLock();
    private final HashMap<String, PlayInfo> mPlayInfoMap = new HashMap<>();

    public static class PlayInfo {
        long mLastPlayableBuffer = 0;
        long mLastPlayPosition = 0;
        long mDuration = 0;
        String mVideoID = "";
        boolean mCacheEnd = false;
        boolean mTriggered = false;
    }

    private void cancelPreload(String str, String str2) {
        TTVideoEngineLog.d(TAG, "cancel preload because:" + str + " traceId:" + str2);
        DataLoaderHelper.getDataLoader().cancelAllTasks();
        DataLoaderHelper.getDataLoader().notifyPreloadCancelled(str, str2);
    }

    private void checkPlayBuffer(String str) {
        PlayInfo playInfo = this.mPlayInfoMap.get(str);
        if (playInfo == null) {
            return;
        }
        if (playInfo.mLastPlayableBuffer > this.mPlayBufferUpperBound && !playInfo.mTriggered) {
            StringBuilder sbK = e.k("trigger preload ", str, " playable buffer is: ");
            sbK.append(playInfo.mLastPlayableBuffer);
            TTVideoEngineLog.d(TAG, sbK.toString());
            DataLoaderHelper.getDataLoader().notifyTriggerPreload(playInfo.mLastPlayableBuffer);
            playInfo.mTriggered = true;
        }
        if (!playInfo.mCacheEnd) {
            long j = playInfo.mDuration;
            if (j <= 0 || playInfo.mLastPlayableBuffer + playInfo.mLastPlayPosition + 1000 < j) {
                if (playInfo.mLastPlayableBuffer < this.mPlayBufferLowerBound) {
                    long preloadTaskCount = DataLoaderHelper.getDataLoader().getPreloadTaskCount();
                    if (!playInfo.mTriggered || preloadTaskCount <= 0) {
                        return;
                    }
                    cancelPreload(CancelReasonByLowPlayBuffer, str);
                    playInfo.mTriggered = false;
                    return;
                }
                return;
            }
        }
        if (playInfo.mTriggered) {
            return;
        }
        StringBuilder sbK2 = e.k("cached video trigger preload ", str, " playable buffer is: ");
        sbK2.append(playInfo.mLastPlayableBuffer);
        TTVideoEngineLog.d(TAG, sbK2.toString());
        DataLoaderHelper.getDataLoader().notifyTriggerPreload(playInfo.mLastPlayableBuffer);
        playInfo.mTriggered = true;
    }

    public void notifyCacheEnd(String str) {
        this.mPlayInfoLock.lock();
        if (!this.mPlayInfoMap.containsKey(str)) {
            if (this.mPlayInfoMap.size() >= 2) {
                this.mPlayInfoMap.clear();
            }
            this.mPlayInfoMap.put(str, new PlayInfo());
        }
        TTVideoEngineLog.d(TAG, "key :" + str + " cache end.");
        PlayInfo playInfo = this.mPlayInfoMap.get(str);
        if (playInfo != null) {
            playInfo.mCacheEnd = true;
            if (!playInfo.mTriggered) {
                TTVideoEngineLog.d(TAG, "cached video trigger preload " + str + " cache end ");
                DataLoaderHelper.getDataLoader().notifyTriggerPreload(playInfo.mLastPlayableBuffer);
                playInfo.mTriggered = true;
            }
        } else {
            TTVideoEngineLog.d(TAG, "key :" + str + " play info null");
        }
        this.mPlayInfoLock.unlock();
    }

    public void removePlayInfo(String str) {
        this.mPlayInfoLock.lock();
        if (this.mPlayInfoMap.containsKey(str)) {
            this.mPlayInfoMap.remove(str);
        }
        this.mPlayInfoLock.unlock();
    }

    public void updatePlayInfo(int i7, String str, String str2, long j) {
        this.mPlayInfoLock.lock();
        if (!this.mPlayInfoMap.containsKey(str2)) {
            if (this.mPlayInfoMap.size() >= 2) {
                this.mPlayInfoMap.clear();
            }
            PlayInfo playInfo = new PlayInfo();
            playInfo.mVideoID = str2;
            this.mPlayInfoMap.put(str2, playInfo);
        }
        PlayInfo playInfo2 = this.mPlayInfoMap.get(str2);
        if (playInfo2 == null) {
            this.mPlayInfoLock.unlock();
            return;
        }
        if (i7 == 22) {
            playInfo2.mDuration = j;
        } else if (i7 == 23) {
            playInfo2.mLastPlayPosition = j;
            checkPlayBuffer(str2);
        } else if (i7 == 25) {
            cancelPreload(CancelReasonByBuffering, str2);
        } else if (i7 == 27) {
            playInfo2.mLastPlayableBuffer = j;
            checkPlayBuffer(str2);
        }
        this.mPlayInfoLock.unlock();
    }
}
