package com.applovin.impl;

import android.content.Context;
import android.text.SpannedString;
import com.applovin.impl.AbstractC1106l0;
import com.applovin.impl.j2;

/* JADX INFO: loaded from: classes.dex */
public class f4 extends j2 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AbstractC1106l0.a f13929n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Context f13930o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f13931p;

    public f4(AbstractC1106l0.a aVar, boolean z3, Context context) {
        super(j2.c.RIGHT_DETAIL);
        this.f13929n = aVar;
        this.f13930o = context;
        this.f14130c = new SpannedString(aVar.a());
        this.f13931p = z3;
    }

    @Override // com.applovin.impl.j2
    public SpannedString f() {
        return new SpannedString(this.f13929n.a(this.f13930o));
    }

    @Override // com.applovin.impl.j2
    public boolean o() {
        return false;
    }

    @Override // com.applovin.impl.j2
    public boolean p() {
        Boolean boolB = this.f13929n.b(this.f13930o);
        if (boolB != null) {
            return boolB.equals(Boolean.valueOf(this.f13931p));
        }
        return false;
    }
}
