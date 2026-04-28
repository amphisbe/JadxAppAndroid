package com.mbridge.msdk.out;

import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.l0;

/* JADX INFO: loaded from: classes3.dex */
public class BannerSize {
    public static final int DEV_SET_TYPE = 5;
    public static final int LARGE_TYPE = 1;
    public static final int MEDIUM_TYPE = 2;
    public static final int SMART_TYPE = 3;
    public static final int STANDARD_TYPE = 4;
    private int height;
    private int width;

    public BannerSize(int i7, int i9, int i10) {
        if (i7 == 1) {
            this.height = 90;
            this.width = 320;
            return;
        }
        if (i7 == 2) {
            this.height = 250;
            this.width = 300;
            return;
        }
        if (i7 == 3) {
            setSmartMode();
            return;
        }
        if (i7 == 4) {
            this.height = 50;
            this.width = 320;
        } else {
            if (i7 != 5) {
                return;
            }
            this.height = i10;
            this.width = i9;
        }
    }

    private void setSmartMode() {
        if (l0.m(c.m().d()) < 720) {
            this.height = 50;
            this.width = 320;
        } else {
            this.height = 90;
            this.width = 728;
        }
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }
}
