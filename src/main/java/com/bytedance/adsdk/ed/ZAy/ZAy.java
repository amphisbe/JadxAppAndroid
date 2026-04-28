package com.bytedance.adsdk.ed.ZAy;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import com.bytedance.adsdk.ed.HFI.ys;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends Paint {
    public ZAy() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i7) {
        if (Build.VERSION.SDK_INT >= 29) {
            super.setAlpha(ys.ZAy(i7, 0, 255));
        } else {
            setColor((ys.ZAy(i7, 0, 255) << 24) | (getColor() & 16777215));
        }
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }

    public ZAy(int i7) {
        super(i7);
    }

    public ZAy(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public ZAy(int i7, PorterDuff.Mode mode) {
        super(i7);
        setXfermode(new PorterDuffXfermode(mode));
    }
}
