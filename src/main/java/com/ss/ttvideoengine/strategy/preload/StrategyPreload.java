package com.ss.ttvideoengine.strategy.preload;

import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.strategy.StrategyManager;
import com.ss.ttvideoengine.strategy.StrategySettings;
import com.ss.ttvideoengine.strategy.f;
import com.ss.ttvideoengine.strategy.source.StrategySource;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class StrategyPreload {
    private static final String TAG = "Strategy Preload";
    private boolean mEnable;
    private boolean mEnablePreload;
    private final PreloadListener mListener;
    private PreloadSync mPreloadSync;
    private PreloadTaskFactory mPreloadTaskFactory;
    private final int mScene;
    private final Set<String> mPreloadedList = new HashSet();
    private final PreloadConfigManager mConfigManager = new PreloadConfigManager();

    public StrategyPreload(int i7, PreloadListener preloadListener) {
        this.mScene = i7;
        this.mListener = preloadListener;
        updateConfig();
    }

    private TTVideoEngine getPlayingEngine() {
        return StrategyManager.instance().getPlayEngine();
    }

    private boolean isPlayingEngine(TTVideoEngine tTVideoEngine) {
        return tTVideoEngine == StrategyManager.instance().getPlayEngine();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startPreload$0(int i7, String str) {
        if (i7 == 2) {
            this.mPreloadedList.add(str);
        }
        PreloadListener preloadListener = this.mListener;
        if (preloadListener != null) {
            preloadListener.onResult(i7, str);
        }
    }

    private void startPreload(TTVideoEngine tTVideoEngine) {
        if (this.mEnablePreload && this.mEnable && tTVideoEngine != null && isPlayingEngine(tTVideoEngine)) {
            startPreload(StrategyManager.instance().getPlayIndex() + 1);
        }
    }

    private void stopPreload() {
        if (this.mEnablePreload) {
            TTVideoEngineLog.d(TAG, "stopPreload");
            this.mEnablePreload = false;
            PreloadSync preloadSync = this.mPreloadSync;
            if (preloadSync != null) {
                preloadSync.stop();
                this.mPreloadSync = null;
            }
            TTVideoEngine.cancelAllPreloadTasks();
        }
    }

    public boolean isPreloaded(String str) {
        return this.mPreloadedList.contains(str);
    }

    public void onBufferStart(TTVideoEngine tTVideoEngine) {
        TTVideoEngineLog.d(TAG, "onBufferStart " + tTVideoEngine);
        if (isPlayingEngine(tTVideoEngine)) {
            stopPreload();
        }
    }

    public void onCacheEnd(TTVideoEngine tTVideoEngine) {
        if (isPlayingEngine(tTVideoEngine) && !this.mEnablePreload) {
            TTVideoEngineLog.d(TAG, "onCacheEnd start preload");
            this.mEnablePreload = true;
            startPreload(tTVideoEngine);
        }
    }

    public void onCacheSize(TTVideoEngine tTVideoEngine, long j) {
        if (isPlayingEngine(tTVideoEngine)) {
            int stopBufferLimit = this.mConfigManager.getStopBufferLimit();
            if (this.mEnablePreload && j < ((long) stopBufferLimit) * 1000) {
                stopPreload();
                return;
            }
            int startBufferLimit = this.mConfigManager.getStartBufferLimit();
            if (this.mEnablePreload || j <= ((long) startBufferLimit) * 1000) {
                return;
            }
            TTVideoEngineLog.d(TAG, "onCacheSize " + j + " start preload");
            this.mEnablePreload = true;
            startPreload(tTVideoEngine);
        }
    }

    public void setCustomConfig(StrategyPreloadConfig strategyPreloadConfig) {
        this.mConfigManager.setCustomConfig(strategyPreloadConfig);
    }

    public void setPreloadTaskFactory(PreloadTaskFactory preloadTaskFactory) {
        this.mPreloadTaskFactory = preloadTaskFactory;
    }

    public void start() {
        TTVideoEngineLog.d(TAG, "start");
        this.mEnable = true;
        startPreload(getPlayingEngine());
    }

    public void stop() {
        TTVideoEngineLog.d(TAG, "stop");
        this.mEnable = false;
        stopPreload();
    }

    public void updateConfig() {
        this.mConfigManager.setSettingsConfig(StrategySettings.getInstance().getPreload(this.mScene));
    }

    public void updateEngine() {
        stopPreload();
    }

    public void updateSource() {
        stopPreload();
        startPreload(getPlayingEngine());
    }

    public void startPreload(int i7) {
        List<StrategySource> source = StrategyManager.instance().getSource();
        e.p(i7, "startPreload start index ", TAG);
        if (i7 < 0 || i7 > source.size() - 1) {
            return;
        }
        int iMin = Math.min(source.size() - 1, (this.mConfigManager.getCount() + i7) - 1);
        ArrayList arrayList = new ArrayList();
        while (i7 <= iMin) {
            arrayList.add(source.get(i7));
            i7++;
        }
        PreloadSync preloadSync = new PreloadSync(new ArrayList(arrayList), this.mPreloadTaskFactory, this.mConfigManager.getSize());
        this.mPreloadSync = preloadSync;
        preloadSync.setListener(new f(this, 1));
        this.mPreloadSync.start();
    }
}
