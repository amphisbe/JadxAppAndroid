package com.kwai.network.a;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class hc implements fc {
    @Override // com.kwai.network.a.fc
    public void a(String str, String str2) {
        if (gc.f22156a) {
            Log.i(str, str2);
        }
    }

    @Override // com.kwai.network.a.fc
    public void b(String str, String str2) {
        if (gc.f22156a) {
            Log.e(str, str2);
        }
    }

    @Override // com.kwai.network.a.fc
    public void c(String str, String str2) {
        if (gc.f22156a) {
            Log.w(str, str2);
        }
    }

    @Override // com.kwai.network.a.fc
    public void d(String str, String str2) {
        if (gc.f22156a && ec.b()) {
            Log.d(str, str2);
        }
    }

    @Override // com.kwai.network.a.fc
    public void a(Throwable th) {
        if (gc.f22156a && ec.b() && th != null) {
            th.printStackTrace();
        }
    }
}
