package com.ss.ttvideoengine.net;

import android.text.TextUtils;
import com.just.agentweb.DefaultWebClient;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.reflect.Method;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class HTTPDNS extends BaseDNS {
    private static final String TAG = "HTTPDNS";
    private static String mTTDNSServerHost = "";
    private int mHttpDNSType;

    public HTTPDNS(String str, TTVNetClient tTVNetClient, int i7) {
        super(str, tTVNetClient);
        this.mHttpDNSType = i7;
        TTVideoEngineLog.i(TAG, "DNS use HTTPDNS".concat(i7 == 2 ? "_TT" : "_ALI"));
    }

    private String _getURL() {
        StringBuilder sb2 = new StringBuilder();
        getTTDNSServerHost();
        sb2.append(DefaultWebClient.HTTPS_SCHEME + mTTDNSServerHost + "/q?host=");
        sb2.append(this.mHostname);
        String string = sb2.toString();
        e.s("http dns parse url is", string, TAG);
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _handleResponse(JSONObject jSONObject, Error error) {
        Error error2;
        if (error != null) {
            error.domain = Error.HTTPDNS;
        } else {
            if (jSONObject == null || jSONObject.length() == 0) {
                error2 = new Error(Error.HTTPDNS, Error.ResultEmpty, (this.mHttpDNSType == 2 ? "TT_" : "ALI_").concat("HTTP dns empty"));
            } else {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                    try {
                        jSONObject.put("time", System.currentTimeMillis());
                        jSONObject.put("dns_type", IVideoEventLogger.LOGGER_DNS_TYPE_HTTP);
                    } catch (JSONException e2) {
                        TTVideoEngineLog.d(e2);
                    }
                    notifySuccess(jSONObject);
                    return;
                }
                error2 = new Error(Error.HTTPDNS, Error.ResultEmpty, (this.mHttpDNSType == 2 ? "TT_" : "ALI_").concat("HTTP dns empty"));
            }
            error = error2;
        }
        notifyError(error);
    }

    private static String getTTDNSServerHost() {
        String str;
        synchronized (LocalDNS.class) {
            str = mTTDNSServerHost;
        }
        return str;
    }

    public static void setTTDNSServerHost(String str) {
        synchronized (LocalDNS.class) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    mTTDNSServerHost = str;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ss.ttvideoengine.net.BaseDNS
    public void cancel() {
        if (this.mCancelled) {
            return;
        }
        this.mCancelled = true;
        this.mNetClient.cancel();
    }

    @Override // com.ss.ttvideoengine.net.BaseDNS
    public void start() {
        String str_getURL = _getURL();
        for (Method method : this.mNetClient.getClass().getDeclaredMethods()) {
            if (method.getName().equals("startTask") && method.getParameterTypes().length == 5) {
                this.mNetClient.startTask(str_getURL, (Map<String, String>) null, (JSONObject) null, 0, new TTVNetClient.CompletionListener() { // from class: com.ss.ttvideoengine.net.HTTPDNS.1
                    @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
                    public void onCompletion(JSONObject jSONObject, Error error) {
                        HTTPDNS.this._handleResponse(jSONObject, error);
                    }
                });
                return;
            }
        }
        this.mNetClient.startTask(str_getURL, null, new TTVNetClient.CompletionListener() { // from class: com.ss.ttvideoengine.net.HTTPDNS.2
            @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
            public void onCompletion(JSONObject jSONObject, Error error) {
                HTTPDNS.this._handleResponse(jSONObject, error);
            }
        });
    }
}
