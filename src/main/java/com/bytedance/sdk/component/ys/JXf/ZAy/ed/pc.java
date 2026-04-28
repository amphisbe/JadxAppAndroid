package com.bytedance.sdk.component.ys.JXf.ZAy.ed;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.ys.uLe;

/* JADX INFO: loaded from: classes.dex */
public class pc implements uLe {
    private final uLe ZAy;
    private final com.bytedance.sdk.component.ys.JXf.ZAy.ed ed;

    public pc(uLe ule) {
        this(ule, null);
    }

    public pc(uLe ule, com.bytedance.sdk.component.ys.JXf.ZAy.ed edVar) {
        this.ZAy = ule;
        this.ed = edVar;
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public boolean ed(String str) {
        return this.ZAy.ed(str);
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public boolean ZAy(String str, Bitmap bitmap) {
        return this.ZAy.ZAy(str, bitmap);
    }

    @Override // com.bytedance.sdk.component.ys.ZAy
    public Bitmap ZAy(String str) {
        return this.ZAy.ZAy(str);
    }
}
