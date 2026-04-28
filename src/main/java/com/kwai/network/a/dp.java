package com.kwai.network.a;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.kwai.network.a.c0;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class dp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Deque<String> f21971a = new LinkedList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, gp> f21972b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, ep> f21973c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f21974d = 0;

    @Nullable
    public synchronized gp a() {
        try {
            String strPollFirst = this.f21971a.pollFirst();
            if (TextUtils.isEmpty(strPollFirst)) {
                return null;
            }
            ep epVar = this.f21973c.get(strPollFirst);
            long jLongValue = epVar == null ? 0L : epVar.f22031a.longValue();
            if (jLongValue != 0 && (!a(jLongValue) || epVar.f22033c > 10)) {
                if (!a(jLongValue) || epVar.f22033c > 10) {
                    a(false, strPollFirst);
                }
                return a();
            }
            return this.f21972b.get(strPollFirst);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(@NonNull gp gpVar) {
        a(gpVar.f22218a);
        this.f21972b.put(gpVar.f22218a, gpVar);
    }

    public final synchronized void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f21971a.offerFirst(str);
    }

    public synchronized void a(boolean z3, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (!z3) {
                ep epVar = this.f21973c.get(str);
                gp gpVar = this.f21972b.get(str);
                if (epVar != null && gpVar != null) {
                    gc.a("MMPDataOperator", "联盟埋点链接上报失败移除remove: ", epVar.f22032b);
                }
            }
            this.f21971a.remove(str);
            this.f21972b.remove(str);
            this.f21973c.remove(str);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean a(long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        long j9 = this.f21974d;
        if (j9 == 0) {
            this.f21974d = TTAdConstant.AD_MAX_EVENT_TIME;
            gc.d("MMPDataOperator", "获取到的有效期的值 time: 600000 effectTime:" + this.f21974d);
            j9 = this.f21974d;
        }
        return jElapsedRealtime < j9;
    }

    public synchronized void a(String str, @Nullable c0.c cVar, @Nullable c0.b.a aVar, @Nullable Exception exc) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(false, str);
    }
}
