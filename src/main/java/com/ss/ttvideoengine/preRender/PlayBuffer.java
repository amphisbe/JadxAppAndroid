package com.ss.ttvideoengine.preRender;

import androidx.annotation.NonNull;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.preRender.Timer;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class PlayBuffer implements Timer.TimerListener {
    private static final String TAG = "PreRender_PlayBuffer";
    private TTVideoEngine mEngine;
    private final CopyOnWriteArrayList<PlayBufferListener> mListeners = new CopyOnWriteArrayList<>();
    private final Timer mTimer;

    public PlayBuffer(@NonNull Timer timer) {
        this.mTimer = timer;
    }

    private void checkBuffer() {
        MediaPlayer mediaPlayer;
        long jMax;
        TTVideoEngine tTVideoEngine = this.mEngine;
        if (tTVideoEngine == null || tTVideoEngine.isReleased()) {
            TTVideoEngineLog.d(TAG, "stop engine null");
            stop();
            return;
        }
        if (this.mListeners.isEmpty() || (mediaPlayer = tTVideoEngine.getMediaPlayer()) == null) {
            return;
        }
        long longOption = mediaPlayer.getLongOption(73, -1L);
        long longOption2 = mediaPlayer.getLongOption(72, -1L);
        int intOption = mediaPlayer.getIntOption(62, 0);
        int intOption2 = mediaPlayer.getIntOption(61, 0);
        if (intOption == 1 && intOption2 == 1) {
            jMax = Math.max(0L, Math.min(longOption, longOption2));
        } else if (intOption2 == 1) {
            jMax = Math.max(0L, longOption);
        } else if (intOption != 1) {
            return;
        } else {
            jMax = Math.max(0L, longOption2);
        }
        if (isMdlCacheEnd(tTVideoEngine) || isPlayCacheEnd(tTVideoEngine, jMax)) {
            for (PlayBufferListener playBufferListener : this.mListeners) {
                if (playBufferListener != null) {
                    playBufferListener.onCacheEnd(tTVideoEngine);
                }
            }
            return;
        }
        for (PlayBufferListener playBufferListener2 : this.mListeners) {
            if (playBufferListener2 != null) {
                playBufferListener2.onCacheSize(tTVideoEngine, jMax);
            }
        }
    }

    private boolean isMdlCacheEnd(TTVideoEngine tTVideoEngine) {
        List<String> cacheKeys;
        if (tTVideoEngine == null || (cacheKeys = tTVideoEngine.getCacheKeys()) == null || cacheKeys.size() <= 0) {
            return false;
        }
        Iterator<String> it = cacheKeys.iterator();
        boolean z3 = true;
        while (it.hasNext()) {
            DataLoaderHelper.DataLoaderCacheInfo cacheInfo = TTVideoEngine.getCacheInfo(it.next());
            if (cacheInfo == null || cacheInfo.mMediaSize > cacheInfo.mCacheSizeFromZero) {
                z3 = false;
            }
        }
        return z3;
    }

    private boolean isPlayCacheEnd(TTVideoEngine tTVideoEngine, long j) {
        int duration = tTVideoEngine.getDuration();
        return duration > 0 && (j + ((long) tTVideoEngine.getCurrentPlaybackTime())) + 1000 >= ((long) duration);
    }

    public void addPlayBufferListener(PlayBufferListener playBufferListener) {
        if (playBufferListener == null) {
            return;
        }
        this.mListeners.addIfAbsent(playBufferListener);
    }

    public void removePlayBufferListener(PlayBufferListener playBufferListener) {
        this.mListeners.remove(playBufferListener);
    }

    public void setEngine(TTVideoEngine tTVideoEngine) {
        this.mEngine = tTVideoEngine;
    }

    public void start() {
        this.mTimer.addTimerListener(this);
        this.mTimer.start();
    }

    public void stop() {
        TTVideoEngineLog.d(TAG, "stop");
        this.mTimer.removeTimerListener(this);
        this.mTimer.stop();
        this.mEngine = null;
    }

    @Override // com.ss.ttvideoengine.preRender.Timer.TimerListener
    public void trigger() {
        checkBuffer();
    }
}
