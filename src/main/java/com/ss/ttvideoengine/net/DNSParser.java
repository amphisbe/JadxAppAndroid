package com.ss.ttvideoengine.net;

import android.content.Context;
import android.os.SystemClock;
import com.ss.ttvideoengine.net.IPCache;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class DNSParser extends BaseDNS implements DNSCompletionListener {
    public static final String DNS_RESULT_IP = "ip";
    public static final int DNS_TYPE_HTTP_ALI = 1;
    public static final int DNS_TYPE_HTTP_TT = 2;
    public static final int DNS_TYPE_LOCAL = 0;
    private static final String TAG = "DNSParser";
    private boolean hasRecAndExpired;
    private long mClearTime;
    private Context mContext;
    private BaseDNS mCurrentDNS;
    private int mDNSCount;
    private JSONObject mDnsInfo;
    private long mDnsTime;
    private int mExpiredTime;
    private boolean mForceReparse;
    private IPCache mIPCache;
    private boolean mIPFromCache;
    private boolean mIPFromServer;
    private int mIndex;
    private int[] mParserIndex;
    private boolean mUseDNSCache;
    private boolean mUseServerDNS;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public DNSParser(android.content.Context r4, java.lang.String r5, com.ss.ttvideoengine.net.TTVNetClient r6) {
        /*
            r3 = this;
            r3.<init>(r5, r6)
            r5 = 0
            r3.mIndex = r5
            r6 = 2
            int[] r0 = new int[]{r5, r6}
            r3.mParserIndex = r0
            r3.hasRecAndExpired = r5
            r3.mForceReparse = r5
            r3.mUseDNSCache = r5
            r3.mUseServerDNS = r5
            r1 = 120(0x78, float:1.68E-43)
            r3.mExpiredTime = r1
            r3.mIPFromCache = r5
            r3.mIPFromServer = r5
            r1 = 0
            r3.mDnsInfo = r1
            r1 = 0
            r3.mDnsTime = r1
            r3.mClearTime = r1
            r3.mContext = r4
            int r4 = r0.length
            r3.mDNSCount = r4
            int[] r4 = com.ss.ttvideoengine.TTVideoEngine.getDNSType()
            r0 = 1
            if (r4 == 0) goto L4d
            int r1 = r4.length
            if (r1 <= 0) goto L4d
        L35:
            int r1 = r4.length
            if (r5 >= r1) goto L59
            r1 = r4[r5]
            if (r1 == 0) goto L46
            if (r1 == r0) goto L41
            if (r1 == r6) goto L46
            goto L4a
        L41:
            int[] r1 = r3.mParserIndex
            r1[r5] = r6
            goto L4a
        L46:
            int[] r2 = r3.mParserIndex
            r2[r5] = r1
        L4a:
            int r5 = r5 + 1
            goto L35
        L4d:
            boolean r4 = com.ss.ttvideoengine.TTVideoEngine.isHttpDnsFirst()
            if (r4 == 0) goto L59
            int[] r4 = r3.mParserIndex
            r4[r5] = r6
            r4[r0] = r5
        L59:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "DNSType:"
            r4.<init>(r5)
            int[] r5 = r3.mParserIndex
            java.lang.String r5 = java.util.Arrays.toString(r5)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "DNSParser"
            com.ss.ttvideoengine.utils.TTVideoEngineLog.i(r5, r4)
            com.ss.ttvideoengine.net.IPCache r4 = com.ss.ttvideoengine.net.IPCache.getInstance()
            r3.mIPCache = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.net.DNSParser.<init>(android.content.Context, java.lang.String, com.ss.ttvideoengine.net.TTVNetClient):void");
    }

    private void DNSParseAsync() {
        int i7 = this.mParserIndex[this.mIndex];
        if (i7 == 0) {
            this.mCurrentDNS = new LocalDNS(this.mHostname);
        } else if (i7 == 1) {
            this.mCurrentDNS = new HTTPDNS(this.mHostname, this.mNetClient, 1);
        } else if (i7 == 2) {
            this.mCurrentDNS = new HTTPDNS(this.mHostname, this.mNetClient, 2);
        }
        BaseDNS baseDNS = this.mCurrentDNS;
        if (baseDNS != null) {
            baseDNS.setCompletionListener(this);
            this.mCurrentDNS.start();
        }
    }

    private void recordIPInfo(JSONObject jSONObject, long j) {
        if (this.mIPCache != null) {
            IPCache.IpInfo ipInfo = new IPCache.IpInfo();
            ipInfo.ip_json = jSONObject;
            ipInfo.ip_expiretime = (j * 1000) + SystemClock.elapsedRealtime();
            this.mIPCache.put(this.mHostname, ipInfo);
        }
    }

    @Override // com.ss.ttvideoengine.net.BaseDNS
    public void cancel() {
        if (this.mCancelled) {
            return;
        }
        this.mCancelled = true;
        BaseDNS baseDNS = this.mCurrentDNS;
        if (baseDNS != null) {
            baseDNS.cancel();
        }
    }

    public boolean getIsUseDNSCache() {
        return this.mUseDNSCache;
    }

    public boolean getIsUseServerDNS() {
        return this.mUseServerDNS;
    }

    public String getTypeStr() {
        if (this.mIPFromCache) {
            return "FromCache";
        }
        if (this.mIPFromServer) {
            return "FromServer";
        }
        int i7 = this.mParserIndex[this.mIndex];
        return i7 != 0 ? i7 != 1 ? i7 != 2 ? "" : "TT_HTTP" : "HTTP AL" : "local";
    }

    @Override // com.ss.ttvideoengine.net.DNSCompletionListener
    public void onCancelled() {
    }

    @Override // com.ss.ttvideoengine.net.DNSCompletionListener
    public void onCompletion(JSONObject jSONObject, Error error) {
        if (this.mCancelled) {
            if (!this.hasRecAndExpired || this.mForceReparse) {
                notifyCancelled();
                return;
            }
            return;
        }
        if (error != null) {
            if (this.mIndex == this.mDNSCount - 1) {
                if (!this.hasRecAndExpired || this.mForceReparse) {
                    notifyError(error);
                    return;
                }
                return;
            }
            if (!this.hasRecAndExpired || this.mForceReparse) {
                notifyRetry(error);
            }
            this.mIndex++;
            start();
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject != null ? jSONObject.optJSONArray("ips") : null;
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            if (this.mParserIndex[this.mIndex] == 0) {
                notifyError(new Error(Error.LocalDNS, Error.ResultEmpty, "dns result empty,type:" + this.mParserIndex[this.mIndex]));
            } else {
                notifyError(new Error(Error.HTTPDNS, Error.ResultEmpty, "dns result empty,type:" + this.mParserIndex[this.mIndex]));
            }
            TTVideoEngineLog.d(TAG, "ips empty");
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(DNS_RESULT_IP, jSONArrayOptJSONArray.optString(0));
        } catch (Exception unused) {
        }
        long jOptLong = jSONObject.optLong("ttl");
        if (jOptLong == 0) {
            jOptLong = this.mExpiredTime;
        }
        recordIPInfo(jSONObject2, jOptLong);
        if (!this.hasRecAndExpired || this.mForceReparse) {
            try {
                jSONObject2.put("time", jSONObject.optLong("time"));
                jSONObject2.put("dns_type", jSONObject.optString("dns_type"));
            } catch (Exception e2) {
                TTVideoEngineLog.d(TAG, e2.toString());
            }
            notifySuccess(jSONObject2);
        }
    }

    @Override // com.ss.ttvideoengine.net.DNSCompletionListener
    public void onRetry(Error error) {
    }

    public void setDNSExpiredTimeInS(int i7) {
        this.mExpiredTime = i7;
    }

    public void setDnsInfo(JSONObject jSONObject, Long l9) {
        this.mDnsInfo = jSONObject;
        this.mDnsTime = l9.longValue();
    }

    public void setForceReparse() {
        this.mForceReparse = true;
    }

    public void setIsUseDNSCache(boolean z3) {
        this.mUseDNSCache = z3;
    }

    public void setIsUseServerDNS(boolean z3) {
        this.mUseServerDNS = z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a7  */
    @Override // com.ss.ttvideoengine.net.BaseDNS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void start() {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.net.DNSParser.start():void");
    }
}
