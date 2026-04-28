package com.kwai.network.a;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.sdk.api.SdkConfig;
import g8.EnumC3521a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class rs extends s<os, Object, Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ps f23223b;

    public Boolean a(ps psVar) {
        return Boolean.TRUE;
    }

    public abstract void a(List<ys> list);

    public abstract int b();

    public abstract void b(ps psVar, r rVar);

    @Override // com.kwai.network.a.s
    public void a(@Nullable Throwable th) {
        ps psVar = this.f23223b;
        if (psVar != null) {
            os osVar = psVar.f23053a;
            osVar.f22966d = false;
            SdkConfig sdkConfig = osVar.f22964b;
            if (sdkConfig != null) {
                sdkConfig.ksInitCallback.onFail(b(), th != null ? th.toString() : null);
            }
        }
        gc.a(th);
    }

    public void a(ys ysVar, int i7, String str) {
        ps psVar = this.f23223b;
        if (psVar != null) {
            os osVar = psVar.f23053a;
            osVar.f22966d = false;
            SdkConfig sdkConfig = osVar.f22964b;
            if (sdkConfig != null) {
                sdkConfig.ksInitCallback.onFail(i7, str);
            }
        }
    }

    @Override // com.kwai.network.a.s
    public void a(@NonNull ps psVar, @NonNull r rVar) {
        if (!a(psVar).booleanValue()) {
            rVar.a();
            return;
        }
        this.f23223b = psVar;
        ArrayList<ys> arrayList = new ArrayList();
        a(arrayList);
        EnumC3521a enumC3521a = psVar.f23053a.f22965c;
        if (enumC3521a != EnumC3521a.f32383a) {
            ArrayList arrayList2 = new ArrayList();
            for (ys ysVar : arrayList) {
                try {
                    qs qsVar = (qs) ysVar.getClass().getAnnotation(qs.class);
                    EnumC3521a[] enumC3521aArrValue = qsVar != null ? qsVar.value() : null;
                    if (enumC3521aArrValue != null) {
                        for (EnumC3521a enumC3521a2 : enumC3521aArrValue) {
                            if (enumC3521a2 == enumC3521a) {
                                break;
                            }
                        }
                    }
                    gc.a("BaseInitProcess", "initMode:" + enumC3521a + " ,filter task:" + ysVar.getClass().getSimpleName());
                    arrayList2.add(ysVar);
                } catch (Exception e2) {
                    gc.a("BaseInitProcess", "filter Task error:", e2);
                }
            }
            arrayList.removeAll(arrayList2);
        }
        gc.a("BaseInitProcess", "init task size:" + arrayList.size());
        for (ys ysVar2 : arrayList) {
            Context context = psVar.f23053a.f22963a;
            ysVar2.getClass();
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ysVar2.a(context);
                gc.d("init", ysVar2.b() + ": " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
            } catch (Throwable th) {
                try {
                    String strA = ysVar2.a(th);
                    a(ysVar2, ysVar2.a(), strA);
                    u8.a(th, strA);
                } catch (Throwable th2) {
                    gc.a(th2);
                }
                gc.a(th);
            }
        }
        b(psVar, rVar);
        this.f23223b = null;
    }
}
