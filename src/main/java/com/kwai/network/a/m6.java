package com.kwai.network.a;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class m6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f22704a;

    public m6(Context context) {
        this.f22704a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gc.a("AdSafeModeManager", "time up release flag.");
        Context context = this.f22704a;
        if (n6.f22821b) {
            return;
        }
        n6.f22821b = true;
        gc.a("AdSafeModeManager", "onAppStartSuccess");
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("safe_mode_sp", 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean("safe_mode_safe_flg", false);
            editorEdit.commit();
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("safe_mode_sp", 0);
        if (sharedPreferences2 != null) {
            SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
            editorEdit2.putInt("safe_mode_crash_count", 0);
            editorEdit2.commit();
        }
    }
}
