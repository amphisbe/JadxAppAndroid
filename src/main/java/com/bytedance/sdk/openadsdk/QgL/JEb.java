package com.bytedance.sdk.openadsdk.QgL;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: classes.dex */
public class JEb {
    private final AudioManager ZAy;
    private int ed = -1;
    private boolean JXf = false;

    public JEb(Context context) {
        this.ZAy = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    public int ZAy() {
        return this.ed;
    }

    public void ZAy(boolean z3) {
        ZAy(z3, false);
    }

    public void ZAy(boolean z3, boolean z7) {
        if (this.ZAy == null) {
            return;
        }
        int i7 = 0;
        if (z3) {
            int iQQ = DeviceUtils.qQ();
            if (iQQ != 0) {
                this.ed = iQQ;
            } else if (!z7) {
                return;
            }
            ZAy(3, 0, 0);
            this.JXf = true;
            return;
        }
        int iJEb = this.ed;
        if (iJEb == 0) {
            iJEb = DeviceUtils.JEb() / 15;
        } else {
            if (iJEb == -1) {
                if (!z7) {
                    return;
                } else {
                    iJEb = DeviceUtils.JEb() / 15;
                }
            }
            this.ed = -1;
            ZAy(3, iJEb, i7);
            this.JXf = true;
        }
        i7 = 1;
        this.ed = -1;
        ZAy(3, iJEb, i7);
        this.JXf = true;
    }

    private void ZAy(int i7, int i9, int i10) {
        try {
            this.ZAy.setStreamVolume(i7, i9, i10);
        } catch (Throwable unused) {
        }
    }
}
