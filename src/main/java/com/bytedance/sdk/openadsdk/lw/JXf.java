package com.bytedance.sdk.openadsdk.lw;

import android.text.TextUtils;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private pc JXf;
    private ed ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private ZAy f18616pc;
    private final String ZAy = "StrategyCenter";
    private int ys = 0;
    private Runnable HFI = new Runnable() { // from class: com.bytedance.sdk.openadsdk.lw.JXf.2
        @Override // java.lang.Runnable
        public void run() {
            JXf.this.ed();
        }
    };

    public JXf(pc pcVar) {
        this.ed = null;
        ys ysVar = new ys(pcVar);
        this.JXf = ysVar;
        String strJXf = ysVar.JXf();
        if (!TextUtils.isEmpty(strJXf) && !strJXf.startsWith("pag")) {
            strJXf = "pag_".concat(strJXf);
        }
        this.ed = new ed(this.JXf.ed(), strJXf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ed() {
        pc pcVar = this.JXf;
        if (pcVar == null || pcVar.ys() == null || this.JXf.HFI() == null) {
            return;
        }
        this.JXf.ZAy().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.lw.JXf.1
            @Override // java.lang.Runnable
            public void run() {
                HttpURLConnection httpURLConnection;
                OutputStream outputStream;
                JXf.this.ys++;
                try {
                    if (JXf.this.f18616pc != null) {
                        JXf.this.f18616pc.ZAy();
                    }
                    httpURLConnection = (HttpURLConnection) new URL(JXf.this.JXf.ys()).openConnection();
                    if (JXf.this.JXf.qQ() != null && JXf.this.JXf.qQ().size() > 0) {
                        for (Map.Entry<String, String> entry : JXf.this.JXf.qQ().entrySet()) {
                            httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                        }
                    }
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty(CommonGatewayClient.HEADER_CONTENT_TYPE, "application/json");
                    try {
                        outputStream = httpURLConnection.getOutputStream();
                    } catch (Throwable th) {
                        th = th;
                        outputStream = null;
                    }
                } catch (Throwable th2) {
                    Log.e("StrategyCenter", th2.getMessage() == null ? "error " : th2.getMessage());
                    if (JXf.this.f18616pc != null) {
                        JXf.this.f18616pc.ZAy(-1, th2.getMessage());
                    }
                }
                try {
                    outputStream.write(JXf.this.JXf.HFI().toString().getBytes());
                    outputStream.close();
                    int responseCode = httpURLConnection.getResponseCode();
                    Log.i("StrategyCenter", "executing strategy fetch");
                    if (responseCode == 200) {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        StringBuffer stringBuffer = new StringBuffer();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            } else {
                                stringBuffer.append(line);
                            }
                        }
                        bufferedReader.close();
                        JSONObject jSONObjectZAy = JXf.this.JXf.ZAy(new JSONObject(stringBuffer.toString()));
                        JXf.this.ed.ZAy();
                        JXf.this.ed.ZAy(jSONObjectZAy);
                        if (JXf.this.f18616pc != null) {
                            JXf.this.f18616pc.ed();
                        }
                    } else if (JXf.this.f18616pc != null) {
                        JXf.this.f18616pc.ZAy(responseCode, httpURLConnection.getResponseMessage());
                    }
                    JXf.this.ed.ZAy("local_last_update_time", System.currentTimeMillis());
                    JXf.this.ZAy();
                } catch (Throwable th3) {
                    th = th3;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    throw th;
                }
            }
        });
    }

    public void ZAy(ZAy zAy) {
        this.f18616pc = zAy;
    }

    public void ZAy() {
        if (this.JXf != null) {
            ed edVar = this.ed;
            int i7 = Constants.ONE_HOUR;
            int iZAy = edVar.ZAy("req_interval", Constants.ONE_HOUR);
            long j = 0;
            long jEd = this.ed.ed("local_last_update_time", 0L);
            if (iZAy >= 600000 && iZAy <= 86400000) {
                i7 = iZAy;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - jEd;
            Log.i("StrategyCenter", "before  realInterval=".concat(String.valueOf(jCurrentTimeMillis)));
            if (jCurrentTimeMillis >= 0) {
                long j9 = i7;
                if (jCurrentTimeMillis <= j9) {
                    j = j9 - jCurrentTimeMillis;
                }
            }
            Log.i("StrategyCenter", "after  realInterval=".concat(String.valueOf(j)));
            this.JXf.pc().removeCallbacks(this.HFI);
            if (this.ys > 24) {
                return;
            }
            this.JXf.pc().postDelayed(this.HFI, j);
        }
    }

    public int ZAy(String str, int i7) {
        ed edVar = this.ed;
        return edVar == null ? i7 : edVar.ZAy(str, i7);
    }

    public String ZAy(String str, String str2) {
        ed edVar = this.ed;
        return edVar == null ? str2 : edVar.ZAy(str, str2);
    }

    public boolean ZAy(String str, boolean z3) {
        ed edVar = this.ed;
        return edVar == null ? z3 : edVar.ZAy(str, z3);
    }
}
