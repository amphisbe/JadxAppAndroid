package com.kwai.network.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class to {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final vo f23350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ul f23351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Map<Integer, ln> f23352c;

    public to(@NonNull ul ulVar, @NonNull b3 b3Var) {
        this.f23351b = ulVar;
        this.f23350a = new vo(ulVar, b3Var);
    }

    public boolean a(int i7) {
        so soVarB = b(i7);
        if (soVarB != null) {
            return soVarB.a();
        }
        return false;
    }

    @Nullable
    public so b(int i7) {
        vo voVar = this.f23350a;
        if (voVar.f23535c.containsKey(Integer.valueOf(i7))) {
            return voVar.f23535c.get(Integer.valueOf(i7));
        }
        gc.c("ADBrowserLogger", "ADBaseTriggerOperator触发器中没有这个key: " + i7);
        return null;
    }
}
