package com.ss.ttvideoengine;

import android.content.Context;
import android.os.Looper;
import com.kwai.network.a.B;
import com.ss.ttvideoengine.utils.EngineThreadPool;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class TTVideoEnginePool {
    private static final String TAG = "TTVideoEnginePool";
    private static volatile TTVideoEnginePool instance;
    public final int CORE_POOL_SIZE_UPPER_LIMIT = 0;
    private AtomicInteger corePoolSizeUpperLimit = new AtomicInteger(2);
    private Queue<TTVideoEngine> corePool = new LinkedBlockingQueue();
    private Set<TTVideoEngine> resetingEngines = new HashSet();
    private int refreshingEnginesCount = 0;
    private WeakHashMap<TTVideoEngine, Integer> weakHashOfEngineInUse = new WeakHashMap<>();

    private TTVideoEnginePool() {
    }

    public static TTVideoEnginePool getInstance() {
        if (instance == null) {
            synchronized (TTVideoEnginePool.class) {
                try {
                    if (instance == null) {
                        instance = new TTVideoEnginePool();
                        TTVideoEngineLog.i(TAG, "Construct TTVideoEnginePool");
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public synchronized void doReleaseCoreEnginesAndCodecAsync() {
        while (true) {
            try {
                if (this.resetingEngines.isEmpty() && this.refreshingEnginesCount == 0) {
                    break;
                }
                try {
                    TTVideoEngineLog.i(TAG, "releaseCoreEnginesAndCodecAsync thread enters wait mode. Current resetingEngines.size = " + this.resetingEngines.size() + ", refreshingEnginesCount = " + this.refreshingEnginesCount);
                    wait();
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            } catch (Throwable th) {
                throw th;
            }
            throw th;
        }
        int size = this.corePool.size();
        String str = "";
        if (this.corePool.isEmpty()) {
            str = "can not close codecpool because corePool is null";
        } else {
            while (!this.corePool.isEmpty()) {
                TTVideoEngine tTVideoEnginePoll = this.corePool.poll();
                if (this.corePool.isEmpty()) {
                    if (!this.weakHashOfEngineInUse.isEmpty()) {
                        str = "do not close codecpool because weakHashOfEngineInUse is not Empty!";
                    } else if (tTVideoEnginePoll != null) {
                        tTVideoEnginePoll.setIntOption(985, 1);
                        str = "do close codecpool!";
                    }
                }
                if (tTVideoEnginePoll != null) {
                    tTVideoEnginePoll.release();
                }
            }
        }
        TTVideoEngineLog.i(TAG, "releaseCoreEnginesAndCodecAsync finished, corePool.size:" + size + " -> 0, " + str);
    }

    public TTVideoEngine getEngine(Context context, int i7) {
        return getEngine(context, i7, null);
    }

    public int getIntStatus(int i7) {
        if (i7 != 0) {
            return 0;
        }
        return this.corePoolSizeUpperLimit.get();
    }

    public void giveBackEngine(TTVideoEngine tTVideoEngine) {
        if (tTVideoEngine == null) {
            return;
        }
        if (!tTVideoEngine.isPlayerType(0)) {
            TTVideoEngineLog.i(TAG, "giveBackEngine , Engine:" + tTVideoEngine + " released directly, do not manage in Enginepool! ");
            tTVideoEngine.release();
            this.weakHashOfEngineInUse.remove(tTVideoEngine);
            return;
        }
        TTVideoEngineLog.i(TAG, "giveBackEngine Enter， Engine:" + tTVideoEngine);
        synchronized (this) {
            if (this.resetingEngines.contains(tTVideoEngine) || this.corePool.contains(tTVideoEngine) || 5 == tTVideoEngine.getIntOption(57)) {
                TTVideoEngineLog.i(TAG, "giveBackEngine got canceled! because the engine has already been giveback before! Engine:" + tTVideoEngine);
            } else {
                this.resetingEngines.add(tTVideoEngine);
                tTVideoEngine.resetByPoolSyncPart();
                TTVideoEngineLog.i(TAG, "giveBackEngine，before engine.resetByPoolEngine:" + tTVideoEngine);
                tTVideoEngine.resetByPool();
            }
        }
    }

    public void releaseCoreEngines() {
        synchronized (this) {
            try {
                int size = this.corePool.size();
                while (!this.corePool.isEmpty()) {
                    TTVideoEngine tTVideoEnginePoll = this.corePool.poll();
                    if (tTVideoEnginePoll != null) {
                        tTVideoEnginePoll.release();
                    }
                }
                TTVideoEngineLog.i(TAG, "releaseCoreEngines finished, corePool.size:" + size + " -> 0");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void releaseCoreEnginesAndCodecAsync() {
        EngineThreadPool.addExecuteTask(new B(this, 9));
    }

    public void resetFinish(TTVideoEngine tTVideoEngine) {
        boolean z3;
        int size;
        TTVideoEngineLog.i(TAG, "giveBackEngine resetFinish Enter, Engine:" + tTVideoEngine + ", curLooper:" + Looper.myLooper() + ", corePool.size = " + this.corePool.size());
        synchronized (this) {
            try {
                z3 = true;
                if (this.corePool.size() < this.corePoolSizeUpperLimit.get()) {
                    if (this.corePool.offer(tTVideoEngine)) {
                        TTVideoEngineLog.i(TAG, "giveBackEngine Engine:" + tTVideoEngine + " give back to corePool");
                        z3 = false;
                    } else {
                        TTVideoEngineLog.i(TAG, "giveBackEngine Engine:" + tTVideoEngine + " , Warning:give back to corePool failed!");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z3) {
            TTVideoEngineLog.d(TAG, "giveBackEngine Engine:" + tTVideoEngine + " need release");
            tTVideoEngine.release();
            TTVideoEngineLog.i(TAG, "giveBackEngine Engine:" + tTVideoEngine + " released by TTVideoEnginePool");
        }
        synchronized (this) {
            TTVideoEngineLog.d(TAG, "giveBackEngine Engine:" + tTVideoEngine + " remove...");
            this.weakHashOfEngineInUse.remove(tTVideoEngine);
            size = this.weakHashOfEngineInUse.size();
            this.resetingEngines.remove(tTVideoEngine);
            notify();
        }
        TTVideoEngineLog.i(TAG, "giveBackEngine resetFinish End, Engine:" + tTVideoEngine + ", corePool.size = " + this.corePool.size() + ", countOfEngineInUse:" + size);
    }

    public void setCorePoolSizeUpperLimit(int i7) {
        this.corePoolSizeUpperLimit.set(i7);
        TTVideoEngineLog.i(TAG, "setCorePoolSizeUpperLimit, size:" + i7);
    }

    public TTVideoEngine getEngine(Context context, int i7, Map map) {
        int size;
        TTVideoEngine tTVideoEnginePoll;
        String str;
        int size2;
        if (i7 != 0) {
            TTVideoEngine tTVideoEngine = new TTVideoEngine(context, i7, map);
            TTVideoEngineLog.i(TAG, "getEngine finished, Engine:" + tTVideoEngine + " ,Type is :" + i7 + " , do not manage in Enginepool! ");
            return tTVideoEngine;
        }
        String str2 = map != null ? "params is not null, " : "params is null, ";
        synchronized (this) {
            size = this.corePool.size();
            tTVideoEnginePoll = this.corePool.poll();
            this.refreshingEnginesCount++;
        }
        if (tTVideoEnginePoll != null) {
            tTVideoEnginePoll.refreshEnginePara(context, i7, map);
            tTVideoEnginePoll.setStringOption(1205, "get existing from EnginePool");
            str = "get an existing Engine from corePool";
        } else {
            tTVideoEnginePoll = new TTVideoEngine(context, i7, map);
            tTVideoEnginePoll.setStringOption(1205, "new by EnginePool");
            str = "create a new Engine by TTVideoEnginePool";
        }
        synchronized (this) {
            this.weakHashOfEngineInUse.put(tTVideoEnginePoll, 0);
            size2 = this.weakHashOfEngineInUse.size();
            this.refreshingEnginesCount--;
            notify();
        }
        tTVideoEnginePoll.setIntOption(1206, this.corePoolSizeUpperLimit.get());
        tTVideoEnginePoll.setIntOption(1207, size);
        tTVideoEnginePoll.setIntOption(1208, size2);
        TTVideoEngineLog.i(TAG, "getEngine finished, " + str2 + str + ", Engine:  " + tTVideoEnginePoll + ", corePool.size = " + this.corePool.size() + ", countOfEngineInUse:" + size2);
        return tTVideoEnginePoll;
    }
}
