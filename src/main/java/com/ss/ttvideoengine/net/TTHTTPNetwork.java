package com.ss.ttvideoengine.net;

import Pb.C0608p;
import Pb.I;
import Pb.InterfaceC0602j;
import Pb.InterfaceC0603k;
import Pb.J;
import Pb.M;
import Pb.N;
import Pb.P;
import Pb.Q;
import Pb.V;
import Pb.X;
import Pb.b0;
import Qb.c;
import Tb.j;
import android.os.SystemClock;
import com.applovin.sdk.AppLovinErrorCodes;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.io.IOException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class TTHTTPNetwork extends TTVNetClient {
    private static final int HTTP_MAX_RETRY_TIME_OUT = 10;
    private static final int HTTP_TIME_OUT = 10;
    public static final J JSON;
    private static final int STATUS_CANCEL = 3;
    private static final int STATUS_FINISHED = 2;
    private static final int STATUS_RUNNING = 1;
    private static final int STATUS_UNKNOWN = 0;
    private static final String TAG = "TTHTTPNetwork";
    private static N mClient;
    private static boolean mClientParamsChanged;
    private static boolean mIsRetryWhenFail;
    private static int mMaxRetryTimeOut;
    private static boolean mTLSv1_2;
    private InterfaceC0602j mCall;
    private long mStartTime;
    private int mStatus = 0;

    static {
        Pattern pattern = J.f6422d;
        JSON = I.b("application/json");
        mIsRetryWhenFail = true;
        mMaxRetryTimeOut = 10;
        mTLSv1_2 = false;
        mClientParamsChanged = false;
    }

    public TTHTTPNetwork() {
        if (mClient == null || mClientParamsChanged) {
            synchronized (TTHTTPNetwork.class) {
                setupClient();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _receivedError(InterfaceC0602j interfaceC0602j, IOException iOException, TTVNetClient.CompletionListener completionListener) {
        if (!mIsRetryWhenFail) {
            completionListener.onCompletion(null, new Error("", Error.HTTPNotOK, iOException.toString()));
            return;
        }
        Q q10 = ((j) interfaceC0602j).f7649b;
        if (SystemClock.elapsedRealtime() - this.mStartTime >= (mMaxRetryTimeOut * 1000) + AppLovinErrorCodes.INCENTIVIZED_SERVER_TIMEOUT) {
            completionListener.onCompletion(null, new Error("", Error.HTTPNotOK, iOException.toString()));
            return;
        }
        try {
            Thread.sleep(1000L);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        _startTask(q10, completionListener);
    }

    private void _startTask(Q q10, final TTVNetClient.CompletionListener completionListener) {
        synchronized (TTHTTPNetwork.class) {
            int i7 = this.mStatus;
            if (i7 != 3 && i7 != 1) {
                this.mStatus = 1;
                j jVarB = mClient.b(q10);
                this.mCall = jVarB;
                jVarB.c(new InterfaceC0603k() { // from class: com.ss.ttvideoengine.net.TTHTTPNetwork.2
                    @Override // Pb.InterfaceC0603k
                    public void onFailure(InterfaceC0602j interfaceC0602j, IOException iOException) {
                        TTVideoEngineLog.d(TTHTTPNetwork.TAG, "onFailure:" + iOException.toString());
                        synchronized (TTHTTPNetwork.class) {
                            try {
                                if (TTHTTPNetwork.this.mStatus == 3) {
                                    return;
                                }
                                TTHTTPNetwork.this.mStatus = 2;
                                TTHTTPNetwork.this._receivedError(interfaceC0602j, iOException, completionListener);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }

                    @Override // Pb.InterfaceC0603k
                    public void onResponse(InterfaceC0602j interfaceC0602j, X x3) throws Throwable {
                        JSONObject jSONObject;
                        String string;
                        int i9;
                        synchronized (TTHTTPNetwork.class) {
                            try {
                                if (TTHTTPNetwork.this.mStatus == 3) {
                                    return;
                                }
                                TTHTTPNetwork.this.mStatus = 2;
                                b0 b0Var = null;
                                try {
                                    b0 b0Var2 = x3.f6534g;
                                    try {
                                        try {
                                            String strString = b0Var2.string();
                                            jSONObject = new JSONObject(strString);
                                            try {
                                                TTVideoEngineLog.d(TTHTTPNetwork.TAG, "startTask onResponse body:" + strString);
                                                i9 = -1;
                                                string = null;
                                            } catch (Exception e2) {
                                                e = e2;
                                                string = e.toString();
                                                e.printStackTrace();
                                                i9 = -9994;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            b0Var = b0Var2;
                                            if (b0Var != null) {
                                                try {
                                                    b0Var.close();
                                                } catch (Exception unused) {
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        jSONObject = null;
                                    }
                                    if (!x3.h()) {
                                        string = x3.f6530c;
                                        i9 = x3.f6531d;
                                    }
                                    if (b0Var2 != null) {
                                        try {
                                            b0Var2.close();
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    if (string == null) {
                                        completionListener.onCompletion(jSONObject, null);
                                    } else {
                                        completionListener.onCompletion(jSONObject, new Error("", Error.HTTPNotOK, i9, string));
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                });
                return;
            }
            TTVideoEngineLog.i(TAG, "_startTask status error, return. " + this.mStatus);
        }
    }

    public static void enableTLSv1_2(boolean z3) {
        if (mTLSv1_2 != z3) {
            mTLSv1_2 = z3;
            mClientParamsChanged = true;
        }
    }

    public static void isRetryWhenFail(int i7) {
        e.p(i7, "isRetryWhenFail:", TAG);
        if (i7 >= 0) {
            if (i7 > 1) {
                return;
            }
            mIsRetryWhenFail = i7 == 1;
        }
    }

    public static void setMaxRetryTimeOut(int i7) {
        e.p(i7, "setMaxRetryTimeOut:", TAG);
        if (i7 < 0 || i7 > 60) {
            mMaxRetryTimeOut = 10;
        } else {
            mMaxRetryTimeOut = i7;
        }
    }

    private void setupClient() {
        if (mClientParamsChanged) {
            mClient = null;
        }
        if (mClient == null) {
            M m3 = new M();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            m3.b(10L, timeUnit);
            m3.f(10L, timeUnit);
            m3.d(10L, timeUnit);
            if (mTLSv1_2) {
                try {
                    SSLContext sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, null, null);
                    TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                    trustManagerFactory.init((KeyStore) null);
                    X509TrustManager x509TrustManager = (X509TrustManager) trustManagerFactory.getTrustManagers()[0];
                    C0608p connectionSpec = C0608p.f6622e;
                    Intrinsics.checkNotNullParameter(connectionSpec, "connectionSpec");
                    C0608p c0608p = new C0608p(connectionSpec.f6625a, connectionSpec.f6626b, connectionSpec.f6627c, connectionSpec.f6628d);
                    ArrayList connectionSpecs = new ArrayList();
                    connectionSpecs.add(c0608p);
                    connectionSpecs.add(C0608p.f6623f);
                    connectionSpecs.add(C0608p.f6624g);
                    Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
                    if (!Intrinsics.areEqual(connectionSpecs, m3.f6454r)) {
                        m3.f6438B = null;
                    }
                    m3.f6454r = c.w(connectionSpecs);
                    m3.e(new TLSSocketFactory(sSLContext.getSocketFactory()), x509TrustManager);
                    TTVideoEngineLog.i(TAG, "tls1.2 enabled");
                } catch (Exception unused) {
                    TTVideoEngineLog.e(TAG, "enable tls1.2 error");
                }
            }
            mClient = new N(m3);
            mClientParamsChanged = false;
        }
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public void cancel() {
        InterfaceC0602j interfaceC0602j = this.mCall;
        if (interfaceC0602j == null || ((j) interfaceC0602j).f7660o) {
            return;
        }
        ((j) this.mCall).cancel();
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public void startTask(String str, Map<String, String> map, TTVNetClient.CompletionListener completionListener) {
        synchronized (TTHTTPNetwork.class) {
            setupClient();
        }
        P p7 = new P();
        p7.j(str);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    p7.d(entry.getKey(), entry.getValue());
                }
            }
        }
        _startTask(p7.b(), completionListener);
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public void startTask(String str, Map<String, String> map, JSONObject jSONObject, int i7, TTVNetClient.CompletionListener completionListener) {
        synchronized (TTHTTPNetwork.class) {
            setupClient();
        }
        P p7 = new P();
        p7.j(str);
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    p7.a(entry.getKey(), entry.getValue());
                }
            }
        }
        if (i7 == 1) {
            p7.g(V.create(JSON, String.valueOf(jSONObject)));
        }
        _startTask(p7.b(), completionListener);
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public void startTask(String str, final TTVNetClient.CompletionListener completionListener) {
        synchronized (TTHTTPNetwork.class) {
            setupClient();
        }
        P p7 = new P();
        p7.j(str);
        j jVarB = mClient.b(p7.b());
        this.mCall = jVarB;
        jVarB.c(new InterfaceC0603k() { // from class: com.ss.ttvideoengine.net.TTHTTPNetwork.1
            @Override // Pb.InterfaceC0603k
            public void onFailure(InterfaceC0602j interfaceC0602j, IOException iOException) {
                TTHTTPNetwork.this.mStatus = 2;
                completionListener.onCompletion(null, new Error("", Error.HTTPNotOK, iOException.toString()));
            }

            @Override // Pb.InterfaceC0603k
            public void onResponse(InterfaceC0602j interfaceC0602j, X x3) throws Throwable {
                b0 b0Var;
                Throwable th;
                int i7;
                JSONObject jSONObject;
                try {
                    b0Var = x3.f6534g;
                } catch (Throwable th2) {
                    b0Var = null;
                    th = th2;
                }
                try {
                    try {
                        i7 = -1;
                        jSONObject = new JSONObject(b0Var.string());
                        e = null;
                    } catch (Exception e2) {
                        e = e2;
                        TTVideoEngineLog.d(e);
                        i7 = -9979;
                        jSONObject = null;
                    }
                    if (e == null && !x3.h()) {
                        e = new Exception("http fail");
                        i7 = x3.f6531d;
                    }
                    if (b0Var != null) {
                        try {
                            b0Var.close();
                        } catch (Exception unused) {
                        }
                    }
                    if (e == null) {
                        completionListener.onCompletion(jSONObject, null);
                    } else {
                        completionListener.onCompletion(jSONObject, new Error("", i7, e.toString()));
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (b0Var != null) {
                        try {
                            b0Var.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            }
        });
    }

    @Override // com.ss.ttvideoengine.net.TTVNetClient
    public void startTask(String str, Map<String, String> map, JSONObject jSONObject, int i7, final TTVNetClient.RawCompletionListener rawCompletionListener) {
        synchronized (TTHTTPNetwork.class) {
            setupClient();
        }
        P p7 = new P();
        p7.j(str);
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    p7.a(entry.getKey(), entry.getValue());
                }
            }
        }
        if (i7 == 1) {
            p7.g(V.create(JSON, String.valueOf(jSONObject)));
        }
        j jVarB = mClient.b(p7.b());
        this.mCall = jVarB;
        jVarB.c(new InterfaceC0603k() { // from class: com.ss.ttvideoengine.net.TTHTTPNetwork.3
            @Override // Pb.InterfaceC0603k
            public void onFailure(InterfaceC0602j interfaceC0602j, IOException iOException) {
                TTVideoEngineLog.d(TTHTTPNetwork.TAG, "startTask onFailure: " + iOException.toString());
                rawCompletionListener.onCompletion(null, new Error("", Error.HTTPNotOK, iOException.toString()));
            }

            @Override // Pb.InterfaceC0603k
            public void onResponse(InterfaceC0602j interfaceC0602j, X x3) throws Throwable {
                b0 b0Var;
                int i9;
                String str2;
                b0 b0Var2 = null;
                try {
                    b0Var = x3.f6534g;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    String strString = b0Var.string();
                    TTVideoEngineLog.d(TTHTTPNetwork.TAG, "startTask onResponse body:" + strString);
                    if (x3.h()) {
                        i9 = -1;
                        str2 = null;
                    } else {
                        str2 = x3.f6530c;
                        i9 = x3.f6531d;
                    }
                    b0Var.close();
                    if (str2 == null) {
                        rawCompletionListener.onCompletion(strString, null);
                    } else if (i9 == -9979) {
                        rawCompletionListener.onCompletion(null, new Error("", Error.ParseJsonError, i9, str2));
                    } else {
                        rawCompletionListener.onCompletion(strString, new Error("", Error.HTTPNotOK, i9, str2));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    b0Var2 = b0Var;
                    if (b0Var2 != null) {
                        b0Var2.close();
                    }
                    throw th;
                }
            }
        });
    }
}
