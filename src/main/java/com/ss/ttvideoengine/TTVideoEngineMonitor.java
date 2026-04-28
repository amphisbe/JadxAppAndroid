package com.ss.ttvideoengine;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.kwai.network.a.B;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import x0.C4584b;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public final class TTVideoEngineMonitor {
    private static final String ACTION_CROSSTALK_DIDHAPPEN = "com.bytedance.android.vodsdk.player.monitor.ACTION_CROSSTALK_DIDHAPPEN";
    private static final String ACTION_LIVE_PLAYER_PLAYING = "com.bytedance.android.livesdk.player.monitor.ACTION_LIVE_PLAYER_PLAYING";
    private static final String ACTION_LIVE_PLAYER_STOP_OR_RELEASE = "com.bytedance.android.livesdk.player.monitor.ACTION_LIVE_PLAYER_STOP_OR_RELEASE";
    private static final String TAG = "TTVideoEngineMonitor";
    private static volatile boolean enableCheck = false;
    private static volatile TTVideoEngineMonitor instance;
    private final Context mContext;
    private CrosstalkReceiver mCrosstalkReceiver;
    private Handler mainHandler;
    private HashMap<String, TTVideoEngineStateWrapper> allEngineWrapper = new HashMap<>();
    private int playingCount = 0;
    private HashMap<String, TTVideoEngineLivePlayerInfo> playingLivePLayerInfos = new HashMap<>();

    public class CrosstalkReceiver extends BroadcastReceiver {
        private CrosstalkReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            TTVideoEngineLivePlayerInfo tTVideoEngineLivePlayerInfo;
            boolean z3;
            if (!TTVideoEngineMonitor.enableCheck || intent == null || TextUtils.isEmpty(intent.getAction())) {
                return;
            }
            intent.getAction();
            String stringExtra = intent.getStringExtra("enginehash");
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            String action = intent.getAction();
            action.getClass();
            if (action.equals(TTVideoEngineMonitor.ACTION_LIVE_PLAYER_STOP_OR_RELEASE)) {
                synchronized (this) {
                    TTVideoEngineMonitor.this.playingLivePLayerInfos.remove(stringExtra);
                }
                return;
            }
            if (action.equals(TTVideoEngineMonitor.ACTION_LIVE_PLAYER_PLAYING)) {
                synchronized (this) {
                    tTVideoEngineLivePlayerInfo = (TTVideoEngineLivePlayerInfo) TTVideoEngineMonitor.this.playingLivePLayerInfos.get(stringExtra);
                }
                if (tTVideoEngineLivePlayerInfo != null) {
                    return;
                }
                String stringExtra2 = intent.getStringExtra(ITTVideoEngineEventSource.KEY_TAG);
                String stringExtra3 = intent.getStringExtra(ITTVideoEngineEventSource.KEY_SUBTAG);
                TTVideoEngineLivePlayerInfo tTVideoEngineLivePlayerInfo2 = TTVideoEngineMonitor.this.new TTVideoEngineLivePlayerInfo();
                if (!TextUtils.isEmpty(stringExtra2)) {
                    tTVideoEngineLivePlayerInfo2.mTag = stringExtra2;
                }
                if (!TextUtils.isEmpty(stringExtra3)) {
                    tTVideoEngineLivePlayerInfo2.mSubTag = stringExtra3;
                }
                synchronized (this) {
                    TTVideoEngineMonitor.this.playingLivePLayerInfos.put(stringExtra, tTVideoEngineLivePlayerInfo2);
                    z3 = TTVideoEngineMonitor.this.playingCount + TTVideoEngineMonitor.this.playingLivePLayerInfos.size() >= 2;
                }
                if (z3) {
                    TTVideoEngineMonitor.this.postRunCrosstalkCheck();
                }
            }
        }
    }

    public final class TTVideoEngineLivePlayerInfo {
        public String mTag = "";
        public String mSubTag = "";

        public TTVideoEngineLivePlayerInfo() {
        }
    }

    public final class TTVideoEngineStateWrapper {
        private boolean hasSetPlaying = false;
        private WeakReference<TTVideoEngine> weakVideoEngine;

        public TTVideoEngineStateWrapper(TTVideoEngine tTVideoEngine) {
            this.weakVideoEngine = null;
            this.weakVideoEngine = new WeakReference<>(tTVideoEngine);
        }
    }

    private TTVideoEngineMonitor(Context context) {
        this.mContext = context.getApplicationContext();
        start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void crosstalkCheck() {
        ArrayList<TTVideoEngine> arrayList;
        boolean z3;
        HashMap<String, TTVideoEngineLivePlayerInfo> map;
        boolean z7;
        boolean z10;
        boolean z11;
        ArrayList<TTVideoEngine> arrayList2;
        synchronized (this) {
            try {
                int size = this.playingLivePLayerInfos.size();
                int i7 = this.playingCount;
                arrayList = null;
                z3 = false;
                if (i7 + size >= 2) {
                    if (i7 > 0) {
                        arrayList2 = new ArrayList<>();
                        ArrayList arrayList3 = new ArrayList();
                        for (String str : this.allEngineWrapper.keySet()) {
                            TTVideoEngineStateWrapper tTVideoEngineStateWrapper = this.allEngineWrapper.get(str);
                            if (tTVideoEngineStateWrapper != null) {
                                TTVideoEngine tTVideoEngine = (TTVideoEngine) tTVideoEngineStateWrapper.weakVideoEngine.get();
                                if (tTVideoEngine == null) {
                                    arrayList3.add(str);
                                } else if (tTVideoEngineStateWrapper.hasSetPlaying) {
                                    arrayList2.add(tTVideoEngine);
                                }
                            }
                        }
                        if (arrayList3.size() > 0) {
                            Iterator it = arrayList3.iterator();
                            while (it.hasNext()) {
                                this.allEngineWrapper.remove((String) it.next());
                            }
                        }
                        z10 = true;
                    } else {
                        arrayList2 = null;
                        z10 = false;
                    }
                    if (size > 0) {
                        z11 = true;
                        map = new HashMap<>(this.playingLivePLayerInfos);
                        arrayList = arrayList2;
                        z7 = true;
                    } else {
                        map = null;
                        z11 = false;
                        arrayList = arrayList2;
                        z7 = true;
                    }
                } else {
                    map = null;
                    z7 = false;
                    z10 = false;
                    z11 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z7) {
            if ((arrayList != null ? arrayList.size() : 0) + (map != null ? map.size() : 0) < 2) {
                return;
            }
            if (arrayList == null || arrayList.size() <= 0) {
                z10 = false;
            }
            if (map == null || map.size() <= 0) {
                z11 = false;
            }
            ArrayList arrayList4 = new ArrayList();
            if (z10 && arrayList != null && arrayList.size() > 0) {
                Iterator<TTVideoEngine> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ArrayList<HashMap<String, Object>> arrayListCrosstalkHappen = it2.next().crosstalkHappen(arrayList, map);
                    if (z11 && !z3 && arrayListCrosstalkHappen != null && arrayListCrosstalkHappen.size() > 0) {
                        arrayList4.addAll(arrayListCrosstalkHappen);
                        z3 = true;
                    }
                }
            }
            if (!z11 || map == null || map.size() <= 0) {
                return;
            }
            for (String str2 : map.keySet()) {
                TTVideoEngineLivePlayerInfo tTVideoEngineLivePlayerInfo = map.get(str2);
                if (tTVideoEngineLivePlayerInfo != null) {
                    arrayList4.add(generateCrosstalkMap(tTVideoEngineLivePlayerInfo.mTag, tTVideoEngineLivePlayerInfo.mSubTag, 1, str2));
                }
            }
            String strGenerateCrosstalkCallbackStr = generateCrosstalkCallbackStr(arrayList4);
            if (TextUtils.isEmpty(strGenerateCrosstalkCallbackStr)) {
                return;
            }
            Intent intent = new Intent(ACTION_CROSSTALK_DIDHAPPEN);
            intent.putExtra("crosstalk_info_list", strGenerateCrosstalkCallbackStr);
            try {
                C4584b.a(this.mContext).c(intent);
            } catch (Exception e2) {
                TTVideoEngineLog.w(TAG, e2.getMessage());
            }
        }
    }

    @Keep
    public static void enableCrosstalkCheck(Context context, boolean z3) {
        enableCheck = z3;
        getInstance(context);
    }

    @Nullable
    private static String generateCrosstalkCallbackStr(ArrayList<HashMap<String, Object>> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        try {
            return new JSONArray((Collection) arrayList).toString();
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private static HashMap<String, Object> generateCrosstalkMap(String str, String str2, int i7, String str3) {
        HashMap<String, Object> map = new HashMap<>();
        if (!TextUtils.isEmpty(str)) {
            map.put(ITTVideoEngineEventSource.KEY_TAG, str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put(ITTVideoEngineEventSource.KEY_SUBTAG, str2);
        }
        map.put("islive", Integer.valueOf(i7));
        if (!TextUtils.isEmpty(str3)) {
            map.put("enginehash", str3);
        }
        return map;
    }

    @Keep
    public static TTVideoEngineMonitor getInstance(Context context) {
        if (instance == null) {
            synchronized (TTVideoEngineMonitor.class) {
                try {
                    if (instance == null) {
                        instance = new TTVideoEngineMonitor(context);
                        TTVideoEngineLog.i(TAG, "Construct TTVideoEngineMonitor");
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void postRunCrosstalkCheck() {
        try {
            if (this.mainHandler == null) {
                this.mainHandler = new Handler(Looper.getMainLooper());
            }
            this.mainHandler.postDelayed(new B(this, 8), 100L);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void registerBroadcastReceiver(Context context) {
        IntentFilter intentFilter = new IntentFilter(ACTION_LIVE_PLAYER_PLAYING);
        intentFilter.addAction(ACTION_LIVE_PLAYER_STOP_OR_RELEASE);
        this.mCrosstalkReceiver = new CrosstalkReceiver();
        C4584b.a(context).b(this.mCrosstalkReceiver, intentFilter);
    }

    private void unregisterBroadcastReceiver(Context context) {
        if (this.mCrosstalkReceiver != null) {
            try {
                C4584b.a(context).d(this.mCrosstalkReceiver);
            } catch (Exception e2) {
                TTVideoEngineLog.w(TAG, e2.getMessage());
            }
            this.mCrosstalkReceiver = null;
        }
    }

    public void engineStateChange(int i7, boolean z3) {
        if (TTVideoEngine.sEngineCrosstalkCheck) {
            boolean z7 = false;
            if (!z3) {
                synchronized (this) {
                    try {
                        TTVideoEngineStateWrapper tTVideoEngineStateWrapper = this.allEngineWrapper.get(i7 + "");
                        if (tTVideoEngineStateWrapper != null && tTVideoEngineStateWrapper.hasSetPlaying) {
                            tTVideoEngineStateWrapper.hasSetPlaying = false;
                            this.playingCount--;
                        }
                    } finally {
                    }
                }
                return;
            }
            synchronized (this) {
                try {
                    TTVideoEngineStateWrapper tTVideoEngineStateWrapper2 = this.allEngineWrapper.get(i7 + "");
                    if (tTVideoEngineStateWrapper2 != null && !tTVideoEngineStateWrapper2.hasSetPlaying) {
                        tTVideoEngineStateWrapper2.hasSetPlaying = true;
                        this.playingCount++;
                        if (this.playingCount + this.playingLivePLayerInfos.size() >= 2) {
                            z7 = true;
                        }
                    }
                } finally {
                }
            }
            if (z7) {
                postRunCrosstalkCheck();
            }
        }
    }

    public void start() {
        if (enableCheck && this.mCrosstalkReceiver == null) {
            registerBroadcastReceiver(this.mContext);
        }
    }

    public void startObserve(int i7, TTVideoEngine tTVideoEngine) {
        if (tTVideoEngine == null) {
            return;
        }
        TTVideoEngineStateWrapper tTVideoEngineStateWrapper = new TTVideoEngineStateWrapper(tTVideoEngine);
        synchronized (this) {
            this.allEngineWrapper.put(i7 + "", tTVideoEngineStateWrapper);
        }
    }

    public void stop() {
        unregisterBroadcastReceiver(this.mContext);
    }

    public void stopObserve(int i7) {
        synchronized (this) {
            this.allEngineWrapper.remove(i7 + "");
        }
    }
}
