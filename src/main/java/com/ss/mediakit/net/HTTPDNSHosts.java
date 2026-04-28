package com.ss.mediakit.net;

import Z1.a;
import android.os.Handler;
import android.text.TextUtils;
import com.just.agentweb.DefaultWebClient;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.AVMDLNetClient;
import com.ss.texturerender.TextureRenderKeys;
import java.lang.reflect.Method;
import java.util.Locale;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class HTTPDNSHosts {
    private static final String TAG = "BatchParseHTTPDNSHosts";
    private static String mTTDNSServer = "/q?host=";
    protected boolean mCancelled = false;
    protected Handler mHandler;
    public String[] mHostnames;
    private int mHttpDNSType;
    public String mId;
    protected AVMDLNetClient mNetClient;

    public HTTPDNSHosts(String[] strArr, AVMDLNetClient aVMDLNetClient, int i7, Handler handler) throws Exception {
        this.mHttpDNSType = 2;
        this.mNetClient = null;
        if (i7 != 2) {
            AVMDLLog.d(TAG, "create fail type is not own");
            throw new Exception("type is not own");
        }
        if (strArr == null || strArr.length == 0) {
            AVMDLLog.d(TAG, "host array is valid");
            throw new Exception("host array is valid");
        }
        this.mHttpDNSType = i7;
        this.mHostnames = strArr;
        this.mNetClient = aVMDLNetClient;
        if (aVMDLNetClient == null) {
            this.mNetClient = new AVMDLHTTPNetwork();
        }
        this.mHttpDNSType = i7;
        this.mHandler = handler;
    }

    private String _getURL() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(DefaultWebClient.HTTPS_SCHEME + AVMDLDNSParser.mGlobalOwnDNSParseHost + mTTDNSServer);
        int i7 = 0;
        int i9 = 0;
        while (true) {
            String[] strArr = this.mHostnames;
            if (i7 >= strArr.length) {
                return sb2.toString();
            }
            if (!TextUtils.isEmpty(strArr[i7])) {
                if (i9 == 0) {
                    sb2.append(this.mHostnames[i7]);
                } else {
                    sb2.append("," + this.mHostnames[i7]);
                }
                i9++;
            }
            i7++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _handleResponse(JSONObject jSONObject, Error error) {
        Locale locale = Locale.US;
        AVMDLLog.d(TAG, "****http dns id:" + this.mId + " type:" + this.mHttpDNSType);
        if (error != null) {
            AVMDLLog.d(TAG, "handle response receive err:" + error.errStr);
            return;
        }
        if (jSONObject == null || jSONObject.length() == 0) {
            AVMDLLog.d(TAG, "json null err");
            return;
        }
        try {
            parseResult(jSONObject);
        } catch (Throwable th) {
            Locale locale2 = Locale.US;
            AVMDLLog.d(TAG, "handle response exception:" + th.toString());
        }
        Locale locale3 = Locale.US;
        AVMDLLog.d(TAG, "****parse end");
    }

    private void parseResult(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("dns");
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                AVMDLDNSInfo aVMDLDNSInfo = parserResultForSingleHost(jSONArray.getJSONObject(i7));
                if (aVMDLDNSInfo != null) {
                    IPCache.getInstance().put(aVMDLDNSInfo.mHost, aVMDLDNSInfo);
                }
            }
        } catch (Exception e2) {
            AVMDLLog.d(TAG, "parse json exception" + e2);
        }
    }

    private AVMDLDNSInfo parserResultForSingleHost(JSONObject jSONObject) {
        String str;
        String str2;
        long j;
        String string;
        int i7 = this.mHttpDNSType;
        String strM = "";
        if (i7 == 2 || i7 == 1) {
            if (jSONObject != null && jSONObject.length() != 0) {
                int iOptInt = jSONObject.has("ttl") ? jSONObject.optInt("ttl") : 60;
                String strOptString = jSONObject.has(TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST) ? jSONObject.optString(TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST) : null;
                long jCurrentTimeMillis = System.currentTimeMillis() + ((long) (iOptInt * 1000));
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                    for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
                        try {
                            string = jSONArrayOptJSONArray.getString(i9);
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            string = null;
                        }
                        if (!TextUtils.isEmpty(string)) {
                            strM = TextUtils.isEmpty(strM) ? AbstractC3879d.m(strM, string) : AbstractC3879d.n(strM, ",", string);
                        }
                    }
                    str = strOptString;
                    str2 = strM;
                    j = jCurrentTimeMillis;
                }
            }
            return null;
        }
        j = 0;
        str2 = "";
        str = null;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            AVMDLLog.d(TAG, "parse result is null");
            return null;
        }
        Locale locale = Locale.US;
        StringBuilder sbQ = a.q("parse result host:", str, " ips:", str2, " expiredT:");
        sbQ.append(j);
        AVMDLLog.d(TAG, sbQ.toString());
        return new AVMDLDNSInfo(this.mHttpDNSType, str, str2, j, this.mId);
    }

    public void cancel() {
        if (this.mCancelled) {
            return;
        }
        this.mCancelled = true;
        this.mNetClient.cancel();
    }

    public void start() {
        String str_getURL = _getURL();
        AVMDLLog.d(TAG, "batch http dns  url:" + str_getURL);
        for (Method method : this.mNetClient.getClass().getDeclaredMethods()) {
            if (method.getName().equals("startTask") && method.getParameterTypes().length == 5) {
                this.mNetClient.startTask(str_getURL, null, null, 0, new AVMDLNetClient.CompletionListener() { // from class: com.ss.mediakit.net.HTTPDNSHosts.1
                    @Override // com.ss.mediakit.net.AVMDLNetClient.CompletionListener
                    public void onCompletion(JSONObject jSONObject, Error error) {
                        HTTPDNSHosts.this._handleResponse(jSONObject, error);
                    }
                });
                return;
            }
        }
        this.mNetClient.startTask(str_getURL, null, new AVMDLNetClient.CompletionListener() { // from class: com.ss.mediakit.net.HTTPDNSHosts.2
            @Override // com.ss.mediakit.net.AVMDLNetClient.CompletionListener
            public void onCompletion(JSONObject jSONObject, Error error) {
                HTTPDNSHosts.this._handleResponse(jSONObject, error);
            }
        });
    }
}
