package com.ss.ttvideoengine.preRender;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.source.Source;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes4.dex */
public class PlayListManager {
    private static final String TAG = "PlayListManager";
    private int mCurPlayIndex;
    private int mCurPrerenderIndex;
    private EngineFactory mEngineFactory;
    private HashMap<String, TTVideoEngine> mEngineHashMap;
    private final ReentrantReadWriteLock mLock = new ReentrantReadWriteLock(false);
    private PreRenderController mPreRenderController;
    private PreRenderListener mPreRenderListener;
    private int mSize;

    @Nullable
    private ArrayList<Source> mSources;

    public class MyPrerenderListener implements PreRenderListener {
        public MyPrerenderListener() {
        }

        @Override // com.ss.ttvideoengine.preRender.PreRenderListener
        public void onPreRenderError(TTVideoEngine tTVideoEngine, Source source, int i7, Error error) {
            TTVideoEngineLog.e(PlayListManager.TAG, "onPreRenderError, engine = " + tTVideoEngine + ", errorType = " + i7 + ", error = " + error);
            PlayListManager.this.mLock.writeLock().lock();
            if (tTVideoEngine != null) {
                tTVideoEngine.releaseAsync();
            }
            if (PlayListManager.this.mSources != null && source != null && PlayListManager.this.findIndexOfSource(source) == PlayListManager.this.mCurPrerenderIndex) {
                PlayListManager.this.mPreRenderController.stop();
            }
            if (i7 == 3 && source != null) {
                PlayListManager.this.mEngineHashMap.remove(source.vid());
            }
            PlayListManager.this.mLock.writeLock().unlock();
        }

        @Override // com.ss.ttvideoengine.preRender.PreRenderListener
        public boolean onPreRenderPause(TTVideoEngine tTVideoEngine, Source source) {
            if (source == null) {
                return false;
            }
            TTVideoEngineLog.d(PlayListManager.TAG, "onPreRenderPause, engine = " + tTVideoEngine + ", vid = " + source.vid());
            return false;
        }

        @Override // com.ss.ttvideoengine.preRender.PreRenderListener
        public void onPreRenderStart(TTVideoEngine tTVideoEngine, Source source) {
            if (source == null) {
                return;
            }
            TTVideoEngineLog.d(PlayListManager.TAG, "onPrerenderStart, engine = " + tTVideoEngine + ", vid = " + source.vid());
        }

        @Override // com.ss.ttvideoengine.preRender.PreRenderListener
        public void onPreRenderSuccess(TTVideoEngine tTVideoEngine, Source source) {
            if (source == null) {
                return;
            }
            TTVideoEngineLog.i(PlayListManager.TAG, "onPreRenderSuccess, engine = " + tTVideoEngine + ", vid = " + source.vid());
            PlayListManager.this.mLock.readLock().lock();
            if (PlayListManager.this.mSources != null && PlayListManager.this.findIndexOfSource(source) == PlayListManager.this.mCurPrerenderIndex) {
                PlayListManager.this.mEngineHashMap.put(source.vid(), tTVideoEngine);
                PlayListManager.this.mPreRenderController.stop();
            }
            PlayListManager.this.mLock.readLock().unlock();
        }
    }

    public PlayListManager(@NonNull EngineFactory engineFactory) {
        init(engineFactory, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int findIndexOfSource(Source source) {
        int i7 = -1;
        if (source == null) {
            return -1;
        }
        this.mLock.readLock().lock();
        if (this.mSources != null) {
            String strVid = source.vid();
            int i9 = 0;
            while (true) {
                if (i9 >= this.mSources.size()) {
                    break;
                }
                if (this.mSources.get(i9).vid().equals(strVid)) {
                    i7 = i9;
                    break;
                }
                i9++;
            }
        }
        this.mLock.readLock().unlock();
        return i7;
    }

    private void init(@NonNull EngineFactory engineFactory, @Nullable PreRenderAlgorithm preRenderAlgorithm) {
        this.mEngineFactory = engineFactory;
        if (preRenderAlgorithm == null) {
            this.mPreRenderController = new PreRenderController(engineFactory);
        } else {
            this.mPreRenderController = new PreRenderController(engineFactory, preRenderAlgorithm);
        }
        this.mEngineHashMap = new HashMap<>();
        MyPrerenderListener myPrerenderListener = new MyPrerenderListener();
        this.mPreRenderListener = myPrerenderListener;
        this.mPreRenderController.setListener(myPrerenderListener);
    }

    public void addList(ArrayList<Source> arrayList) {
        this.mLock.writeLock().lock();
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList<Source> arrayList2 = this.mSources;
            if (arrayList2 == null) {
                this.mSources = arrayList;
            } else {
                arrayList2.addAll(arrayList);
            }
            this.mSize = this.mSources.size();
        }
        this.mLock.writeLock().unlock();
    }

    public void clear() {
        this.mLock.writeLock().lock();
        this.mSources = null;
        this.mSize = 0;
        this.mCurPlayIndex = 0;
        this.mCurPrerenderIndex = 0;
        Iterator<String> it = this.mEngineHashMap.keySet().iterator();
        while (it.hasNext()) {
            TTVideoEngine tTVideoEngine = this.mEngineHashMap.get(it.next());
            if (tTVideoEngine != null) {
                tTVideoEngine.releaseAsync();
            }
        }
        this.mEngineHashMap.clear();
        this.mLock.writeLock().unlock();
    }

    @Nullable
    public TTVideoEngine getCurrentEngine() {
        TTVideoEngine tTVideoEngineRemove;
        ArrayList<Source> arrayList;
        this.mLock.readLock().lock();
        ArrayList<Source> arrayList2 = this.mSources;
        if (arrayList2 != null) {
            tTVideoEngineRemove = this.mEngineHashMap.remove(arrayList2.get(this.mCurPlayIndex).vid());
            if (tTVideoEngineRemove != null) {
                TTVideoEngineLog.i(TAG, "get engine from prerender map, engine = " + tTVideoEngineRemove);
            }
        } else {
            tTVideoEngineRemove = null;
        }
        this.mLock.readLock().unlock();
        if (tTVideoEngineRemove != null || (arrayList = this.mSources) == null) {
            return tTVideoEngineRemove;
        }
        TTVideoEngine tTVideoEngineCreateEngine = this.mEngineFactory.createEngine(arrayList.get(this.mCurPlayIndex));
        TTVideoEngineLog.i(TAG, "get engine from factory, engine = " + tTVideoEngineCreateEngine);
        return tTVideoEngineCreateEngine;
    }

    @Nullable
    public Source getCurrentSource() {
        int i7;
        this.mLock.readLock().lock();
        ArrayList<Source> arrayList = this.mSources;
        Source source = (arrayList == null || (i7 = this.mCurPlayIndex) >= this.mSize) ? null : arrayList.get(i7);
        this.mLock.readLock().unlock();
        return source;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ss.ttvideoengine.source.Source getNextSource() {
        /*
            r4 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r4.mLock
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r0.readLock()
            r0.lock()
            java.util.ArrayList<com.ss.ttvideoengine.source.Source> r0 = r4.mSources
            if (r0 == 0) goto L1e
            int r1 = r4.mCurPlayIndex
            int r2 = r1 + 1
            int r3 = r4.mSize
            if (r2 >= r3) goto L1e
            int r1 = r1 + 1
            java.lang.Object r0 = r0.get(r1)
            com.ss.ttvideoengine.source.Source r0 = (com.ss.ttvideoengine.source.Source) r0
            goto L1f
        L1e:
            r0 = 0
        L1f:
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r4.mLock
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r1 = r1.readLock()
            r1.unlock()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.preRender.PlayListManager.getNextSource():com.ss.ttvideoengine.source.Source");
    }

    public void setCurrentSource(@Nullable Source source) {
        e.C(new StringBuilder("set current source, vid = "), source == null ? "null" : source.vid(), TAG);
        this.mPreRenderController.stop();
        this.mLock.writeLock().lock();
        boolean z3 = false;
        if (this.mSources != null) {
            if (source != null) {
                int iFindIndexOfSource = findIndexOfSource(source);
                if (iFindIndexOfSource >= 0) {
                    this.mCurPlayIndex = iFindIndexOfSource;
                    this.mCurPrerenderIndex = iFindIndexOfSource + 1;
                }
            } else {
                this.mCurPlayIndex = 0;
                this.mCurPrerenderIndex = 0;
            }
            int i7 = this.mCurPrerenderIndex;
            if (i7 < this.mSize) {
                Source source2 = this.mSources.get(i7);
                if (!this.mEngineHashMap.containsKey(source2.vid())) {
                    this.mPreRenderController.setSource(source2);
                    z3 = true;
                }
            }
        }
        this.mLock.writeLock().unlock();
        if (z3) {
            this.mPreRenderController.start();
        }
    }

    public void setList(ArrayList<Source> arrayList) {
        this.mLock.writeLock().lock();
        this.mSources = arrayList;
        this.mSize = arrayList == null ? 0 : arrayList.size();
        this.mCurPlayIndex = 0;
        this.mCurPrerenderIndex = 0;
        this.mLock.writeLock().unlock();
    }

    public PlayListManager(@NonNull EngineFactory engineFactory, @NonNull PreRenderAlgorithm preRenderAlgorithm) {
        init(engineFactory, preRenderAlgorithm);
    }
}
