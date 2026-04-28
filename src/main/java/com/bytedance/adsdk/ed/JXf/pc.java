package com.bytedance.adsdk.ed.JXf;

import com.bytedance.adsdk.ed.JXf.ed.NJ;
import java.util.List;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private final String HFI;
    private final double JXf;
    private final List<NJ> ZAy;
    private final char ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private final double f17158pc;
    private final String ys;

    public pc(List<NJ> list, char c5, double d9, double d10, String str, String str2) {
        this.ZAy = list;
        this.ed = c5;
        this.JXf = d9;
        this.f17158pc = d10;
        this.ys = str;
        this.HFI = str2;
    }

    public static int ZAy(char c5, String str, String str2) {
        return str2.hashCode() + AbstractC3879d.f(c5 * 31, 31, str);
    }

    public double ed() {
        return this.f17158pc;
    }

    public int hashCode() {
        return ZAy(this.ed, this.HFI, this.ys);
    }

    public List<NJ> ZAy() {
        return this.ZAy;
    }
}
