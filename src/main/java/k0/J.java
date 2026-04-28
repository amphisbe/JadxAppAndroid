package k0;

import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class J extends P9.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K f33594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public File f33595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FileOutputStream f33596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FileOutputStream f33597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f33598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ K f33599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33600g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(K k, P9.c cVar) {
        super(cVar);
        this.f33599f = k;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        this.f33598e = obj;
        this.f33600g |= Integer.MIN_VALUE;
        return this.f33599f.j(null, this);
    }
}
