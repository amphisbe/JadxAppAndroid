package com.ss.ttvideoengine;

import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class VideoInfoCollector {
    private static final String TAG = "VideoInfoCollecor";
    private static final VideoInfoCollector ourInstance = new VideoInfoCollector();
    private long mWastedDataSize = 0;
    private long mPlayConsumedSize = 0;
    private final HashMap<Long, WeakReference<TTVideoEngine>> mActiveEngines = new HashMap<>();

    public static class myVideoCollectorAddConsumeSize implements Runnable {
        long mConsumeSize;

        public myVideoCollectorAddConsumeSize(long j) {
            this.mConsumeSize = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoInfoCollector videoInfoCollector = VideoInfoCollector.getInstance();
            if (videoInfoCollector != null) {
                videoInfoCollector.addPlayConsumedSize(this.mConsumeSize);
            }
        }
    }

    public static class myVideoCollectorRegister implements Runnable {
        long mSerial;
        private final WeakReference<TTVideoEngine> mVideoEngineRef;

        public myVideoCollectorRegister(TTVideoEngine tTVideoEngine, long j) {
            this.mVideoEngineRef = new WeakReference<>(tTVideoEngine);
            this.mSerial = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoInfoCollector videoInfoCollector;
            TTVideoEngine tTVideoEngine = this.mVideoEngineRef.get();
            if (tTVideoEngine == null || (videoInfoCollector = VideoInfoCollector.getInstance()) == null) {
                return;
            }
            videoInfoCollector.registEngine(this.mSerial, tTVideoEngine);
        }
    }

    public static class myVideoCollectorUnregister implements Runnable {
        long mSerial;

        public myVideoCollectorUnregister(long j) {
            this.mSerial = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoInfoCollector videoInfoCollector = VideoInfoCollector.getInstance();
            if (videoInfoCollector != null) {
                videoInfoCollector.unregistEngine(this.mSerial);
            }
        }
    }

    private VideoInfoCollector() {
    }

    public static VideoInfoCollector getInstance() {
        return ourInstance;
    }

    public synchronized void addPlayConsumedSize(long j) {
        if (j > 0) {
            this.mPlayConsumedSize += j;
        }
    }

    public synchronized long getPlayConsumedSize() {
        long j;
        j = this.mPlayConsumedSize;
        this.mPlayConsumedSize = 0L;
        return j;
    }

    public synchronized long getPlayWastDataSize() {
        long j;
        j = this.mWastedDataSize;
        this.mWastedDataSize = 0L;
        try {
            Iterator<WeakReference<TTVideoEngine>> it = this.mActiveEngines.values().iterator();
            while (it.hasNext()) {
                TTVideoEngine tTVideoEngine = it.next().get();
                if (tTVideoEngine != null) {
                    long longOption = tTVideoEngine.getLongOption(81);
                    if (longOption > 0) {
                        j += longOption;
                    }
                }
            }
            TTVideoEngineLog.d(TAG, "get play waste data size: " + j);
        } catch (Exception unused) {
            return j;
        }
        return j;
    }

    public synchronized void registEngine(long j, TTVideoEngine tTVideoEngine) {
        if (!this.mActiveEngines.containsKey(Long.valueOf(j)) && tTVideoEngine != null) {
            this.mActiveEngines.put(Long.valueOf(j), new WeakReference<>(tTVideoEngine));
            TTVideoEngineLog.d(TAG, "new engine: " + j);
        }
    }

    public synchronized void unregistEngine(long j) {
        try {
            if (this.mActiveEngines.containsKey(Long.valueOf(j))) {
                TTVideoEngine tTVideoEngine = this.mActiveEngines.get(Long.valueOf(j)).get();
                if (tTVideoEngine == null) {
                    return;
                }
                long longOption = tTVideoEngine.getLongOption(81);
                if (longOption > 0) {
                    this.mWastedDataSize += longOption;
                }
                this.mActiveEngines.remove(Long.valueOf(j));
                TTVideoEngineLog.d(TAG, "delete engine: " + j + ", waste data: " + longOption);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            throw th;
        }
    }
}
