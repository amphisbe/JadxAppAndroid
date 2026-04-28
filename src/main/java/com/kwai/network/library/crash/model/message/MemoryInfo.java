package com.kwai.network.library.crash.model.message;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.gc;
import com.kwai.network.a.u7;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public class MemoryInfo implements u7, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f24072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24076e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24077f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24078g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f24079h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f24080i;
    public final ArrayList j = new ArrayList();
    public ArrayList k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f24081l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f24082m = new ArrayList();

    @Keep
    public MemoryInfo() {
    }

    @Override // com.kwai.network.a.u7
    public final void parseJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f24072a = jSONObject.optInt("mTotalMB");
        this.f24073b = jSONObject.optInt("mAvailableMB");
        this.f24074c = jSONObject.optInt("mJavaHeapLimitMB");
        this.f24075d = jSONObject.optInt("mJavaHeapMB");
        this.f24076e = jSONObject.optInt("mVssMB");
        this.f24077f = jSONObject.optInt("mRssMB");
        this.f24078g = jSONObject.optInt("mPssMB");
        this.f24079h = jSONObject.optInt("mThreadsCount");
        this.f24080i = jSONObject.optInt("mFdCount");
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mFds");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i7);
                    if (strOptString != null && !strOptString.isEmpty()) {
                        this.j.add(strOptString);
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("mJavaThreads");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                for (int i9 = 0; i9 < jSONArrayOptJSONArray2.length(); i9++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i9);
                    if (jSONObjectOptJSONObject != null) {
                        ThreadInfo threadInfo = new ThreadInfo();
                        threadInfo.parseJson(jSONObjectOptJSONObject);
                        this.k.add(threadInfo);
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("mNativeThreads");
            if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray3.length(); i10++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray3.optJSONObject(i10);
                    if (jSONObjectOptJSONObject2 != null) {
                        ThreadInfo threadInfo2 = new ThreadInfo();
                        threadInfo2.parseJson(jSONObjectOptJSONObject2);
                        this.f24081l.add(threadInfo2);
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("mAllThreads");
            if (jSONArrayOptJSONArray4 == null || jSONArrayOptJSONArray4.length() <= 0) {
                return;
            }
            for (int i11 = 0; i11 < jSONArrayOptJSONArray4.length(); i11++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray4.optJSONObject(i11);
                if (jSONObjectOptJSONObject3 != null) {
                    ThreadInfo threadInfo3 = new ThreadInfo();
                    threadInfo3.parseJson(jSONObjectOptJSONObject3);
                    this.f24082m.add(threadInfo3);
                }
            }
        } catch (Exception e2) {
            gc.b(e2);
        }
    }

    @Override // com.kwai.network.a.u7
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C3139f.a(jSONObject, "mTotalMB", this.f24072a);
        C3139f.a(jSONObject, "mAvailableMB", this.f24073b);
        C3139f.a(jSONObject, "mJavaHeapLimitMB", this.f24074c);
        C3139f.a(jSONObject, "mJavaHeapMB", this.f24075d);
        C3139f.a(jSONObject, "mVssMB", this.f24076e);
        C3139f.a(jSONObject, "mRssMB", this.f24077f);
        C3139f.a(jSONObject, "mPssMB", this.f24078g);
        C3139f.a(jSONObject, "mThreadsCount", this.f24079h);
        C3139f.a(jSONObject, "mFdCount", this.f24080i);
        C3139f.a(jSONObject, "mFds", (List<?>) this.j);
        C3139f.a(jSONObject, "mJavaThreads", (List<?>) this.k);
        C3139f.a(jSONObject, "mNativeThreads", (List<?>) this.f24081l);
        C3139f.a(jSONObject, "mAllThreads", (List<?>) this.f24082m);
        return jSONObject;
    }

    public final String toString() {
        StringBuilder sbB = AbstractC4428f.b("\t总RAM容量: ");
        sbB.append(this.f24072a);
        sbB.append(" (MB)\n\t剩余RAM容量: ");
        sbB.append(this.f24073b);
        sbB.append(" (MB)\n\t本进程Java堆上限: ");
        sbB.append(this.f24074c);
        sbB.append(" (MB)\n\t本进程Java堆已使用: ");
        sbB.append(this.f24075d);
        sbB.append(" (MB)\n\t虚拟地址空间已使用Vss: ");
        sbB.append(this.f24076e);
        sbB.append(" (MB)\n\t实际空间使用量(包含共享库) Rss: ");
        sbB.append(this.f24077f);
        sbB.append(" (MB)\n\t实际空间使用量(共享库已经均摊)(高内存杀进程的依据）Pss: ");
        sbB.append(this.f24078g);
        sbB.append(" (MB)\n\t打开文件描述符数: ");
        sbB.append(this.f24080i);
        sbB.append("\n");
        ArrayList arrayList = this.j;
        if (arrayList.size() > 0) {
            sbB.append("\t文件描述符详情: \n");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbstractC3879d.v(sbB, "\t", (String) it.next(), "\n");
            }
        }
        sbB.append("\t正在运行线程数: ");
        sbB.append(this.f24079h);
        sbB.append("\tJava: ");
        sbB.append(this.k.size());
        sbB.append("\tNative: ");
        sbB.append(this.f24079h - this.k.size());
        sbB.append("\n\n");
        ArrayList<ThreadInfo> arrayList2 = this.f24082m;
        if (arrayList2.size() > 0) {
            sbB.append("\t全部线程名: \n");
            for (ThreadInfo threadInfo : arrayList2) {
                sbB.append("\t");
                sbB.append(threadInfo.f24090a);
                sbB.append("\n");
            }
        }
        if (this.k.size() > 0) {
            sbB.append("Java线程堆栈: \n");
            for (ThreadInfo threadInfo2 : this.k) {
                sbB.append(threadInfo2.f24090a);
                sbB.append("\n");
                sbB.append(threadInfo2.f24091b.replace("#", "\n"));
                sbB.append("\n");
            }
        }
        if (this.f24081l.size() > 0) {
            sbB.append("\tNative线程堆栈: \n");
            for (ThreadInfo threadInfo3 : this.f24081l) {
                sbB.append("\t");
                sbB.append(threadInfo3.f24090a);
                sbB.append("\t(tid=");
                sbB.append(threadInfo3.f24092c);
                sbB.append(", index=");
                sbB.append(threadInfo3.f24093d);
                sbB.append("):\n");
                sbB.append(threadInfo3.f24091b);
            }
        }
        return sbB.substring(0);
    }

    public MemoryInfo(String str) {
        try {
            if (TextUtils.isEmpty(str) || "Unknown".equals(str)) {
                return;
            }
            parseJson(new JSONObject(str));
        } catch (JSONException e2) {
            gc.b(e2);
        }
    }
}
