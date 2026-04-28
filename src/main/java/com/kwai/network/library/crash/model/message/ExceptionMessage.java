package com.kwai.network.library.crash.model.message;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.google.android.gms.stats.CodePackage;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.a9;
import com.kwai.network.a.gc;
import com.kwai.network.a.u7;
import com.kwai.network.a.u8;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ExceptionMessage implements u7, Serializable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f24061p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f24062q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f24063r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f24064s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f24048a = "Unknown";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f24049b = "Unknown";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f24050c = "Unknown";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f24051d = "Unknown";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24052e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f24053f = a().concat(CodePackage.COMMON);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f24054g = "Unknown";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f24055h = "Unknown";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f24056i = "Unknown";
    public String j = "Unknown";
    public String k = "Unknown";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f24057l = "Unknown";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f24058m = "Unknown";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f24059n = "Unknown";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f24060o = "";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f24065t = "Unknown";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f24066u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f24067v = "Unknown";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f24068w = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f24069x = "";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f24070y = "";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f24071z = "";

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public String f24042A = "";

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public String f24043B = "";

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public String f24044C = "";

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public String f24045D = "Unknown";

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public String f24046E = "";

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f24047F = 0;

    @Keep
    public ExceptionMessage() {
    }

    public abstract String a();

    @Override // com.kwai.network.a.u7
    public void parseJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f24048a = jSONObject.optString("mCrashDetail");
        this.f24049b = jSONObject.optString("mMemoryInfo");
        this.f24050c = jSONObject.optString("mDiskInfo");
        this.f24051d = jSONObject.optString("mProcessName");
        this.f24053f = jSONObject.optString("mCrashType");
        this.f24054g = jSONObject.optString("mThreadName");
        this.f24055h = jSONObject.optString("mIsAppOnForeground");
        this.f24056i = jSONObject.optString("mLogUUID");
        this.j = jSONObject.optString("mVirtualApp");
        this.k = jSONObject.optString("mCustomMsg");
        this.f24057l = jSONObject.optString("mThreadOverflow");
        this.f24058m = jSONObject.optString("mFdOverflow");
        this.f24059n = jSONObject.optString("mTaskId");
        this.f24060o = jSONObject.optString("mErrorMessage");
        this.f24061p = jSONObject.optLong("mCurrentTimeStamp");
        this.f24062q = jSONObject.optLong("mUsageTimeMills");
        this.f24063r = jSONObject.optInt("mPid");
        this.f24064s = jSONObject.optInt("mTid");
        this.f24065t = jSONObject.optString("mVersionCode");
        this.f24066u = jSONObject.optBoolean("mVersionConflict");
        this.f24067v = jSONObject.optString("mAppVersionBeforeLastUpload");
        this.f24068w = jSONObject.optString("mJNIError");
        this.f24069x = jSONObject.optString("mGCInfo");
        this.f24070y = jSONObject.optString("mLockInfo");
        this.f24071z = jSONObject.optString("mMonitorInfo");
        this.f24042A = jSONObject.optString("mSlowLooper");
        this.f24043B = jSONObject.optString("mSlowOperation");
        this.f24044C = jSONObject.optString("mBuildConfigInfo");
        this.f24045D = jSONObject.optString("mAbi");
        this.f24046E = jSONObject.optString("mDumpsys");
        this.f24047F = jSONObject.optInt("mCrashSource");
    }

    @Override // com.kwai.network.a.u7
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C3139f.a(jSONObject, "mCrashDetail", this.f24048a);
        C3139f.a(jSONObject, "mMemoryInfo", this.f24049b);
        C3139f.a(jSONObject, "mDiskInfo", this.f24050c);
        C3139f.a(jSONObject, "mProcessName", this.f24051d);
        C3139f.a(jSONObject, "mCrashType", this.f24053f);
        C3139f.a(jSONObject, "mThreadName", this.f24054g);
        C3139f.a(jSONObject, "mIsAppOnForeground", this.f24055h);
        C3139f.a(jSONObject, "mLogUUID", this.f24056i);
        C3139f.a(jSONObject, "mVirtualApp", this.j);
        C3139f.a(jSONObject, "mCustomMsg", this.k);
        C3139f.a(jSONObject, "mThreadOverflow", this.f24057l);
        C3139f.a(jSONObject, "mFdOverflow", this.f24058m);
        C3139f.a(jSONObject, "mTaskId", this.f24059n);
        C3139f.a(jSONObject, "mErrorMessage", this.f24060o);
        C3139f.a(jSONObject, "mCurrentTimeStamp", this.f24061p);
        C3139f.a(jSONObject, "mUsageTimeMills", this.f24062q);
        C3139f.a(jSONObject, "mPid", this.f24063r);
        C3139f.a(jSONObject, "mTid", this.f24064s);
        C3139f.a(jSONObject, "mVersionCode", this.f24065t);
        C3139f.a(jSONObject, "mVersionConflict", this.f24066u);
        C3139f.a(jSONObject, "mAppVersionBeforeLastUpload", this.f24067v);
        C3139f.a(jSONObject, "mJNIError", this.f24068w);
        C3139f.a(jSONObject, "mGCInfo", this.f24069x);
        C3139f.a(jSONObject, "mLockInfo", this.f24070y);
        C3139f.a(jSONObject, "mMonitorInfo", this.f24071z);
        C3139f.a(jSONObject, "mSlowLooper", this.f24042A);
        C3139f.a(jSONObject, "mSlowOperation", this.f24043B);
        C3139f.a(jSONObject, "mBuildConfigInfo", this.f24044C);
        C3139f.a(jSONObject, "mAbi", this.f24045D);
        C3139f.a(jSONObject, "mDumpsys", this.f24046E);
        C3139f.a(jSONObject, "mCrashSource", this.f24047F);
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        try {
            sb2.append("异常状态汇总:\n");
            sb2.append("UUID: ");
            sb2.append(this.f24056i);
            sb2.append("\n");
            sb2.append("CPU架构: ");
            sb2.append(this.f24045D);
            sb2.append("\n");
            sb2.append("异常进程: ");
            sb2.append(this.f24051d);
            sb2.append(" (");
            sb2.append(this.f24063r);
            sb2.append(")");
            sb2.append("\n");
            sb2.append("异常线程: ");
            sb2.append(this.f24054g);
            sb2.append(" (");
            sb2.append(this.f24064s);
            sb2.append(")");
            sb2.append("\n");
            sb2.append("异常类型: ");
            sb2.append(this.f24053f);
            sb2.append("\n");
            sb2.append("应用多开环境: ");
            sb2.append(this.j);
            sb2.append("\n");
            sb2.append("TaskId: ");
            sb2.append(this.f24059n);
            sb2.append("\n");
            sb2.append("mTid: ");
            sb2.append(this.f24064s);
            sb2.append("\n");
            sb2.append("自定义信息: ");
            sb2.append(this.k);
            sb2.append("\n");
            sb2.append("前后台状态: ");
            sb2.append(this.f24055h);
            sb2.append("\n");
            sb2.append("异常发生时间: ");
            sb2.append(a9.a(this.f24061p));
            sb2.append("\n");
            sb2.append("版本号: ");
            sb2.append(this.f24065t);
            sb2.append("\n");
            sb2.append("升级前版本号: ");
            sb2.append(this.f24067v);
            sb2.append("\n");
            sb2.append("使用时长: ");
            sb2.append(u8.a(this.f24062q));
            sb2.append("\n");
            sb2.append("异常详情: \n");
            sb2.append(this instanceof JavaExceptionMessage ? this.f24048a.replace("##", "\n\t").replace("#", "\n") : this.f24048a);
            sb2.append("\n");
            sb2.append("磁盘详情: \n");
            sb2.append(this.f24050c);
            sb2.append("\n");
            if (!TextUtils.isEmpty(this.f24060o)) {
                sb2.append("异常上报Debug: \n");
                sb2.append(this.f24060o);
                sb2.append("\n");
            }
            if (!TextUtils.isEmpty(this.f24044C)) {
                sb2.append("BuildConfig信息: \n");
                sb2.append(this.f24044C);
                sb2.append("\n");
            }
            if (!TextUtils.isEmpty(this.f24068w)) {
                sb2.append("JNI异常: \n");
                sb2.append(this.f24068w);
                sb2.append("\n");
            }
            if (!TextUtils.isEmpty(this.f24069x)) {
                sb2.append("GC耗时: \n");
                sb2.append(this.f24069x);
                sb2.append("\n");
            }
            if (!TextUtils.isEmpty(this.f24070y)) {
                sb2.append("锁耗时(dvm_lock_sample): \n");
                sb2.append(this.f24070y);
                sb2.append("\n");
            }
            if (!TextUtils.isEmpty(this.f24071z)) {
                sb2.append("锁耗时(monitor): \n");
                sb2.append(this.f24071z);
                sb2.append("\n");
            }
            if (!TextUtils.isEmpty(this.f24042A)) {
                sb2.append("Looper耗时: \n");
                sb2.append(this.f24042A);
                sb2.append("\n");
            }
            if (!TextUtils.isEmpty(this.f24043B)) {
                sb2.append("AMS调度耗时: \n");
                sb2.append(this.f24043B);
                sb2.append("\n");
            }
            sb2.append("内存详情: \n");
            sb2.append(this.f24049b);
            sb2.append("\n");
        } catch (Throwable th) {
            gc.b(th);
        }
        return sb2.substring(0);
    }
}
