package com.ss.ttvideoengine.fetcher;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.ss.ttm.player.MediaFormat;
import com.ss.ttvideoengine.InfoWrapper;
import com.ss.ttvideoengine.model.SubInfo;
import com.ss.ttvideoengine.net.ChannelSelect;
import com.ss.ttvideoengine.net.TTHTTPNetwork;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class SubInfoFetcher {
    private static final String KEY_CODE = "code";
    private static final String KEY_LOGID = "trace_id";
    private static final String KEY_MESSAGE = "message";
    private static final int MSG_IS_ERROR = 1;
    private static final int MSG_IS_SUCCESS = 2;
    private static final String TAG = "SubInfoFetcher";
    private Context mContext;
    private String mHost;
    private FetcherListener mListener;
    private int mMaxRetryCount;
    private TTVNetClient mNetworkSession;
    private ArrayList<String> mTriedHost;
    private boolean mCancelled = false;
    private String mSubApiString = "";
    private int mErrorCode = -1;
    private int mRetryIndex = 0;
    private Handler mHandler = new MyHandler(this, TTHelper.getLooper());

    public interface FetcherListener {
        void onCompletion(String str, Error error);

        void onLog(String str);
    }

    public static class MyHandler extends Handler {
        private final WeakReference<SubInfoFetcher> mFetcherRef;

        public MyHandler(SubInfoFetcher subInfoFetcher, Looper looper) {
            super(looper);
            this.mFetcherRef = new WeakReference<>(subInfoFetcher);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            FetcherListener fetcherListener;
            SubInfoFetcher subInfoFetcher = this.mFetcherRef.get();
            if (subInfoFetcher == null || (fetcherListener = subInfoFetcher.mListener) == null) {
                return;
            }
            if (subInfoFetcher.mCancelled) {
                fetcherListener.onLog("fetcher is cancelled");
                return;
            }
            int i7 = message.what;
            if (i7 == 1) {
                fetcherListener.onCompletion(null, (Error) message.obj);
            } else {
                if (i7 != 2) {
                    return;
                }
                fetcherListener.onCompletion((String) message.obj, null);
            }
        }
    }

    public SubInfoFetcher(Context context, TTVNetClient tTVNetClient) {
        this.mMaxRetryCount = 1;
        this.mContext = context;
        if (tTVNetClient == null) {
            this.mNetworkSession = new TTHTTPNetwork();
        } else {
            this.mNetworkSession = tTVNetClient;
        }
        this.mMaxRetryCount = InfoWrapper.getApiRetryCount();
        this.mTriedHost = new ArrayList<>();
    }

    private void _beginToFetch(String str) {
        this.mNetworkSession.startTask(str, new TTVNetClient.CompletionListener() { // from class: com.ss.ttvideoengine.fetcher.SubInfoFetcher.1
            @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
            public void onCompletion(JSONObject jSONObject, Error error) {
                if (error != null) {
                    SubInfoFetcher.this.mErrorCode = error.internalCode;
                }
                if (jSONObject != null || error == null) {
                    SubInfoFetcher.this._getInfoSuccess(jSONObject);
                } else {
                    SubInfoFetcher.this._retryIfNeeded(error);
                }
            }
        });
    }

    private void _fetchInfoInternal() {
        if (TextUtils.isEmpty(this.mSubApiString)) {
            _notifyError(new Error(Error.SubFetchingInfo, Error.SubParameterNull, "sub ApiString empty"));
            return;
        }
        if (!this.mTriedHost.contains(this.mHost)) {
            this.mTriedHost.add(this.mHost);
        }
        _beginToFetch(this.mSubApiString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _getInfoSuccess(JSONObject jSONObject) {
        synchronized (this) {
            try {
                if (!this.mCancelled && jSONObject != null) {
                    TTVideoEngineLog.d(TAG, "sub jsonObject:" + jSONObject.toString());
                    if (jSONObject.has("ResponseMetadata")) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ResponseMetadata");
                        if (jSONObjectOptJSONObject == null) {
                            TTVideoEngineLog.i(TAG, "_getSubInfoSuccess metadata is null");
                            _notifyError(new Error(Error.SubFetchingInfo, Error.SubResultEmpty, "fetched info ResponseMetadata is empty"));
                            return;
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("Error");
                        if (jSONObjectOptJSONObject2 != null) {
                            Error error = new Error(Error.SubFetchingInfo, Error.SubAuthFail, jSONObjectOptJSONObject2.has("CodeN") ? jSONObjectOptJSONObject2.optInt("CodeN") : this.mErrorCode, jSONObjectOptJSONObject2.toString() + " RequestId:" + jSONObjectOptJSONObject.optString("RequestId"));
                            error.parameters.put("log_id", jSONObjectOptJSONObject.optString("RequestId"));
                            _notifyError(error);
                            return;
                        }
                        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("Result");
                        if (jSONObjectOptJSONObject3 == null) {
                            _notifyError(new Error(Error.SubFetchingInfo, Error.SubResultEmpty, "fetched info Result is empty"));
                            return;
                        }
                        _notifySuccess(_extractFields(jSONObjectOptJSONObject3));
                    } else {
                        _notifyError(new Error(Error.SubFetchingInfo, Error.SubResultEmpty, "fetched info ResponseMetadata and Result is empty"));
                    }
                }
            } finally {
            }
        }
    }

    private boolean _isTriedAllHost() {
        List<ChannelSelect.Channel> listGroupByApiVersionLocked;
        return (this.mTriedHost == null || (listGroupByApiVersionLocked = ChannelSelect.getInstance().groupByApiVersionLocked(4)) == null || listGroupByApiVersionLocked.size() != this.mTriedHost.size()) ? false : true;
    }

    private void _notifyError(Error error) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(1, error));
    }

    private void _notifySuccess(String str) {
        this.mHandler.sendMessage(this.mHandler.obtainMessage(2, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _retryIfNeeded(Error error) {
        String str;
        String str2;
        TTVideoEngineLog.i(TAG, "_retryIfNeeded error " + error);
        synchronized (this) {
            try {
                if (this.mCancelled) {
                    return;
                }
                if (error.internalCode == 502 && this.mRetryIndex >= this.mMaxRetryCount && (str = this.mSubApiString) != null && (str2 = this.mHost) != null) {
                    int iIndexOf = str.indexOf(str2);
                    String strSubstring = this.mSubApiString.substring(this.mHost.length() + iIndexOf);
                    if (!_isTriedAllHost()) {
                        String strSelectNext = ChannelSelect.getInstance().selectNext(4, this.mHost);
                        this.mSubApiString = this.mSubApiString.substring(0, iIndexOf) + strSelectNext + strSubstring;
                        this.mHost = strSelectNext;
                        this.mRetryIndex = -1;
                    }
                }
                int i7 = this.mRetryIndex;
                if (i7 < this.mMaxRetryCount) {
                    this.mRetryIndex = i7 + 1;
                    _fetchInfoInternal();
                } else {
                    error.description += ("<apiStr:" + this.mSubApiString + ">");
                    _notifyError(error);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String _extractFields(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("FileSubtitleInfoList");
        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0);
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("SubtitleInfoList")) != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i7);
                    if (jSONObjectOptJSONObject2 != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put(MediaFormat.KEY_LANGUAGE, jSONObjectOptJSONObject2.optString("Language"));
                            jSONObject3.put("sub_id", jSONObjectOptJSONObject2.optInt(SubInfo.KEY_SUB_ID));
                            jSONObject3.put("language_id", jSONObjectOptJSONObject2.optInt(SubInfo.KEY_LANGUAGE_ID));
                            jSONObject3.put("format", jSONObjectOptJSONObject2.optString(SubInfo.KEY_FORMAT));
                            jSONObject3.put("source", jSONObjectOptJSONObject2.optString("Source"));
                            jSONObject3.put("url", jSONObjectOptJSONObject2.optString("SubtitleUrl"));
                            jSONObject3.put("id", i7);
                            jSONArray.put(jSONObject3);
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            }
        }
        try {
            jSONObject2.put("list", jSONArray);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return jSONObject2.toString();
    }

    public void cancel() {
        synchronized (this) {
            try {
                this.mHandler.removeCallbacksAndMessages(null);
                FetcherListener fetcherListener = this.mListener;
                if (fetcherListener == null) {
                    return;
                }
                fetcherListener.onLog("fetcher cancelled");
                if (this.mCancelled) {
                    return;
                }
                this.mCancelled = true;
                this.mNetworkSession.cancel();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void fetchInfo(String str) {
        this.mSubApiString = str;
        try {
            this.mHost = new URL(str).getHost();
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
        }
        _fetchInfoInternal();
    }

    public void setListener(FetcherListener fetcherListener) {
        this.mListener = fetcherListener;
    }
}
