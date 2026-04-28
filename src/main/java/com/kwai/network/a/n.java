package com.kwai.network.a;

import java.util.Iterator;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends Lambda implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f22767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ps f22768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f22769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Iterator f22770d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, ps psVar, p pVar, Iterator it) {
        super(0);
        this.f22767a = oVar;
        this.f22768b = psVar;
        this.f22769c = pVar;
        this.f22770d = it;
    }

    @Override // W9.a
    public Object invoke() {
        this.f22767a.a(this.f22768b, this.f22769c, this.f22770d);
        return J9.A.f4453a;
    }
}
