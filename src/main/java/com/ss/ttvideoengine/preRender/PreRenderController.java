package com.ss.ttvideoengine.preRender;

import A0.j;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import c0.RunnableC1022d;
import com.kwai.network.a.B;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.source.Source;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public class PreRenderController implements PreRenderTriggerListener, VideoEngineCallback {
    private static final int STATE_CHECK = 1;
    private static final int STATE_ERROR = 4;
    private static final int STATE_FINISH = 3;
    private static final int STATE_PRERENDER = 2;
    private static final int STATE_STOP = 0;
    private static final String TAG = "PreRender_Controller";
    private final PreRenderAlgorithm mAlgorithm;
    private final EngineFactory mEngineFactory;
    private PreRenderListener mListener;
    private TTVideoEngine mPreRenderEngine;
    private Source mPreRenderSource;
    private int mState;
    private final String mTraceId;

    public PreRenderController(@NonNull EngineFactory engineFactory) {
        this(engineFactory, new PreRenderAlgorithmDefault());
    }

    private void callbackError(int i7, Error error) {
        StringBuilder sb2 = new StringBuilder();
        AbstractC3879d.u(i7, this.mTraceId, " prerender error errorType:", "， error:", sb2);
        sb2.append(error);
        TTVideoEngineLog.d(TAG, sb2.toString());
        this.mAlgorithm.stop();
        this.mState = 4;
        runOnMainThread(new j(this, i7, 4, error));
    }

    private void callbackPreRenderStart() {
        runOnMainThread(new B(this, 12));
    }

    private void callbackSuccess(TTVideoEngine tTVideoEngine) {
        TTVideoEngineLog.d(TAG, this.mTraceId + " prerender success engine:" + tTVideoEngine);
        this.mAlgorithm.stop();
        this.mState = 3;
        runOnMainThread(new RunnableC1022d(24, this, tTVideoEngine));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callbackError$2(int i7, Error error) {
        PreRenderListener preRenderListener = this.mListener;
        if (preRenderListener != null) {
            preRenderListener.onPreRenderError(this.mPreRenderEngine, this.mPreRenderSource, i7, error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callbackPreRenderStart$0() {
        PreRenderListener preRenderListener = this.mListener;
        if (preRenderListener != null) {
            preRenderListener.onPreRenderStart(this.mPreRenderEngine, this.mPreRenderSource);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callbackSuccess$1(TTVideoEngine tTVideoEngine) {
        PreRenderListener preRenderListener = this.mListener;
        if (preRenderListener != null) {
            preRenderListener.onPreRenderSuccess(tTVideoEngine, this.mPreRenderSource);
        }
    }

    private void runOnMainThread(Runnable runnable) {
        Looper mainLooper = Looper.getMainLooper();
        if (Looper.myLooper() == mainLooper) {
            runnable.run();
        } else {
            new Handler(mainLooper).post(runnable);
        }
    }

    private void startPreRender() {
        TTVideoEngineLog.d(TAG, this.mTraceId + " startPreRender");
        TTVideoEngine tTVideoEngine = this.mPreRenderEngine;
        if (tTVideoEngine != null && tTVideoEngine.isPrepared()) {
            callbackSuccess(this.mPreRenderEngine);
            return;
        }
        if (this.mPreRenderEngine == null) {
            this.mPreRenderEngine = this.mEngineFactory.createEngine(this.mPreRenderSource);
        }
        TTVideoEngine tTVideoEngine2 = this.mPreRenderEngine;
        if (tTVideoEngine2 == null) {
            callbackError(2, null);
            return;
        }
        tTVideoEngine2.setAutoRangeRead(2, this.mAlgorithm.getAutoRange());
        this.mPreRenderEngine.addVideoEngineCallback(this);
        this.mPreRenderEngine.prepare();
        callbackPreRenderStart();
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public void onError(Error error) {
        TTVideoEngine tTVideoEngine = this.mPreRenderEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.removeVideoEngineCallback(this);
        }
        callbackError(3, error);
    }

    @Override // com.ss.ttvideoengine.preRender.PreRenderTriggerListener
    public synchronized void onPausePreRender() {
        TTVideoEngine tTVideoEngine = this.mPreRenderEngine;
        if (tTVideoEngine != null && !tTVideoEngine.isPrepared()) {
            TTVideoEngineLog.d(TAG, this.mTraceId + " pausePreRender");
            PreRenderListener preRenderListener = this.mListener;
            if (preRenderListener == null) {
                return;
            }
            if (preRenderListener.onPreRenderPause(this.mPreRenderEngine, this.mPreRenderSource)) {
                this.mState = 1;
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public void onPrepared(TTVideoEngine tTVideoEngine) {
        tTVideoEngine.removeVideoEngineCallback(this);
        callbackSuccess(tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.preRender.PreRenderTriggerListener
    public synchronized void onTriggerPreRender() {
        if (this.mState != 1) {
            return;
        }
        this.mState = 2;
        startPreRender();
    }

    public void setListener(PreRenderListener preRenderListener) {
        this.mListener = preRenderListener;
    }

    public void setSource(Source source) {
        this.mPreRenderSource = source;
    }

    public synchronized boolean start() {
        TTVideoEngineLog.d(TAG, this.mTraceId + " start");
        int i7 = this.mState;
        if (i7 != 1 && i7 != 2) {
            Source source = this.mPreRenderSource;
            if (source == null) {
                callbackError(1, null);
                return false;
            }
            this.mState = 1;
            this.mAlgorithm.shouldStartPreRender(source, this);
            return true;
        }
        callbackError(0, null);
        return false;
    }

    public synchronized void stop() {
        try {
            TTVideoEngineLog.d(TAG, this.mTraceId + " stop");
            this.mState = 0;
            this.mPreRenderSource = null;
            TTVideoEngine tTVideoEngine = this.mPreRenderEngine;
            if (tTVideoEngine != null) {
                tTVideoEngine.removeVideoEngineCallback(this);
            }
            this.mPreRenderEngine = null;
            this.mAlgorithm.stop();
        } catch (Throwable th) {
            throw th;
        }
    }

    public PreRenderController(@NonNull EngineFactory engineFactory, @NonNull PreRenderAlgorithm preRenderAlgorithm) {
        this.mTraceId = "@" + hashCode();
        this.mState = 0;
        this.mEngineFactory = engineFactory;
        this.mAlgorithm = preRenderAlgorithm;
    }
}
