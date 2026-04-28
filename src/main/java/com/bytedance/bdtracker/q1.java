package com.bytedance.bdtracker;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.applog.InitConfig;
import com.bytedance.applog.log.EventBus;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.log.LogUtils;
import com.bytedance.bdtracker.l0;
import com.bytedance.vodsetting.Module;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.vungle.ads.internal.ConfigManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f17880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InitConfig f17881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f17882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f17883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedPreferences f17884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile JSONObject f17885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile String f17886h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile JSONObject f17887i;
    public final Set<String> j;
    public final Set<String> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile HashSet<String> f17888l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f17889m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f17890n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f17891o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f17892p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f17893q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f17894r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f17895s;

    public class a implements EventBus.DataFetcher {
        public a() {
        }

        @Override // com.bytedance.applog.log.EventBus.DataFetcher
        public Object fetch() {
            String str;
            String str2;
            String str3;
            String str4;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject.put("appId", q1.this.f17880b.f17470m);
                long j = q1.this.f17884f.getLong("session_interval", 0L);
                if (j > 0) {
                    str = j + "ms";
                } else {
                    str = "--";
                }
                jSONObject2.put("后台会话时长", str);
                long j9 = q1.this.f17884f.getLong("batch_event_interval", 0L);
                if (j9 > 0) {
                    str2 = j9 + "ms";
                } else {
                    str2 = "--";
                }
                jSONObject2.put("事件上报周期", str2);
                long j10 = q1.this.f17884f.getLong("abtest_fetch_interval", 0L);
                if (j10 > 0) {
                    str3 = j10 + "ms";
                } else {
                    str3 = "--";
                }
                jSONObject2.put("AB实验更新周期", str3);
                jSONObject2.put("全埋点开关", q1.this.f17884f.getBoolean("bav_log_collect", false));
                jSONObject2.put("AB实验开关", q1.this.f17884f.getBoolean("bav_ab_config", false));
                jSONObject2.put("实时埋点事件", q1.this.f17884f.getString("real_time_events", "[]"));
                jSONObject2.put("禁止采集手机详情", q1.this.f17884f.getBoolean("forbid_report_phone_detail_info", false));
                long j11 = q1.this.f17884f.getLong(Module.CommonKey.FetchInterval, 0L);
                if (j11 > 0) {
                    str4 = j11 + "ms";
                } else {
                    str4 = "--";
                }
                jSONObject2.put("服务端配置更新周期", str4);
                jSONObject2.put("禁止内部监控开关", q1.this.f17884f.getBoolean("applog_disable_monitor", false));
                int i7 = q1.this.f17884f.getInt("batch_event_size", -1);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i7 >= 0 ? Integer.valueOf(i7) : "--");
                sb2.append("条");
                jSONObject2.put("事件累计上报数量", sb2.toString());
                jSONObject2.put("禁止采集的敏感字段", q1.this.f17884f.getString("sensitive_fields", "--"));
                jSONObject2.put("服务端黑名单事件", q1.this.k);
                jSONObject.put("config", jSONObject2);
            } catch (Throwable unused) {
            }
            return jSONObject;
        }
    }

    public q1(d dVar, Context context, InitConfig initConfig) {
        HashSet hashSet = new HashSet();
        this.j = hashSet;
        HashSet hashSet2 = new HashSet();
        this.k = hashSet2;
        this.f17889m = 0;
        this.f17890n = 27;
        this.f17891o = 0L;
        this.f17892p = 0;
        this.f17893q = 0L;
        this.f17894r = false;
        this.f17895s = 1;
        this.f17880b = dVar;
        this.f17879a = context;
        this.f17881c = initConfig;
        SharedPreferences sharedPreferencesA = f4.a(context, initConfig.getSpName(), 0);
        this.f17884f = sharedPreferencesA;
        this.f17882d = f4.a(context, b.a(dVar, "header_custom"), 0);
        this.f17883e = f4.a(context, b.a(dVar, "last_sp_session"), 0);
        Set<String> stringSet = sharedPreferencesA.getStringSet("block_events_v1", null);
        if (stringSet != null) {
            hashSet.addAll(stringSet);
        }
        Set<String> stringSet2 = sharedPreferencesA.getStringSet("block_events_v3", null);
        if (stringSet2 != null) {
            hashSet2.addAll(stringSet2);
        }
    }

    public JSONObject a() {
        JSONObject jSONObject = this.f17885g;
        if (jSONObject == null) {
            synchronized (this) {
                try {
                    jSONObject = new JSONObject(this.f17882d.getString("ab_configure", ""));
                } catch (Throwable unused) {
                }
                if (jSONObject == null) {
                    try {
                        jSONObject = new JSONObject();
                    } finally {
                    }
                }
                this.f17885g = jSONObject;
            }
        }
        return jSONObject;
    }

    public String b() {
        String channel = this.f17881c.getChannel();
        if (TextUtils.isEmpty(channel)) {
            channel = this.f17881c.getTweakedChannel();
        }
        if (!TextUtils.isEmpty(channel)) {
            return channel;
        }
        try {
            return this.f17879a.getPackageManager().getApplicationInfo(this.f17879a.getPackageName(), 128).metaData.getString("UMENG_CHANNEL");
        } catch (Throwable th) {
            this.f17880b.f17455D.error(Collections.singletonList(ConfigManager.TAG), "getChannel failed", th, new Object[0]);
            return channel;
        }
    }

    public String c() {
        String string = this.f17886h;
        if (TextUtils.isEmpty(string)) {
            synchronized (this) {
                string = this.f17882d.getString("external_ab_version", "");
                this.f17886h = string;
            }
        }
        return string;
    }

    public long d() {
        return this.f17884f.getLong("session_interval", 30000L);
    }

    public String e() {
        StringBuilder sbA = com.bytedance.bdtracker.a.a("ssid_");
        sbA.append(this.f17881c.getAid());
        return sbA.toString();
    }

    public String f() {
        return this.f17882d.getString("user_unique_id", "");
    }

    public boolean g() {
        return this.f17881c.isAbEnable() && this.f17884f.getBoolean("bav_ab_config", this.f17881c.isAbEnable());
    }

    public boolean h() {
        if (this.f17881c.getProcess() == 0) {
            String strB = l0.b.b();
            if (TextUtils.isEmpty(strB)) {
                this.f17881c.setProcess(0);
            } else {
                this.f17881c.setProcess(strB.contains(":") ? 2 : 1);
            }
        }
        return this.f17881c.getProcess() == 1;
    }

    public boolean i() {
        return this.f17884f.getBoolean("monitor_enabled", this.f17881c.isMonitorEnabled());
    }

    public boolean j() {
        return this.f17881c.isOaidEnabled() && !a("oaid");
    }

    public void k() {
        if (this.f17884f.getLong("app_log_last_config_time", 0L) <= 0) {
            return;
        }
        LogUtils.sendJsonFetcher("remote_settings", new a());
    }

    public void a(HashSet<String> hashSet, HashSet<String> hashSet2) {
        this.j.clear();
        this.k.clear();
        if (hashSet != null) {
            this.j.addAll(hashSet);
        }
        this.f17884f.edit().putStringSet("block_events_v1", this.j).apply();
        if (hashSet2 != null) {
            this.k.addAll(hashSet2);
        }
        this.f17884f.edit().putStringSet("block_events_v3", this.k).apply();
    }

    public boolean a(int i7) {
        long j = i7;
        return j >= 50 && j <= 9999;
    }

    public final boolean a(long j) {
        return j >= 10000 && j <= 300000;
    }

    public final boolean a(String str) {
        String string = this.f17884f.getString("sensitive_fields", "");
        return !TextUtils.isEmpty(string) && string.contains(str);
    }

    public boolean a(List<t3> list, e0 e0Var) {
        i2 i2Var;
        if (list == null || list.size() == 0 || (this.j.isEmpty() && this.k.isEmpty())) {
            return true;
        }
        Iterator<t3> it = list.iterator();
        while (it.hasNext()) {
            t3 next = it.next();
            if (next instanceof a4) {
                if (this.k.contains(((a4) next).f17400u)) {
                    it.remove();
                    i2Var = e0Var.f17535q;
                    l2.a(i2Var, 2L, e0Var.d(), 1002);
                }
            } else if (next instanceof w3) {
                JSONObject jSONObjectH = next.h();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(jSONObjectH.optString(ITTVideoEngineEventSource.KEY_TAG));
                sb2.append(!TextUtils.isEmpty(jSONObjectH.optString("label")) ? jSONObjectH.optString("label") : "");
                if (this.j.contains(sb2.toString())) {
                    it.remove();
                    i2Var = e0Var.f17535q;
                    l2.a(i2Var, 2L, e0Var.d(), 1002);
                }
            }
        }
        return true;
    }

    public List<t3> a(List<t3> list) {
        Iterator<t3> it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            t3 next = it.next();
            if (next instanceof a4) {
                a4 a4Var = (a4) next;
                HashSet<String> hashSet = this.f17888l;
                if (hashSet == null) {
                    try {
                        JSONArray jSONArray = new JSONArray(this.f17884f.getString("real_time_events", "[]"));
                        int length = jSONArray.length();
                        HashSet<String> hashSet2 = new HashSet<>();
                        for (int i7 = 0; i7 < length; i7++) {
                            String string = jSONArray.getString(i7);
                            if (!TextUtils.isEmpty(string)) {
                                hashSet2.add(string);
                            }
                        }
                        hashSet = hashSet2;
                    } catch (Throwable th) {
                        this.f17880b.f17455D.error(Collections.singletonList(ConfigManager.TAG), "getRealTimeEvents failed", th, new Object[0]);
                        hashSet = new HashSet<>();
                    }
                }
                this.f17888l = hashSet;
                if (hashSet.contains(a4Var.f17400u)) {
                    it.remove();
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    public void a(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("backoff_ratio", 0);
        this.f17889m = iOptInt;
        if (iOptInt < 0 || iOptInt > 10000) {
            this.f17889m = 0;
        }
        int i7 = this.f17889m > 0 ? 1 : 27;
        int iOptInt2 = jSONObject.optInt("max_request_frequency", i7);
        this.f17890n = iOptInt2;
        if (iOptInt2 < 1 || iOptInt2 > 27) {
            this.f17890n = i7;
        }
        int i9 = this.f17889m;
        if (i9 > 0 && this.f17891o == 0) {
            this.f17891o = System.currentTimeMillis();
            this.f17892p = 1;
        } else if (i9 == 0) {
            this.f17891o = 0L;
            this.f17892p = 0;
        }
        this.f17893q = jSONObject.optLong("batch_event_interval", 0L) * 1000;
        this.f17894r = jSONObject.optInt("enter_background_not_send") == 1;
        IAppLogLogger iAppLogLogger = this.f17880b.f17455D;
        List<String> listSingletonList = Collections.singletonList(ConfigManager.TAG);
        StringBuilder sbA = com.bytedance.bdtracker.a.a("updateLogRespConfig mBackoffRatio: ");
        sbA.append(this.f17889m);
        sbA.append(", mMaxRequestFrequency: ");
        sbA.append(this.f17890n);
        sbA.append(", mBackoffWindowStartTime: ");
        sbA.append(this.f17891o);
        sbA.append(", mBackoffWindowSendCount: ");
        sbA.append(this.f17892p);
        sbA.append(", mEventIntervalFromLogResp: ");
        sbA.append(this.f17893q);
        iAppLogLogger.debug(listSingletonList, sbA.toString(), new Object[0]);
    }
}
