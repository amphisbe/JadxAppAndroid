package com.ss.ttvideoengine.strategy.preload;

import A0.j;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.PreloaderVidItem;
import com.ss.ttvideoengine.PreloaderVideoModelItem;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.source.DirectUrlSource;
import com.ss.ttvideoengine.source.Source;
import com.ss.ttvideoengine.source.VidPlayAuthTokenSource;
import com.ss.ttvideoengine.source.VideoModelSource;
import com.ss.ttvideoengine.strategy.StrategyManager;
import com.ss.ttvideoengine.strategy.source.StrategySource;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PreloadSync implements PreloadListener {
    private static final PreloadTaskFactory DEFAULT_FACTORY = new PreloadTaskFactory() { // from class: com.ss.ttvideoengine.strategy.preload.PreloadSync.1
    };
    private static final String TAG = "StrategyPreload";
    private final PreloadTaskFactory mFactory;
    private PreloadListener mListener;
    private final int mPreloadSize;
    private boolean mStop;
    private final List<StrategySource> mStrategySources;

    /* JADX INFO: renamed from: com.ss.ttvideoengine.strategy.preload.PreloadSync$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$ss$ttvideoengine$source$Source$Type;

        static {
            int[] iArr = new int[Source.Type.values().length];
            $SwitchMap$com$ss$ttvideoengine$source$Source$Type = iArr;
            try {
                iArr[Source.Type.DIRECT_URL_SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$ss$ttvideoengine$source$Source$Type[Source.Type.VID_PLAY_AUTH_TOKEN_SOURCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$ss$ttvideoengine$source$Source$Type[Source.Type.VIDEO_MODEL_SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class PreloadCallback implements IPreLoaderItemCallBackListener {
        private final PreloadListener mPreloadListener;
        private final PreloaderVidItem mPreloaderVidItem;
        private final Resolution mResolution;
        private final String mVideoID;

        public PreloadCallback(String str, PreloadListener preloadListener) {
            this(str, preloadListener, null, null);
        }

        @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
        public void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
            VideoModel videoModel;
            if (preLoaderItemCallBackInfo == null) {
                return;
            }
            int key = preLoaderItemCallBackInfo.getKey();
            if (key == 2) {
                e.w(new StringBuilder("preload result success，videoID:"), this.mVideoID, PreloadSync.TAG);
                this.mPreloadListener.onResult(2, this.mVideoID);
                return;
            }
            if (key == 3) {
                e.w(new StringBuilder("preload result failed, videoID:"), this.mVideoID, PreloadSync.TAG);
                this.mPreloadListener.onResult(3, this.mVideoID);
                return;
            }
            if (key != 4) {
                if (key != 5) {
                    return;
                }
                e.w(new StringBuilder("preload result canceled, videoID:"), this.mVideoID, PreloadSync.TAG);
                this.mPreloadListener.onResult(5, this.mVideoID);
                return;
            }
            PreloaderVidItem preloaderVidItem = this.mPreloaderVidItem;
            if (preloaderVidItem == null || (videoModel = preLoaderItemCallBackInfo.fetchVideoModel) == null) {
                return;
            }
            preloaderVidItem.mResolution = TTVideoEngine.findDefaultResolution(videoModel, this.mResolution);
        }

        public PreloadCallback(String str, PreloadListener preloadListener, PreloaderVidItem preloaderVidItem, Resolution resolution) {
            this.mVideoID = str;
            this.mPreloadListener = preloadListener;
            this.mPreloaderVidItem = preloaderVidItem;
            this.mResolution = resolution;
        }
    }

    public PreloadSync(List<StrategySource> list, PreloadTaskFactory preloadTaskFactory, int i7) {
        ArrayList arrayList = new ArrayList();
        this.mStrategySources = arrayList;
        arrayList.addAll(list);
        this.mFactory = preloadTaskFactory == null ? DEFAULT_FACTORY : preloadTaskFactory;
        this.mPreloadSize = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResult$0(int i7, String str) {
        PreloadListener preloadListener = this.mListener;
        if (preloadListener != null) {
            preloadListener.onResult(i7, str);
        }
    }

    private void preload() {
        if (this.mStop || this.mStrategySources.size() <= 0) {
            return;
        }
        StrategySource strategySource = this.mStrategySources.get(0);
        if (strategySource == null) {
            preloadNext();
        } else {
            preload(strategySource);
        }
    }

    private void preloadNext() {
        if (this.mStrategySources.size() <= 0) {
            return;
        }
        this.mStrategySources.remove(0);
        preload();
    }

    @Override // com.ss.ttvideoengine.strategy.preload.PreloadListener
    public void onResult(int i7, String str) {
        preloadNext();
        StrategyManager.instance().runOnWorkThread(new j(this, i7, 5, str));
    }

    public void setListener(PreloadListener preloadListener) {
        this.mListener = preloadListener;
    }

    public void start() {
        preload();
    }

    public void stop() {
        this.mStop = true;
    }

    private void preload(StrategySource strategySource) {
        long j = ((long) this.mPreloadSize) * 1024;
        Source.Type type = strategySource.type();
        String strVid = strategySource.vid();
        int i7 = AnonymousClass2.$SwitchMap$com$ss$ttvideoengine$source$Source$Type[type.ordinal()];
        if (i7 == 1) {
            PreloaderURLItem preloaderURLItemCreateUrlItem = this.mFactory.createUrlItem((DirectUrlSource) strategySource, j);
            preloaderURLItemCreateUrlItem.setCallBackListener(new PreloadCallback(strVid, this));
            TTVideoEngine.addTask(preloaderURLItemCreateUrlItem);
            return;
        }
        if (i7 == 2) {
            VidPlayAuthTokenSource vidPlayAuthTokenSource = (VidPlayAuthTokenSource) strategySource;
            Resolution resolution = vidPlayAuthTokenSource.resolution();
            PreloaderVidItem preloaderVidItemCreateVidItem = this.mFactory.createVidItem(vidPlayAuthTokenSource, j);
            preloaderVidItemCreateVidItem.setCallBackListener(new PreloadCallback(strVid, this, preloaderVidItemCreateVidItem, resolution));
            TTVideoEngine.addTask(preloaderVidItemCreateVidItem);
            return;
        }
        if (i7 != 3) {
            return;
        }
        PreloaderVideoModelItem preloaderVideoModelItemCreateVideoModelItem = this.mFactory.createVideoModelItem((VideoModelSource) strategySource, j);
        preloaderVideoModelItemCreateVideoModelItem.setCallBackListener(new PreloadCallback(strVid, this));
        TTVideoEngine.addTask(preloaderVideoModelItemCreateVideoModelItem);
    }
}
