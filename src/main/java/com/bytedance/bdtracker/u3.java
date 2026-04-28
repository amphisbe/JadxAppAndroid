package com.bytedance.bdtracker;

import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.bdtracker.l0;

/* JADX INFO: loaded from: classes.dex */
public abstract class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u3 f17986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Handler f17987b;

    public class a implements d<String> {
        public a() {
        }

        @Override // com.bytedance.bdtracker.u3.d
        public String a() {
            return u3.this.b("openudid");
        }

        @Override // com.bytedance.bdtracker.u3.d
        public boolean b(String str) {
            return l0.b.e(str);
        }

        @Override // com.bytedance.bdtracker.u3.d
        public boolean a(String str, String str2) {
            return l0.b.a(str, str2);
        }

        @Override // com.bytedance.bdtracker.u3.d
        public String a(String str, String str2, u3 u3Var) {
            String str3 = str;
            return u3Var == null ? str3 : u3Var.d(str3, str2);
        }

        @Override // com.bytedance.bdtracker.u3.d
        public void a(String str) {
            u3.this.a("openudid", str);
        }
    }

    public class b implements d<String> {
        public b() {
        }

        @Override // com.bytedance.bdtracker.u3.d
        public String a() {
            return u3.this.b("clientudid");
        }

        @Override // com.bytedance.bdtracker.u3.d
        public boolean b(String str) {
            return l0.b.e(str);
        }

        @Override // com.bytedance.bdtracker.u3.d
        public boolean a(String str, String str2) {
            return l0.b.a(str, str2);
        }

        @Override // com.bytedance.bdtracker.u3.d
        public String a(String str, String str2, u3 u3Var) {
            String str3 = str;
            return u3Var == null ? str3 : u3Var.b(str3, str2);
        }

        @Override // com.bytedance.bdtracker.u3.d
        public void a(String str) {
            u3.this.a("clientudid", str);
        }
    }

    public class c implements d<String> {
        public c() {
        }

        @Override // com.bytedance.bdtracker.u3.d
        public String a() {
            return u3.this.b("device_id");
        }

        @Override // com.bytedance.bdtracker.u3.d
        public boolean b(String str) {
            return !TextUtils.isEmpty(str);
        }

        @Override // com.bytedance.bdtracker.u3.d
        public boolean a(String str, String str2) {
            return l0.b.a(str, str2);
        }

        @Override // com.bytedance.bdtracker.u3.d
        public String a(String str, String str2, u3 u3Var) {
            String str3 = str;
            return u3Var == null ? str3 : u3Var.c(str3, str2);
        }

        @Override // com.bytedance.bdtracker.u3.d
        public void a(String str) {
            u3.this.a("device_id", str);
        }
    }

    public interface d<L> {
        L a();

        L a(L l9, L l10, u3 u3Var);

        void a(L l9);

        boolean a(L l9, L l10);

        boolean b(L l9);
    }

    public void a(String str) {
        u3 u3Var = this.f17986a;
        if (u3Var != null) {
            u3Var.a(str);
        }
    }

    public abstract void a(String str, String str2);

    public abstract String b(String str);

    public String b(String str, String str2) {
        return (String) a(str, str2, new b());
    }

    public String c(String str, String str2) {
        return (String) a(str, str2, new c());
    }

    public String d(String str, String str2) {
        return (String) a(str, str2, new a());
    }

    public final <T> T a(T t10, T t11, d<T> dVar) {
        boolean z3;
        if (dVar == null) {
            throw new IllegalArgumentException("agent == null");
        }
        u3 u3Var = this.f17986a;
        T tA = dVar.a();
        boolean zB = dVar.b(t10);
        boolean zB2 = dVar.b(tA);
        if (!zB && zB2) {
            t10 = tA;
        }
        if (u3Var != null) {
            T tA2 = dVar.a(t10, t11, u3Var);
            if (!dVar.a(tA2, tA)) {
                dVar.a(tA2);
            }
            return tA2;
        }
        if (zB || zB2) {
            t11 = t10;
            z3 = false;
        } else {
            z3 = true;
        }
        if ((z3 && dVar.b(t11)) || (zB && !dVar.a(t11, tA))) {
            dVar.a(t11);
        }
        return t11;
    }

    public void a(Handler handler) {
        u3 u3Var = this.f17986a;
        if (u3Var != null) {
            u3Var.a(handler);
        }
        this.f17987b = handler;
    }
}
