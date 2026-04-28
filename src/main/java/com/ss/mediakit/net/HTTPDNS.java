package com.ss.mediakit.net;

import android.os.Handler;
import android.text.TextUtils;
import com.applovin.impl.N;
import com.just.agentweb.DefaultWebClient;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.AVMDLNetClient;
import java.lang.reflect.Method;
import java.util.Locale;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class HTTPDNS extends BaseDNS {
    private static final String TAG = "HTTPDNS";
    private static String mGoogleDNSServer = "/resolve?name=";
    private static String mTTDNSServer = "/q?host=";
    private int mHttpDNSType;
    private Object mSource;
    private long mSourceId;

    public HTTPDNS(String str, AVMDLNetClient aVMDLNetClient, int i7, Handler handler) {
        super(str, aVMDLNetClient, handler);
        this.mHttpDNSType = i7;
    }

    private String _getURL() {
        StringBuilder sb2 = new StringBuilder();
        boolean zIsIPv4Reachable = AVMDLMultiNetwork.isIPv4Reachable();
        boolean zIsIPv4Reachable2 = AVMDLMultiNetwork.isIPv4Reachable();
        int i7 = this.mHttpDNSType;
        if (i7 == 2 || i7 == 1) {
            sb2.append(DefaultWebClient.HTTPS_SCHEME + AVMDLDNSParser.mGlobalOwnDNSParseHost + mTTDNSServer);
        } else if (i7 == 3) {
            sb2.append(DefaultWebClient.HTTPS_SCHEME + AVMDLDNSParser.mGlobalGoogleDNSParseHost + mGoogleDNSServer);
        }
        sb2.append(this.mHostname);
        int i9 = this.mHttpDNSType;
        if (i9 == 2 || i9 == 1) {
            sb2.append("&source=vod");
            AVMDLDataLoaderConfigure config = AVMDLDataLoader.getInstance().getConfig();
            if (config != null && config.mEnableNetworkChangeNotify == 1) {
                if (zIsIPv4Reachable && zIsIPv4Reachable2) {
                    sb2.append("&f=0");
                } else if (zIsIPv4Reachable) {
                    sb2.append("&f=1");
                } else if (zIsIPv4Reachable2) {
                    sb2.append("&f=2");
                }
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _handleResponse(JSONObject jSONObject, Error error) {
        AVMDLDNSInfo aVMDLDNSInfo;
        Locale locale = Locale.US;
        String str = this.mId;
        int i7 = this.mHttpDNSType;
        String str2 = this.mHostname;
        StringBuilder sbO = N.o(i7, "****http dns id:", str, " type:", " host:");
        sbO.append(str2);
        AVMDLLog.d(TAG, sbO.toString());
        AVMDLDNSInfo aVMDLDNSInfo2 = new AVMDLDNSInfo(this.mHttpDNSType, this.mHostname, (String) null, 0L, this.mId);
        if (error != null) {
            String str3 = error.errStr;
            aVMDLDNSInfo2.mErrorStr = str3;
            AVMDLLog.d(TAG, "handle response receive err:" + str3);
        } else if (jSONObject == null || jSONObject.length() == 0) {
            int i9 = this.mHttpDNSType;
            new Error(i9, this.mHostname, this.mId, AbstractC3879d.k(i9, "HTTP dns empty, type:"));
            AVMDLLog.d(TAG, "json null err");
        } else {
            try {
                aVMDLDNSInfo = parserResult(jSONObject);
            } catch (Throwable th) {
                Locale locale2 = Locale.US;
                AVMDLLog.d(TAG, "handle response exception:" + th.toString());
                aVMDLDNSInfo = null;
            }
            if (aVMDLDNSInfo != null) {
                Locale locale3 = Locale.US;
                AVMDLLog.d(TAG, "****parse suc for host:" + this.mHostname + " iplist:" + aVMDLDNSInfo.mIpList);
                IPCache.getInstance().put(this.mHostname, aVMDLDNSInfo);
                notifySuccess(aVMDLDNSInfo);
                return;
            }
            Locale locale4 = Locale.US;
            AVMDLLog.d(TAG, "info null err");
        }
        Locale locale5 = Locale.US;
        AVMDLLog.d(TAG, "****parse failed for host:" + this.mHostname);
        notifyError(aVMDLDNSInfo2);
    }

    private AVMDLDNSInfo parserResult(JSONObject jSONObject) {
        int iOptInt;
        String str;
        long jCurrentTimeMillis;
        String strOptString;
        String string;
        int i7 = this.mHttpDNSType;
        String strM = "";
        if (i7 == 2 || i7 == 1) {
            if (jSONObject == null || jSONObject.length() == 0) {
                return null;
            }
            int iOptInt2 = jSONObject.has("ttl") ? jSONObject.optInt("ttl") : 60;
            Locale locale = Locale.US;
            AVMDLLog.d(TAG, AbstractC4549a.f("receive expiredtime:", iOptInt2, " force expiredtime:", AVMDLDNSParser.mGlobalForceExpiredTime, " "));
            iOptInt = AVMDLDNSParser.mGlobalForceExpiredTime;
            if (iOptInt <= 0) {
                iOptInt = iOptInt2;
            }
            str = " ";
            jCurrentTimeMillis = System.currentTimeMillis() + ((long) (iOptInt * 1000));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                return null;
            }
            int i9 = 0;
            String str2 = null;
            while (i9 < jSONArrayOptJSONArray.length()) {
                try {
                    string = jSONArrayOptJSONArray.getString(i9);
                } catch (Exception e2) {
                    e2.printStackTrace();
                    string = null;
                }
                if (!TextUtils.isEmpty(string)) {
                    strM = TextUtils.isEmpty(strM) ? AbstractC3879d.m(strM, string) : AbstractC3879d.n(strM, ",", string);
                }
                i9++;
                str2 = string;
            }
            strOptString = str2;
        } else {
            str = " ";
            iOptInt = 60;
            jCurrentTimeMillis = 0;
            strOptString = null;
        }
        if (this.mHttpDNSType == 3) {
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("Answer");
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                    if (jSONObject2.has("type") && jSONObject2.getInt("type") == 1) {
                        if (jSONObject2.has("TTL")) {
                            iOptInt = jSONObject2.optInt("TTL");
                        }
                        if (jSONObject2.has("data")) {
                            strOptString = jSONObject2.optString("data");
                        }
                        if (!TextUtils.isEmpty(strOptString)) {
                            strM = TextUtils.isEmpty(strM) ? strM + strOptString : strM + "," + strOptString;
                        }
                    }
                }
                Locale locale2 = Locale.US;
                AVMDLLog.d(TAG, "receive expiredtime:" + iOptInt + " force expiredtime:" + AVMDLDNSParser.mGlobalForceExpiredTime + str);
                int i11 = AVMDLDNSParser.mGlobalForceExpiredTime;
                if (i11 > 0) {
                    iOptInt = i11;
                }
                jCurrentTimeMillis = System.currentTimeMillis() + ((long) (iOptInt * 1000));
            } catch (Exception e10) {
                e10.printStackTrace();
                return null;
            }
        }
        return new AVMDLDNSInfo(this.mHttpDNSType, this.mHostname, strM, jCurrentTimeMillis, this.mId);
    }

    @Override // com.ss.mediakit.net.BaseDNS
    public void cancel() {
        if (this.mCancelled) {
            return;
        }
        this.mCancelled = true;
        this.mNetClient.cancel();
    }

    @Override // com.ss.mediakit.net.BaseDNS
    public void start() {
        String str_getURL = _getURL();
        AVMDLLog.d(TAG, "http dns url:" + str_getURL);
        for (Method method : this.mNetClient.getClass().getDeclaredMethods()) {
            if (method.getName().equals("startTask") && method.getParameterTypes().length == 5) {
                this.mNetClient.startTask(str_getURL, null, null, 0, new AVMDLNetClient.CompletionListener() { // from class: com.ss.mediakit.net.HTTPDNS.1
                    @Override // com.ss.mediakit.net.AVMDLNetClient.CompletionListener
                    public void onCompletion(JSONObject jSONObject, Error error) {
                        HTTPDNS.this._handleResponse(jSONObject, error);
                    }
                });
                return;
            }
        }
        this.mNetClient.startTask(str_getURL, null, new AVMDLNetClient.CompletionListener() { // from class: com.ss.mediakit.net.HTTPDNS.2
            @Override // com.ss.mediakit.net.AVMDLNetClient.CompletionListener
            public void onCompletion(JSONObject jSONObject, Error error) {
                HTTPDNS.this._handleResponse(jSONObject, error);
            }
        });
    }
}
