package com.kwai.network.a;

import android.os.Vibrator;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class mm extends xl<b2> {
    public mm(@NonNull ul ulVar, @NonNull b2 b2Var) {
        super(ulVar, b2Var);
    }

    @Override // com.kwai.network.a.wl
    public boolean a() {
        try {
            Vibrator vibrator = (Vibrator) this.f23713a.f23417a.getSystemService("vibrator");
            if (vibrator == null || !vibrator.hasVibrator()) {
                return true;
            }
            vibrator.vibrate(100L);
            return true;
        } catch (Exception e2) {
            gc.a("ADBrowserLogger", "ADVibratorAction vibrate err", e2);
            return false;
        }
    }

    @Override // com.kwai.network.a.wl
    public void b() {
    }
}
