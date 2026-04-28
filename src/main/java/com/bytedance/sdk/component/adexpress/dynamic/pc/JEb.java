package com.bytedance.sdk.component.adexpress.dynamic.pc;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class JEb {
    public float ZAy;
    public float ed;

    public JEb(float f5, float f10) {
        this.ZAy = f5;
        this.ed = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            JEb jEb = (JEb) obj;
            if (Float.compare(jEb.ZAy, this.ZAy) == 0 && Float.compare(jEb.ed, this.ed) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.ZAy), Float.valueOf(this.ed)});
    }
}
