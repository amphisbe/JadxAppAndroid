package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes3.dex */
public enum ZoomOutTypeEnum {
    FloatBall(1),
    BigView(4),
    MediumView(3),
    SmallView(2);

    private int index;

    ZoomOutTypeEnum(int i7) {
        this.index = i7;
    }

    public int getIndex() {
        return this.index;
    }
}
