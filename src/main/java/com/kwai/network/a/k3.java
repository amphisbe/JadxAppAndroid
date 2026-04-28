package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class k3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicBoolean f22480f = new AtomicBoolean();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f22481g = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n9 f22483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f22484c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue<m3> f22482a = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22485d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f22486e = false;

    public static k3 a() {
        if (C3139f.f22036a == null) {
            C3139f.f22036a = new k3();
        }
        return C3139f.f22036a;
    }

    public synchronized void a(@NonNull n9 n9Var, @Nullable JSONObject jSONObject, boolean z3, boolean z7) {
        AtomicBoolean atomicBoolean = f22480f;
        if (!atomicBoolean.get() && !f22481g) {
            f22481g = true;
            this.f22483b = n9Var;
            this.f22484c = jSONObject;
            this.f22485d = z3;
            this.f22486e = z7;
            atomicBoolean.set(true);
            f22481g = false;
            d7.a(new j3(this));
        }
    }

    public void a(@NonNull m3 m3Var) {
        if (!f22480f.get()) {
            if (this.f22482a.size() > 500) {
                return;
            }
            this.f22482a.add(m3Var);
        } else if (this.f22483b != null) {
            float f5 = m3Var.k;
            String str = m3Var.f22683a;
            String string = m3Var.toString();
            d0 d0Var = (d0) ServiceManager.get(d0.class);
            if (d0Var == null || !m9.a(f5)) {
                return;
            }
            d0Var.a(str, string);
        }
    }
}
