package com.bytedance.bdtracker;

import android.app.Application;
import android.content.pm.PackageInfo;
import android.os.AsyncTask;
import android.os.Build;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import com.bytedance.applog.IPicker;
import com.bytedance.applog.simulate.SimulateLaunchActivity;
import com.bytedance.bdtracker.l0;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class r3 extends AsyncTask<Void, Void, JSONObject> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17913f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f17914g;

    public r3(d dVar) {
        this.f17914g = dVar;
        dVar.k.f17847a = SimulateLaunchActivity.entryUrlPrefix;
        this.f17913f = SimulateLaunchActivity.entryType;
        this.f17910c = SimulateLaunchActivity.entryQrParam;
        this.f17912e = dVar.getDid();
        String str = (String) dVar.getHeaderValue(IVideoEventLogger.LOG_CALLBCK_RESOLUTION, null, String.class);
        if (l0.b.d(str)) {
            String[] strArrSplit = str.split(TextureRenderKeys.KEY_IS_X);
            this.f17909b = Integer.parseInt(strArrSplit[0]);
            this.f17908a = Integer.parseInt(strArrSplit[1]);
        }
        PackageInfo packageInfoA = t4.a(dVar.f17471n, dVar.f17471n.getApplicationInfo().packageName, 0);
        this.f17911d = packageInfoA != null ? packageInfoA.versionName : "1.0.0";
        dVar.f17455D.debug(Collections.singletonList("SimulateLoginTask"), "Simulate task init success", new Object[0]);
    }

    public static void a(d dVar) {
        new r3(dVar).execute(new Void[0]);
    }

    @Override // android.os.AsyncTask
    public JSONObject doInBackground(Void[] voidArr) throws JSONException {
        String str;
        JSONObject jSONObject;
        int i7;
        if (SimulateLaunchActivity.entryMode == 0) {
            d dVar = this.f17914g;
            o3 o3Var = dVar.k;
            String str2 = dVar.f17470m;
            String str3 = this.f17911d;
            int i9 = this.f17908a;
            int i10 = this.f17909b;
            String str4 = this.f17912e;
            String str5 = this.f17910c;
            o3Var.f17848b.f17455D.debug(11, "Start to login simulator with device id:{} and qrParam:{}...", str4, str5);
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONObject jSONObjectA = o3.a(str2, str3);
                jSONObjectA.put("width", i9);
                jSONObjectA.put("height", i10);
                jSONObjectA.put("device_id", str4);
                jSONObject2.put("header", jSONObjectA);
                jSONObject2.put("qr_param", str5);
                HashMap<String, String> mapA = o3Var.a();
                try {
                    String str6 = new String(o3Var.f17848b.getNetClient().execute((byte) 1, o3Var.f17847a + "/simulator/mobile/login", jSONObject2, mapA, (byte) 0, true, 60000));
                    o3Var.f17848b.f17455D.debug(11, "Login simulator with response:{}", str6);
                    if (!l0.b.c(str6)) {
                        return new JSONObject(str6);
                    }
                } catch (Throwable th) {
                    o3Var.f17848b.f17455D.error(11, "Login simulator failed", th, new Object[0]);
                }
            } catch (Throwable th2) {
                o3Var.f17848b.f17455D.error(11, "JSON handle failed", th2, new Object[0]);
            }
        } else {
            d dVar2 = this.f17914g;
            o3 o3Var2 = dVar2.k;
            String str7 = dVar2.f17470m;
            String str8 = this.f17911d;
            int i11 = this.f17908a;
            int i12 = this.f17909b;
            String str9 = this.f17912e;
            o3Var2.f17848b.f17455D.debug(11, "Start to login simulator with device id:{}...", str9);
            JSONObject jSONObject3 = new JSONObject();
            try {
                JSONObject jSONObjectA2 = o3.a(str7, str8);
                l0.b.a(jSONObjectA2, o3Var2.f17848b.getHeader());
                jSONObjectA2.put("width", i11);
                jSONObjectA2.put("height", i12);
                jSONObjectA2.put("device_id", str9);
                jSONObjectA2.put("device_model", Build.MODEL);
                jSONObject3.put("header", jSONObjectA2);
                HashMap<String, String> mapA2 = o3Var2.a();
                String string = "";
                String str10 = null;
                while (true) {
                    if (!isCancelled()) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            jSONObject3.put("sync_id", string);
                            str = new String(o3Var2.f17848b.getNetClient().execute((byte) 1, o3Var2.f17847a + "/simulator/limited_mobile/try_link", jSONObject3, mapA2, (byte) 0, true, 60000));
                            try {
                                jSONObject = new JSONObject(str);
                                i7 = jSONObject.getJSONObject("data").getInt("retry");
                            } catch (Throwable th3) {
                                th = th3;
                                str10 = str;
                                o3Var2.f17848b.f17455D.error(11, "Post to simulate login failed", th, new Object[0]);
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        if (i7 == 0) {
                            break;
                        }
                        if (i7 == 2) {
                            str10 = str;
                            break;
                        }
                        string = jSONObject.getJSONObject("data").getString("sync_id");
                        str10 = str;
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (jCurrentTimeMillis2 < 1000) {
                            try {
                                Thread.sleep(1000 - jCurrentTimeMillis2);
                            } catch (InterruptedException e2) {
                                o3Var2.f17848b.f17455D.error(11, "Sleep interrupted", e2, new Object[0]);
                            }
                        }
                    } else {
                        break;
                    }
                }
                o3Var2.f17848b.f17455D.debug(11, "Login simulator with response:{}", str10);
                if (!l0.b.c(str10)) {
                    try {
                        return new JSONObject(str10);
                    } catch (Throwable th5) {
                        o3Var2.f17848b.f17455D.error(11, "JSON handle failed", th5, new Object[0]);
                    }
                }
            } catch (Throwable th6) {
                o3Var2.f17848b.f17455D.error(11, "JSON handle failed", th6, new Object[0]);
            }
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        int iIndexOf;
        JSONObject jSONObject2 = jSONObject;
        this.f17914g.f17455D.debug(Collections.singletonList("SimulateLoginTask"), "Simulate login with response: {}", jSONObject2);
        if (jSONObject2 == null) {
            Toast.makeText(this.f17914g.f17471n, "Launch event verification failed for server no response", 1).show();
            return;
        }
        String strOptString = jSONObject2.optString(PglCryptUtils.KEY_MESSAGE);
        String strOptString2 = jSONObject2.optString("Set-Cookie");
        int iOptInt = jSONObject2.optInt(NotificationCompat.CATEGORY_STATUS);
        if (l0.b.d(strOptString2) && (iIndexOf = strOptString2.indexOf(";")) >= 0) {
            strOptString2 = strOptString2.substring(0, iIndexOf);
        }
        if (SimulateLaunchActivity.entryMode == 1 && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("data")) != null) {
            this.f17913f = jSONObjectOptJSONObject.optString("mode", "").equals("log") ? SimulateLaunchActivity.DEBUG_LOG : SimulateLaunchActivity.BIND_QUERY;
        }
        if (iOptInt == 0 && "OK".equals(strOptString)) {
            if (SimulateLaunchActivity.DEBUG_LOG.equals(this.f17913f)) {
                this.f17914g.setRangersEventVerifyEnable(true, strOptString2);
                return;
            }
            IPicker picker = (this.f17914g.getInitConfig() == null || this.f17914g.getInitConfig().getPicker() == null) ? null : this.f17914g.getInitConfig().getPicker();
            if (picker != null) {
                picker.setMarqueeCookie(strOptString2);
            }
            this.f17914g.startSimulator(strOptString2);
            return;
        }
        if (iOptInt == 0 || !l0.b.d(jSONObject2.optString(PglCryptUtils.KEY_MESSAGE))) {
            this.f17914g.f17455D.warn(Collections.singletonList("SimulateLoginTask"), "Start simulator failed, please check server response: {}", jSONObject2);
            return;
        }
        Application application = this.f17914g.f17471n;
        StringBuilder sbA = a.a("Launch event verify failed: ");
        sbA.append(jSONObject2.optString(PglCryptUtils.KEY_MESSAGE));
        Toast.makeText(application, sbA.toString(), 1).show();
    }
}
