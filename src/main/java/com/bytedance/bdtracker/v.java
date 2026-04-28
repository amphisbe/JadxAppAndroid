package com.bytedance.bdtracker;

import com.bytedance.bdtracker.b;

/* JADX INFO: loaded from: classes.dex */
public final class v implements b.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d4 f17996a;

    public v(d4 d4Var) {
        this.f17996a = d4Var;
    }

    @Override // com.bytedance.bdtracker.b.e
    public boolean a(d dVar) {
        if (!b.f17404b.a(dVar) || dVar.isAutoTrackPageIgnored(this.f17996a.f17499E)) {
            return false;
        }
        if (this.f17996a.f17498D) {
            return dVar.getInitConfig() == null || dVar.getInitConfig().isAutoTrackFragmentEnabled();
        }
        return true;
    }
}
