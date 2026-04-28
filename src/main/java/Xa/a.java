package Xa;

import ba.z;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import la.InterfaceC3855b;
import la.InterfaceC3861h;

/* JADX INFO: loaded from: classes4.dex */
public class a implements InterfaceC3861h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ z[] f8493b = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(a.class), "annotations", "getAnnotations()Ljava/util/List;"))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ya.i f8494a;

    public a(Ya.o storageManager, W9.a compute) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(compute, "compute");
        Ya.l lVar = (Ya.l) storageManager;
        lVar.getClass();
        this.f8494a = new Ya.i(lVar, compute);
    }

    @Override // la.InterfaceC3861h
    public final InterfaceC3855b d(Ia.c cVar) {
        return com.bumptech.glide.c.k(this, cVar);
    }

    @Override // la.InterfaceC3861h
    public final boolean f(Ia.c cVar) {
        return com.bumptech.glide.c.p(this, cVar);
    }

    @Override // la.InterfaceC3861h
    public boolean isEmpty() {
        return ((List) U8.b.v(this.f8494a, f8493b[0])).isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return ((List) U8.b.v(this.f8494a, f8493b[0])).iterator();
    }
}
