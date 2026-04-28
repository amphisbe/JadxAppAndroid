package com.ss.ttvideoengine.httpdns;

import Z1.a;
import android.content.Context;
import android.os.SystemClock;
import com.bytedancehttpdns.httpdns.DnsResult;
import com.bytedancehttpdns.httpdns.HttpDns;
import com.bytedancehttpdns.httpdns.IHttpDnsDepend;
import com.ss.mediakit.net.AVMDLCustomHTTPDNSParser;
import com.ss.mediakit.net.AVMDLCustomHTTPDNSParserResult;
import com.ss.mediakit.net.AVMDLDNSParser;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BytedanceHTTPDNSParser implements AVMDLCustomHTTPDNSParser {
    public static final int DNS_TYPE_CUSTOM_INNER_BYTEDANCE_HTTPDNS = 1;
    private static final String TAG = "BytedanceHTTPDNSParser";
    private final ByteDanceHttpDnsDepend mByteDanceHttpDnsDepend;

    public BytedanceHTTPDNSParser(ByteDanceHttpDnsDepend byteDanceHttpDnsDepend) {
        TTVideoEngineLog.d(TAG, "new parser depend:" + byteDanceHttpDnsDepend);
        this.mByteDanceHttpDnsDepend = byteDanceHttpDnsDepend;
        setHttpDnsDepend();
    }

    private void setHttpDnsDepend() {
        HttpDns.getService().setHttpDnsDepend(new IHttpDnsDepend() { // from class: com.ss.ttvideoengine.httpdns.BytedanceHTTPDNSParser.1
            public String getAppId() {
                if (BytedanceHTTPDNSParser.this.mByteDanceHttpDnsDepend != null) {
                    return BytedanceHTTPDNSParser.this.mByteDanceHttpDnsDepend.getAppId();
                }
                return null;
            }

            public Context getContext() {
                if (BytedanceHTTPDNSParser.this.mByteDanceHttpDnsDepend != null) {
                    return BytedanceHTTPDNSParser.this.mByteDanceHttpDnsDepend.getContext();
                }
                return null;
            }

            public String getHttpdnsAccountID() {
                if (BytedanceHTTPDNSParser.this.mByteDanceHttpDnsDepend != null) {
                    return BytedanceHTTPDNSParser.this.mByteDanceHttpDnsDepend.getHttpdnsAccountID();
                }
                return null;
            }

            public String getHttpdnsSecretKey() {
                if (BytedanceHTTPDNSParser.this.mByteDanceHttpDnsDepend != null) {
                    return BytedanceHTTPDNSParser.this.mByteDanceHttpDnsDepend.getHttpdnsSecretKey();
                }
                return null;
            }

            public long getHttpdnsTemporaryKeyTimeStamp() {
                if (BytedanceHTTPDNSParser.this.mByteDanceHttpDnsDepend != null) {
                    return BytedanceHTTPDNSParser.this.mByteDanceHttpDnsDepend.getHttpdnsTemporaryKeyTimeStamp();
                }
                return 0L;
            }

            public String[] getPreloadDomains() {
                return BytedanceHTTPDNSParser.this.mByteDanceHttpDnsDepend != null ? BytedanceHTTPDNSParser.this.mByteDanceHttpDnsDepend.getPreloadDomains() : new String[0];
            }

            public boolean isTemporaryAuthentication() {
                if (BytedanceHTTPDNSParser.this.mByteDanceHttpDnsDepend != null) {
                    return BytedanceHTTPDNSParser.this.mByteDanceHttpDnsDepend.isTemporaryAuthentication();
                }
                return false;
            }
        });
    }

    public String listToIPList(List<String> list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i7 = 0; i7 < list.size(); i7++) {
            if (i7 != 0) {
                sb2.append(",");
            }
            sb2.append(list.get(i7));
        }
        return sb2.toString();
    }

    @Override // com.ss.mediakit.net.AVMDLCustomHTTPDNSParser
    public AVMDLCustomHTTPDNSParserResult parseHost(String str) {
        TTVideoEngineLog.i(TAG, "parseHost " + str);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        DnsResult httpDnsResultForHostSyncBlock = HttpDns.getService().getHttpDnsResultForHostSyncBlock(str);
        TTVideoEngineLog.d(TAG, "parseHost result:" + httpDnsResultForHostSyncBlock + ", time:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        if (httpDnsResultForHostSyncBlock == null) {
            TTVideoEngineLog.i(TAG, "parseHost result DnsResult is null");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (httpDnsResultForHostSyncBlock.ipv4List != null && httpDnsResultForHostSyncBlock.ipv4List.size() > 0) {
            arrayList.addAll(httpDnsResultForHostSyncBlock.ipv4List);
        }
        if (httpDnsResultForHostSyncBlock.ipv6List != null && httpDnsResultForHostSyncBlock.ipv6List.size() > 0) {
            arrayList.addAll(httpDnsResultForHostSyncBlock.ipv6List);
        }
        if (arrayList.size() <= 0) {
            TTVideoEngineLog.i(TAG, "parseHost result DnsResult ipList is null");
            return null;
        }
        String strListToIPList = listToIPList(arrayList);
        int i7 = (int) httpDnsResultForHostSyncBlock.ttl;
        StringBuilder sbQ = a.q("parseHost result host:", str, "ipList:", strListToIPList, ", ttl:");
        sbQ.append(i7);
        TTVideoEngineLog.i(TAG, sbQ.toString());
        return new AVMDLCustomHTTPDNSParserResult(str, strListToIPList, i7);
    }

    public int start() {
        TTVideoEngineLog.d(TAG, "start");
        TTVideoEngine.setIntValue(1127, 1);
        TTVideoEngine.setIntValue(7, 1);
        TTVideoEngine.setIntValue(90, 4);
        TTVideoEngine.setIntValue(91, 0);
        TTVideoEngine.setIntValue(92, 1);
        TTVideoEngine.setIntValue(8, 1);
        AVMDLDNSParser.setCustomHttpDNSParser(this);
        return 1;
    }
}
