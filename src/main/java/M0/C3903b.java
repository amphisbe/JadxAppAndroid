package m0;

import Eb.C0453z;
import W9.l;
import android.content.Context;
import ba.z;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import n0.C4007d;
import ob.InterfaceC4131A;

/* JADX INFO: renamed from: m0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3903b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z6.a f34443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f34444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC4131A f34445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f34446e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile C4007d f34447f;

    public C3903b(String name, Z6.a aVar, l produceMigrations, InterfaceC4131A scope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(produceMigrations, "produceMigrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f34442a = name;
        this.f34443b = aVar;
        this.f34444c = produceMigrations;
        this.f34445d = scope;
        this.f34446e = new Object();
    }

    public final Object a(Object obj, z property) {
        C4007d c4007d;
        Context thisRef = (Context) obj;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        C4007d c4007d2 = this.f34447f;
        if (c4007d2 != null) {
            return c4007d2;
        }
        synchronized (this.f34446e) {
            try {
                if (this.f34447f == null) {
                    Context applicationContext = thisRef.getApplicationContext();
                    Z6.a aVar = this.f34443b;
                    l lVar = this.f34444c;
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                    this.f34447f = I4.d.d(aVar, (List) lVar.invoke(applicationContext), this.f34445d, new C0453z(9, applicationContext, this));
                }
                c4007d = this.f34447f;
                Intrinsics.checkNotNull(c4007d);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4007d;
    }
}
