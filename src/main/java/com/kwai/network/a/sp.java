package com.kwai.network.a;

import android.view.View;
import com.kwai.network.a.al;
import com.kwai.network.a.vp;
import com.kwai.network.a.z;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class sp implements ha {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z.d f23271a;

    public sp(vp.a aVar, z.d dVar) {
        this.f23271a = dVar;
    }

    @Override // com.kwai.network.a.ha
    public void a(String str, View view) {
    }

    @Override // com.kwai.network.a.ha
    public void b(String str, View view) {
    }

    @Override // com.kwai.network.a.ha
    public boolean a(String str, InputStream inputStream, ga gaVar) {
        return false;
    }

    @Override // com.kwai.network.a.ha
    public void a(String str, View view, ga gaVar) {
        f5 f5Var;
        WeakReference weakReference;
        z.d dVar = this.f23271a;
        if (dVar == null || (weakReference = (f5Var = (f5) dVar).f22059a) == null || weakReference.get() == null) {
            return;
        }
        ((al.b) f5Var.f22059a.get()).onSuccess();
    }

    @Override // com.kwai.network.a.ha
    public void a(String str, View view, fa faVar) {
        z.d dVar = this.f23271a;
        if (dVar != null) {
            Exception exc = new Exception(faVar.f22062b);
            f5 f5Var = (f5) dVar;
            WeakReference weakReference = f5Var.f22059a;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            ((al.b) f5Var.f22059a.get()).a(exc);
        }
    }
}
