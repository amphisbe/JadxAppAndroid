package com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy;

import android.text.TextUtils;
import com.bytedance.sdk.component.ed.ZAy.CjQ;
import com.bytedance.sdk.component.ed.ZAy.QgL;
import com.bytedance.sdk.component.ed.ZAy.TH;
import com.bytedance.sdk.component.ed.ZAy.bzE;
import com.bytedance.sdk.component.ed.ZAy.par;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class ed implements com.bytedance.sdk.component.ed.ZAy.ed {

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static List<Object> f18240pc;
    private AtomicBoolean JXf = new AtomicBoolean(false);
    QgL ZAy;
    com.bytedance.sdk.component.ed.ZAy.pc ed;

    static {
        try {
            f18240pc = new ArrayList();
            Class<?> cls = Class.forName("com.android.okhttp.Protocol");
            Enum enumValueOf = Enum.valueOf(cls, "HTTP_1_1");
            if (enumValueOf != null) {
                f18240pc.add(enumValueOf);
            }
            Enum enumValueOf2 = Enum.valueOf(cls, "HTTP_2");
            if (enumValueOf2 != null) {
                f18240pc.add(enumValueOf2);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public ed(QgL qgL, com.bytedance.sdk.component.ed.ZAy.pc pcVar) {
        this.ZAy = qgL;
        this.ed = pcVar;
    }

    private boolean ys() {
        if (this.ZAy.pc() == null) {
            return false;
        }
        return this.ZAy.pc().containsKey(CommonGatewayClient.HEADER_CONTENT_TYPE);
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.ed
    public void JXf() {
        this.JXf.set(true);
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.ed
    public QgL ZAy() {
        return this.ZAy;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.ed
    public bzE ed() throws IOException {
        List<com.bytedance.sdk.component.ed.ZAy.CjQ> list;
        com.bytedance.sdk.component.JXf.ZAy.ZAy zAy;
        QgL qgL = this.ZAy;
        if (qgL != null && (zAy = qgL.ed) != null) {
            if (zAy.bzE() == 0) {
                this.ZAy.ed.GEA();
            }
            this.ZAy.ed.ZAy();
        }
        this.ed.JXf().remove(this);
        this.ed.pc().add(this);
        com.bytedance.sdk.component.ed.ZAy.pc pcVar = this.ed;
        if (pcVar instanceof HFI) {
            if (this.ed.pc().size() + pcVar.JXf().size() > this.ed.ZAy() || this.JXf.get()) {
                this.ed.pc().remove(this);
                return new CjQ(CjQ.ZAy, "Maximum number of requests exceeded", this.ZAy);
            }
        }
        try {
            par parVar = this.ZAy.ZAy;
            if (parVar == null || (list = parVar.ZAy) == null || list.size() <= 0) {
                return ZAy(this.ZAy);
            }
            ArrayList arrayList = new ArrayList(this.ZAy.ZAy.ZAy);
            arrayList.add(new com.bytedance.sdk.component.ed.ZAy.CjQ() { // from class: com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy.ed.1
                @Override // com.bytedance.sdk.component.ed.ZAy.CjQ
                public bzE ZAy(CjQ.ZAy zAy2) throws IOException {
                    return ed.this.ZAy(zAy2.ZAy());
                }
            });
            return ((com.bytedance.sdk.component.ed.ZAy.CjQ) arrayList.get(0)).ZAy(new JXf(arrayList, this.ZAy));
        } catch (Throwable th) {
            throw new IOException(th.getMessage());
        }
    }

    /* JADX INFO: renamed from: pc, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.component.ed.ZAy.ed clone() {
        return new ed(this.ZAy, this.ed);
    }

    private boolean ZAy(TH th) {
        QgL qgL;
        byte[] bArr;
        return th != null && (qgL = this.ZAy) != null && "POST".equalsIgnoreCase(qgL.JXf()) && th.HFI == TH.ZAy.BYTE_ARRAY_TYPE && (bArr = th.ys) != null && bArr.length > 0;
    }

    public bzE ZAy(QgL qgL) throws IOException {
        return ZAy(qgL, com.bytedance.sdk.component.qQ.ZAy.ys());
    }

    public bzE ZAy(QgL qgL, boolean z3) throws IOException {
        HttpURLConnection httpURLConnection;
        IOException e2;
        String strZAy;
        int responseCode = CjQ.ZAy;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(qgL.ed().ZAy().toString()).openConnection();
                if (z3) {
                    try {
                        if (!"setting".equals(qgL.HFI()) && !"gecko".equals(qgL.HFI()) && !"load_ug_t".equals(qgL.HFI())) {
                            ZAy(httpURLConnection);
                        }
                    } catch (IOException e10) {
                        e2 = e10;
                        if (responseCode == -1 && z3) {
                            bzE bzeZAy = ZAy(qgL, false);
                            this.ed.pc().remove(this);
                            return bzeZAy;
                        }
                        strZAy = ZAy(httpURLConnection, e2);
                        this.ed.pc().remove(this);
                    } catch (Exception e11) {
                        e = e11;
                        httpURLConnection2 = httpURLConnection;
                        strZAy = ZAy(httpURLConnection2, e);
                        this.ed.pc().remove(this);
                    }
                }
                if (qgL.pc() != null && qgL.pc().size() > 0) {
                    for (Map.Entry<String, List<String>> entry : qgL.pc().entrySet()) {
                        String key = entry.getKey();
                        for (String str : entry.getValue()) {
                            if ("_disable_retry".equals(key) && "1".equals(str)) {
                                ed(httpURLConnection);
                            } else {
                                httpURLConnection.addRequestProperty(key, str);
                            }
                        }
                    }
                }
                par parVar = qgL.ZAy;
                if (parVar != null) {
                    TimeUnit timeUnit = parVar.JXf;
                    if (timeUnit != null) {
                        httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(parVar.ed));
                    }
                    par parVar2 = qgL.ZAy;
                    if (parVar2.JXf != null) {
                        httpURLConnection.setReadTimeout((int) parVar2.ys.toMillis(parVar2.f18244pc));
                    }
                }
                if (qgL.CjQ() == null) {
                    httpURLConnection.setRequestMethod("GET");
                } else {
                    if (!ys() && qgL.CjQ().JXf != null) {
                        httpURLConnection.addRequestProperty(CommonGatewayClient.HEADER_CONTENT_TYPE, qgL.CjQ().JXf.ZAy());
                    }
                    httpURLConnection.setRequestMethod(qgL.JXf());
                    if ("POST".equalsIgnoreCase(qgL.JXf())) {
                        OutputStream outputStream = httpURLConnection.getOutputStream();
                        if (ZAy(qgL.CjQ())) {
                            outputStream.write(qgL.CjQ().ys);
                        } else if (ed(qgL.CjQ())) {
                            outputStream.write(qgL.CjQ().f18236pc.getBytes());
                        }
                        outputStream.flush();
                        outputStream.close();
                    }
                }
                com.bytedance.sdk.component.JXf.ZAy.ZAy zAy = qgL.ed;
                if (zAy != null) {
                    zAy.ed();
                }
                httpURLConnection.connect();
                com.bytedance.sdk.component.JXf.ZAy.ZAy zAy2 = qgL.ed;
                if (zAy2 != null) {
                    zAy2.JXf();
                }
                responseCode = httpURLConnection.getResponseCode();
                com.bytedance.sdk.component.JXf.ZAy.ZAy zAy3 = qgL.ed;
                if (zAy3 != null) {
                    zAy3.ys();
                }
            } catch (IOException e12) {
                httpURLConnection = null;
                e2 = e12;
            } catch (Exception e13) {
                e = e13;
            }
            if (this.JXf.get()) {
                httpURLConnection.disconnect();
                this.ed.pc().remove(this);
                strZAy = "internal error";
                return new CjQ(responseCode, strZAy, qgL);
            }
            CjQ cjQ = new CjQ(httpURLConnection, qgL);
            this.ed.pc().remove(this);
            return cjQ;
        } catch (Throwable th) {
            this.ed.pc().remove(this);
            throw th;
        }
    }

    private boolean ed(TH th) {
        QgL qgL;
        return (th == null || (qgL = this.ZAy) == null || !"POST".equalsIgnoreCase(qgL.JXf()) || th.HFI != TH.ZAy.STRING_TYPE || TextUtils.isEmpty(th.f18236pc)) ? false : true;
    }

    private static void ed(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            obj2.getClass().getDeclaredMethod("setRetryOnConnectionFailure", Boolean.TYPE).invoke(obj2, Boolean.FALSE);
        } catch (Exception unused) {
        }
    }

    private static String ZAy(HttpURLConnection httpURLConnection, Exception exc) {
        try {
            return httpURLConnection.getErrorStream().toString();
        } catch (Throwable unused) {
            return exc.getMessage();
        }
    }

    private static void ZAy(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (f18240pc.size() == 2) {
                obj2.getClass().getDeclaredMethod("setProtocols", List.class).invoke(obj2, f18240pc);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.ed
    public void ZAy(final com.bytedance.sdk.component.ed.ZAy.JXf jXf) {
        com.bytedance.sdk.component.JXf.ZAy.ZAy zAy;
        QgL qgL = this.ZAy;
        if (qgL != null && (zAy = qgL.ed) != null) {
            zAy.GEA();
        }
        this.ed.ed().submit(new com.bytedance.sdk.component.CjQ.JXf.ed(this.ZAy.qQ(), this.ZAy.HFI()) { // from class: com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy.ed.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    bzE bzeEd = ed.this.ed();
                    if (bzeEd == null) {
                        jXf.ZAy(ed.this, new IOException("response is null"));
                    } else {
                        jXf.ZAy(ed.this, bzeEd);
                    }
                } catch (IOException e2) {
                    jXf.ZAy(ed.this, e2);
                }
            }
        });
    }
}
