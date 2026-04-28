package com.ss.mediakit.net;

import Pb.I;
import Pb.InterfaceC0602j;
import Pb.InterfaceC0603k;
import Pb.J;
import Pb.M;
import Pb.N;
import Pb.P;
import Pb.V;
import Pb.X;
import Pb.b0;
import Tb.j;
import com.ss.mediakit.net.AVMDLNetClient;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class AVMDLHTTPNetwork extends AVMDLNetClient {
    private static final int HTTP_TIME_OUT = 10;
    public static final J JSON;
    private static N mClient;
    private InterfaceC0602j mCall;

    static {
        Pattern pattern = J.f6422d;
        JSON = I.b("application/json");
    }

    @Override // com.ss.mediakit.net.AVMDLNetClient
    public void cancel() {
        InterfaceC0602j interfaceC0602j = this.mCall;
        if (interfaceC0602j == null || ((j) interfaceC0602j).f7660o) {
            return;
        }
        ((j) this.mCall).cancel();
    }

    @Override // com.ss.mediakit.net.AVMDLNetClient
    public void startTask(String str, Map<String, String> map, final AVMDLNetClient.CompletionListener completionListener) {
        synchronized (AVMDLHTTPNetwork.class) {
            try {
                if (mClient == null) {
                    M mA = new N().a();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    mA.b(10L, timeUnit);
                    mA.f(10L, timeUnit);
                    mA.d(10L, timeUnit);
                    mClient = new N(mA);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        P p7 = new P();
        p7.j(str);
        if (map != null) {
            for (String str2 : map.keySet()) {
                p7.d(str2, map.get(str2));
            }
        }
        j jVarB = mClient.b(p7.b());
        this.mCall = jVarB;
        jVarB.c(new InterfaceC0603k() { // from class: com.ss.mediakit.net.AVMDLHTTPNetwork.1
            @Override // Pb.InterfaceC0603k
            public void onFailure(InterfaceC0602j interfaceC0602j, IOException iOException) {
                completionListener.onCompletion(null, new Error(0, null, null, iOException.toString()));
            }

            @Override // Pb.InterfaceC0603k
            public void onResponse(InterfaceC0602j interfaceC0602j, X x3) throws Throwable {
                b0 b0Var;
                Throwable th2;
                JSONObject jSONObject;
                try {
                    b0Var = x3.f6534g;
                    try {
                        try {
                            jSONObject = new JSONObject(b0Var.string());
                            e = null;
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                            jSONObject = null;
                        }
                        if (e == null && !x3.h()) {
                            e = new Exception("http fail");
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
                            completionListener.onCompletion(jSONObject, new Error(0, null, null, e.toString()));
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        if (b0Var != null) {
                            try {
                                b0Var.close();
                            } catch (Exception unused2) {
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    b0Var = null;
                    th2 = th4;
                }
            }
        });
    }

    @Override // com.ss.mediakit.net.AVMDLNetClient
    public void startTask(String str, Map<String, String> map, JSONObject jSONObject, int i7, final AVMDLNetClient.CompletionListener completionListener) {
        synchronized (AVMDLHTTPNetwork.class) {
            try {
                if (mClient == null) {
                    M mA = new N().a();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    mA.b(10L, timeUnit);
                    mA.f(10L, timeUnit);
                    mA.d(10L, timeUnit);
                    mClient = new N(mA);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        P p7 = new P();
        p7.j(str);
        if (map != null && map.size() > 0) {
            for (String str2 : map.keySet()) {
                p7.a(str2, map.get(str2));
            }
        }
        if (i7 == 1) {
            p7.g(V.create(JSON, String.valueOf(jSONObject)));
        }
        j jVarB = mClient.b(p7.b());
        this.mCall = jVarB;
        jVarB.c(new InterfaceC0603k() { // from class: com.ss.mediakit.net.AVMDLHTTPNetwork.2
            @Override // Pb.InterfaceC0603k
            public void onFailure(InterfaceC0602j interfaceC0602j, IOException iOException) {
                completionListener.onCompletion(null, new Error(0, null, null, iOException.toString()));
            }

            @Override // Pb.InterfaceC0603k
            public void onResponse(InterfaceC0602j interfaceC0602j, X x3) throws Throwable {
                b0 b0Var;
                Throwable th2;
                String string;
                JSONObject jSONObject2;
                try {
                    b0Var = x3.f6534g;
                } catch (Throwable th3) {
                    b0Var = null;
                    th2 = th3;
                }
                try {
                    try {
                        jSONObject2 = new JSONObject(b0Var.string());
                        string = null;
                    } catch (Exception e2) {
                        string = e2.toString();
                        e2.printStackTrace();
                        jSONObject2 = null;
                    }
                    if (!x3.h()) {
                        string = x3.f6530c;
                    }
                    if (b0Var != null) {
                        try {
                            b0Var.close();
                        } catch (Exception unused) {
                        }
                    }
                    if (string == null) {
                        completionListener.onCompletion(jSONObject2, null);
                    } else {
                        completionListener.onCompletion(jSONObject2, new Error(0, null, null, string.toString()));
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    if (b0Var != null) {
                        try {
                            b0Var.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th2;
                }
            }
        });
    }
}
