package k0;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: renamed from: k0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3740f extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Serializable f33616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f33617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33619d;

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33618c = obj;
        this.f33619d |= Integer.MIN_VALUE;
        return T8.a.b(null, null, this);
    }
}
