package zb;

import N9.i;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import ob.C4168x;
import ob.InterfaceC4169y;

/* JADX INFO: renamed from: zb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C4754a extends N9.a implements InterfaceC4169y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4754a f39949a = new C4754a(C4168x.f35663a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f39950b = new Object();

    static {
        new ArrayList();
        new LinkedHashMap();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C4754a) || (obj instanceof C4755b);
    }

    @Override // ob.InterfaceC4169y
    public final void handleException(i iVar, Throwable th) {
        synchronized (f39950b) {
        }
    }
}
