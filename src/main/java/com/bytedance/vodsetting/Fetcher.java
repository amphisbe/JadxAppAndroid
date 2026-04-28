package com.bytedance.vodsetting;

import Z1.a;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.vodsetting.Module;
import com.bytedance.vodsetting.NetInterface;
import com.just.agentweb.DefaultWebClient;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import m.AbstractC3879d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class Fetcher {
    static final int InvalidHostCode = -998;
    static final int InvalidJsonCode = -997;
    static final int InvalidNetClient = -996;
    static final int OverRetryTimesCode = -999;
    static final int SuccessCode = 0;
    private static final String TAG = "Fetcher";
    private final Context mContext;
    private final FetcherListener mListener;
    private NetInterface mNetInterface;
    private int mMaxRetryTimes = 10;
    private boolean mOpenDebug = false;
    private int mFetchInterval = 86400;
    private long mConfigVersion = 0;
    private final int mRetryDelay = 5;
    private int mMaxFetchTimes = 100;
    private int mFetchVideoRetryTimes = 0;
    private long mLastFetchTime = 0;
    private long mFetchCount = 0;

    public Fetcher(Context context, FetcherListener fetcherListener) {
        this.mContext = context;
        this.mListener = fetcherListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void delayFetch(final String str, final String str2, long j) {
        Log.v(TAG, "retry fetch, count = " + this.mFetchCount);
        if (this.mFetchVideoRetryTimes <= this.mMaxRetryTimes) {
            new Timer().schedule(new TimerTask() { // from class: com.bytedance.vodsetting.Fetcher.2
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    Fetcher.this.startFetch(str, str2);
                }
            }, j * 1000);
            return;
        }
        StringBuilder sbK = e.k("fetch fail, module = ", str, ", retry times = ");
        sbK.append(this.mFetchVideoRetryTimes);
        Log.v(TAG, sbK.toString());
        FetcherListener fetcherListener = this.mListener;
        if (fetcherListener != null) {
            fetcherListener.onResult(-999, "fetch fail. try times = " + this.mFetchVideoRetryTimes + ", max = " + this.mMaxRetryTimes, null);
        }
        this.mFetchVideoRetryTimes = 0;
    }

    private void fetchIfNeeded(String str, String str2) {
        Log.v(TAG, a.l("try to fetch, module = ", str));
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.mLastFetchTime;
        if (j < 1 || jCurrentTimeMillis - j >= ((long) this.mFetchInterval) * 1000) {
            startFetch(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startFetch(final String str, final String str2) {
        int i7 = this.mMaxFetchTimes;
        if (i7 > 0 && this.mFetchCount > i7) {
            Log.v(TAG, "fetch reach max count, maxFetchTimes = " + this.mMaxFetchTimes);
            return;
        }
        long j = this.mFetchCount;
        if (j >= Long.MAX_VALUE) {
            this.mFetchCount = 1L;
        } else {
            this.mFetchCount = j + 1;
        }
        StringBuilder sbK = e.k("start to fetch, module = ", str, ", fetch count = ");
        sbK.append(this.mFetchCount);
        Log.v(TAG, sbK.toString());
        if (this.mNetInterface == null) {
            FetcherListener fetcherListener = this.mListener;
            if (fetcherListener != null) {
                fetcherListener.onResult(InvalidNetClient, "netClient is null", null);
                return;
            }
            return;
        }
        String host = ConfigEnv.getHost(ConfigEnv.getRegion());
        if (TextUtils.isEmpty(host)) {
            Log.e(TAG, "get host is null");
            FetcherListener fetcherListener2 = this.mListener;
            if (fetcherListener2 != null) {
                fetcherListener2.onResult(-998, "host is null", null);
                return;
            }
            return;
        }
        this.mFetchVideoRetryTimes++;
        HashMap map = new HashMap();
        map.put("caller_name", Utils.getCallerName());
        map.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICEPLATFORM, "android");
        map.put(TTVideoEngineInterface.PLAY_API_KEY_OSVERSION, Utils.getSystemVersion());
        map.put("os_api", String.valueOf(Utils.getSDKVersion()));
        map.put(Module.CommonKey.ConfigVersion, "" + this.mConfigVersion);
        if (!map.containsKey("device_brand")) {
            map.put("device_brand", Utils.getDeviceBrand());
        }
        if (!map.containsKey(TTVideoEngineInterface.PLAY_API_KEY_DEVICETYPE)) {
            map.put(TTVideoEngineInterface.PLAY_API_KEY_DEVICETYPE, Utils.getDeviceModel().toLowerCase());
        }
        if (!TextUtils.isEmpty(str) && !str.equals(Module.ALL)) {
            map.put("module", str);
        }
        if (this.mOpenDebug) {
            map.put("debug", "1");
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("config_key", str2);
        }
        if (ConfigEnv.getAPPInfo() != null) {
            map.putAll(ConfigEnv.getAPPInfo());
        }
        if (ConfigEnv.getSDKInfo() != null) {
            map.putAll(ConfigEnv.getSDKInfo());
        }
        String str3 = DefaultWebClient.HTTPS_SCHEME + host + ConfigEnv.getPath();
        Log.v(TAG, "param = " + map.toString());
        this.mNetInterface.start(str3, map, new NetInterface.CompletionListener() { // from class: com.bytedance.vodsetting.Fetcher.1
            @Override // com.bytedance.vodsetting.NetInterface.CompletionListener
            public void onCompletion(@Nullable JSONObject jSONObject, @Nullable Error error) {
                if (error != null) {
                    Fetcher.this.delayFetch(str, str2, 5L);
                    return;
                }
                if (jSONObject == null) {
                    Log.e(Fetcher.TAG, "response is null or empty");
                    Fetcher.this.delayFetch(str, str2, 5L);
                    return;
                }
                Fetcher.this.mLastFetchTime = System.currentTimeMillis();
                if (Fetcher.this.mOpenDebug) {
                    Log.v(Fetcher.TAG, "fetch suc, fetch count = " + Fetcher.this.mFetchCount + ", response = " + jSONObject.toString());
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (Fetcher.this.mListener != null) {
                    Fetcher.this.mListener.onResult(jSONObject.optInt(Module.ResponseKey.Code), jSONObject.optString("msg"), jSONObjectOptJSONObject, str, str2);
                }
            }
        });
    }

    public void fetch(String str, String str2, boolean z3) {
        this.mFetchVideoRetryTimes = 0;
        if (z3) {
            startFetch(str, str2);
        } else {
            fetchIfNeeded(str, str2);
        }
    }

    public int getFetchInterval() {
        return this.mFetchInterval;
    }

    public Fetcher setConfigVersion(long j) {
        if (j < 1) {
            Log.e(TAG, a.f(j, "set config version fail. version = "));
            return this;
        }
        this.mConfigVersion = j;
        return this;
    }

    public Fetcher setDebug(boolean z3) {
        this.mOpenDebug = z3;
        return this;
    }

    public Fetcher setFetchInterval(int i7) {
        if (i7 < 1) {
            Log.e(TAG, AbstractC3879d.k(i7, "set fetch interval fail. interval = "));
            return this;
        }
        this.mFetchInterval = i7;
        return this;
    }

    public Fetcher setMaxFetchTimes(int i7) {
        if (i7 < 1) {
            Log.e(TAG, AbstractC3879d.k(i7, "set max fetch times fail. times = "));
            return this;
        }
        this.mMaxFetchTimes = i7;
        return this;
    }

    public Fetcher setMaxRetryTimes(int i7) {
        this.mMaxRetryTimes = i7;
        return this;
    }

    public Fetcher setNet(NetInterface netInterface) {
        this.mNetInterface = netInterface;
        return this;
    }
}
