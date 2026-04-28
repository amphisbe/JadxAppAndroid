package com.bytedance.sdk.component.ed.ZAy;

/* JADX INFO: loaded from: classes.dex */
public class TH {
    public ZAy HFI;
    public JEb JXf;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public String f18236pc;
    public byte[] ys;

    public enum ZAy {
        STRING_TYPE,
        BYTE_ARRAY_TYPE
    }

    public TH() {
    }

    public static TH ZAy(JEb jEb, String str) {
        return new TH(jEb, str, ZAy.STRING_TYPE);
    }

    public TH(JEb jEb, String str, ZAy zAy) {
        this.JXf = jEb;
        this.f18236pc = str;
        this.HFI = zAy;
    }

    public static TH ZAy(JEb jEb, byte[] bArr) {
        return new TH(jEb, bArr, ZAy.BYTE_ARRAY_TYPE);
    }

    public TH(JEb jEb, byte[] bArr, ZAy zAy) {
        this.JXf = jEb;
        this.ys = bArr;
        this.HFI = zAy;
    }
}
