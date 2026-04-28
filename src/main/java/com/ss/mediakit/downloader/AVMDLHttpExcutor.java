package com.ss.mediakit.downloader;

import Pb.C;
import Pb.D;
import Pb.M;
import Pb.N;
import Pb.O;
import Pb.P;
import Pb.X;
import Tb.j;
import Z1.a;
import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.Command;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.ss.mediakit.medialoader.AVMDLLog;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class AVMDLHttpExcutor {
    private static final String TAG = "AVMDLHttpExcutor";
    private static N okHttpClient;

    public static String buildRangeHeader(long j, long j9) {
        String strFormRangeStrBySize = formRangeStrBySize(j, j9);
        return TextUtils.isEmpty(strFormRangeStrBySize) ? "" : a.l("bytes=", strFormRangeStrBySize);
    }

    @SuppressLint({"CI_DefaultLocale"})
    public static AVMDLResponse excute(AVMDLRequest aVMDLRequest, int i7) throws Exception {
        P p7 = new P();
        p7.j(aVMDLRequest.urls[i7]);
        p7.f("GET", null);
        p7.e(toOkHttpHeaders(aVMDLRequest));
        j jVarB = getOkHttpClient().b(p7.b());
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            X xE = jVarB.e();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            aVMDLRequest.mCurlUrlIndex = i7;
            Locale locale = Locale.US;
            AVMDLLog.d(TAG, "http open cost time:" + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " url:" + aVMDLRequest.urls[i7]);
            return new AVMDLResponse(aVMDLRequest, xE, jVarB);
        } catch (Exception e2) {
            AVMDLLog.e(TAG, "request exception is " + e2.getLocalizedMessage());
            throw e2;
        }
    }

    public static String formRangeStrByPos(long j, long j9) {
        if (j >= 0 && j9 > 0) {
            return j + "-" + j9;
        }
        if (j < 0) {
            return (j >= 0 || j9 <= 0) ? "" : a.f(j9, "-");
        }
        return j + "-";
    }

    public static String formRangeStrBySize(long j, long j9) {
        return formRangeStrByPos(j, j9 > 0 ? (j9 + j) - 1 : -1L);
    }

    private static synchronized N getOkHttpClient() {
        long j;
        try {
            if (okHttpClient == null) {
                AVMDLDataLoaderConfigure config = AVMDLDataLoader.getInstance().getConfig();
                if (config != null) {
                    long j9 = config.mOpenTimeOut > 0 ? r5 * 1000 : 10000L;
                    j = j9;
                    j = config.mRWTimeOut > 0 ? r2 * 1000 : 10000L;
                } else {
                    j = 10000;
                }
                AVMDLLog.d(TAG, "connect timeout:" + j + " rwtimeout:" + j);
                M m3 = new M();
                m3.c(Collections.singletonList(O.HTTP_1_1));
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                m3.b(j, timeUnit);
                m3.d(j, timeUnit);
                m3.f(j, timeUnit);
                okHttpClient = new N(m3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return okHttpClient;
    }

    public static synchronized void setOkHttpClient(N n10) {
        try {
            if (okHttpClient == null) {
                okHttpClient = n10;
                AVMDLLog.d(TAG, "cur client null allow set");
            }
            AVMDLLog.d(TAG, "set custom client:" + n10);
        } catch (Throwable th) {
            throw th;
        }
    }

    private static D toOkHttpHeaders(AVMDLRequest aVMDLRequest) {
        C c5 = new C(0);
        HashMap<String, String> map = aVMDLRequest.headers;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                AVMDLLog.d(TAG, "custom header key:" + entry.getKey() + "  value:" + entry.getValue());
                c5.a(entry.getKey(), entry.getValue());
            }
        }
        String strBuildRangeHeader = buildRangeHeader(aVMDLRequest.reqOff, aVMDLRequest.size);
        if (!TextUtils.isEmpty(strBuildRangeHeader)) {
            AVMDLLog.d(TAG, "range str: " + strBuildRangeHeader);
            c5.a(Command.HTTP_HEADER_RANGE, strBuildRangeHeader);
        }
        c5.a("Accept-Encoding", "identity");
        return c5.e();
    }
}
