package com.apm.insight.k;

import com.apm.insight.CrashType;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ConcurrentLinkedQueue<c> f13095a = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: com.apm.insight.k.c$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13096a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f13096a = iArr;
            try {
                iArr[CrashType.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13096a[CrashType.LAUNCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13096a[CrashType.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private JSONObject f13097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private JSONObject f13098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CrashType f13099c;

        public a(JSONObject jSONObject, CrashType crashType) {
            this.f13099c = crashType;
            if (crashType == CrashType.LAUNCH) {
                this.f13097a = ((JSONArray) jSONObject.opt("data")).optJSONObject(0);
            } else {
                this.f13097a = jSONObject;
            }
            this.f13098b = jSONObject.optJSONObject("header");
        }

        public final String a() {
            return this.f13097a.optString("crash_thread_name", null);
        }

        public final long b() {
            return this.f13097a.optInt("app_start_time", -1);
        }

        public final String c() {
            int i7 = AnonymousClass1.f13096a[this.f13099c.ordinal()];
            if (i7 == 1) {
                return this.f13097a.optString("data", null);
            }
            if (i7 == 2) {
                return this.f13097a.optString("stack", null);
            }
            if (i7 != 3) {
                return null;
            }
            return this.f13097a.optString("data", null);
        }
    }

    public static void a(CrashType crashType, JSONObject jSONObject) {
        ConcurrentLinkedQueue<c> concurrentLinkedQueue = f13095a;
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return;
        }
        new a(jSONObject, crashType);
        while (!f13095a.isEmpty()) {
            f13095a.poll();
        }
        f13095a = null;
    }
}
