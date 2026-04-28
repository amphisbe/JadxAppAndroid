package com.bytedance.sdk.a.a;

import android.content.SharedPreferences;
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
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f18099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f18100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f18101c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f18103e = "StrategyCenter";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f18102d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f18104f = new Runnable() { // from class: com.bytedance.sdk.a.a.c.2
        @Override // java.lang.Runnable
        public final void run() {
            final c cVar = c.this;
            d dVar = cVar.f18100b;
            if (dVar == null || dVar.e() == null || cVar.f18100b.f() == null) {
                return;
            }
            cVar.f18100b.a().execute(new Runnable() { // from class: com.bytedance.sdk.a.a.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    OutputStream outputStream;
                    c cVar2 = c.this;
                    cVar2.f18102d++;
                    try {
                        a aVar = cVar2.f18101c;
                        if (aVar != null) {
                            aVar.a();
                        }
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(c.this.f18100b.e()).openConnection();
                        if (c.this.f18100b.g() != null && c.this.f18100b.g().size() > 0) {
                            for (Map.Entry<String, String> entry : c.this.f18100b.g().entrySet()) {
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
                        try {
                            outputStream.write(c.this.f18100b.f().toString().getBytes());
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
                                JSONObject jSONObjectA = c.this.f18100b.a(new JSONObject(stringBuffer.toString()));
                                SharedPreferences sharedPreferencesA = c.this.f18099a.a();
                                if (sharedPreferencesA != null) {
                                    SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
                                    editorEdit.clear();
                                    editorEdit.commit();
                                }
                                c.this.f18099a.a(jSONObjectA);
                                a aVar2 = c.this.f18101c;
                                if (aVar2 != null) {
                                    aVar2.b();
                                }
                            } else {
                                a aVar3 = c.this.f18101c;
                                if (aVar3 != null) {
                                    aVar3.a(responseCode, httpURLConnection.getResponseMessage());
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        Log.e("StrategyCenter", th3.getMessage() == null ? "error " : th3.getMessage());
                        a aVar4 = c.this.f18101c;
                        if (aVar4 != null) {
                            aVar4.a(-1, th3.getMessage());
                        }
                    }
                    b bVar = c.this.f18099a;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        SharedPreferences sharedPreferencesA2 = bVar.a();
                        if (sharedPreferencesA2 != null) {
                            SharedPreferences.Editor editorEdit2 = sharedPreferencesA2.edit();
                            editorEdit2.putLong("local_last_update_time", jCurrentTimeMillis);
                            editorEdit2.apply();
                        }
                    } catch (Throwable th4) {
                        Log.e("SPUnit", th4.getMessage());
                    }
                    c.this.a();
                }
            });
        }
    };

    public c(d dVar) {
        this.f18099a = null;
        e eVar = new e(dVar);
        this.f18100b = eVar;
        String strC = eVar.c();
        if (!TextUtils.isEmpty(strC) && !strC.startsWith("pag")) {
            strC = "pag_".concat(strC);
        }
        this.f18099a = new b(this.f18100b.b(), strC);
    }

    public final void a() {
        if (this.f18100b != null) {
            b bVar = this.f18099a;
            int i7 = Constants.ONE_HOUR;
            int iA = bVar.a("req_interval", Constants.ONE_HOUR);
            long jA = this.f18099a.a("local_last_update_time");
            if (iA >= 600000 && iA <= 86400000) {
                i7 = iA;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - jA;
            Log.i("StrategyCenter", "before  realInterval=".concat(String.valueOf(jCurrentTimeMillis)));
            long j = 0;
            if (jCurrentTimeMillis >= 0) {
                long j9 = i7;
                if (jCurrentTimeMillis <= j9) {
                    j = j9 - jCurrentTimeMillis;
                }
            }
            Log.i("StrategyCenter", "after  realInterval=".concat(String.valueOf(j)));
            this.f18100b.d().removeCallbacks(this.f18104f);
            if (this.f18102d > 24) {
                return;
            }
            this.f18100b.d().postDelayed(this.f18104f, j);
        }
    }
}
