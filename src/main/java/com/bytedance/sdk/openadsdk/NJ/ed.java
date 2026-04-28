package com.bytedance.sdk.openadsdk.NJ;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public static int JXf = 1;
    public static int ZAy = -1;
    public static int ed = 0;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public static int f18321pc = 2;
    public static int ys = 3;
    private int HFI = ZAy;
    private long qQ = 0;
    private long CjQ = 0;
    private final List<JXf> JEb = new ArrayList();
    private long cMH = 0;

    public void JXf(long j) {
        int i7;
        int i9 = this.HFI;
        if (i9 == ZAy || i9 == (i7 = f18321pc) || i9 == ys) {
            return;
        }
        this.HFI = i7;
        this.cMH = j;
    }

    public void ZAy(long j) {
        this.HFI = ed;
        this.qQ = j;
    }

    public void ed(long j) {
        int i7;
        int i9 = this.HFI;
        if (i9 == ZAy || i9 == (i7 = ys)) {
            return;
        }
        this.HFI = i7;
        this.CjQ = j;
    }

    public void pc(long j) {
        int i7 = this.HFI;
        if (i7 == ZAy || i7 != f18321pc) {
            return;
        }
        this.HFI = JXf;
        this.JEb.add(new JXf(this.cMH, j));
        this.cMH = 0L;
    }

    public long ZAy(long j, long j9) {
        long j10;
        long j11;
        long jEd;
        long j12 = this.CjQ;
        if (j12 != 0 && j > j12) {
            return 0L;
        }
        int i7 = 0;
        for (JXf jXf : this.JEb) {
            if (jXf.ed() > j) {
                if (j < jXf.ZAy()) {
                    j11 = i7;
                    jEd = jXf.ed() - jXf.ZAy();
                } else {
                    j11 = i7;
                    jEd = jXf.ed() - j;
                }
                i7 = (int) (jEd + j11);
            }
        }
        long j13 = this.qQ;
        if (j13 < j) {
            long j14 = this.cMH;
            if (j14 == 0) {
                j14 = this.CjQ;
                if (j14 == 0) {
                    j10 = j9 - j;
                }
            } else if (j14 <= j) {
                return 0L;
            }
            return (j14 - j) - ((long) i7);
        }
        long j15 = this.cMH;
        if (j15 == 0) {
            j15 = this.CjQ;
            if (j15 == 0) {
                j10 = j9 - j13;
            }
        } else if (j15 <= j13) {
            return 0L;
        }
        return (j15 - j13) - ((long) i7);
        return j10 - ((long) i7);
    }

    public int ZAy() {
        return this.HFI;
    }
}
