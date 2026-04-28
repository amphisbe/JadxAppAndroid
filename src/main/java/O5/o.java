package o5;

import android.content.Context;
import d6.w;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import l5.C3845b;
import m5.C3920a;
import t5.InterfaceC4443b;
import u5.C4501f;
import u5.C4502g;
import w1.AbstractC4549a;
import x5.InterfaceC4591a;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile j f35519e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC4591a f35520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC4591a f35521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC4443b f35522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C4501f f35523d;

    public o(InterfaceC4591a interfaceC4591a, InterfaceC4591a interfaceC4591a2, InterfaceC4443b interfaceC4443b, C4501f c4501f, C4502g c4502g) {
        this.f35520a = interfaceC4591a;
        this.f35521b = interfaceC4591a2;
        this.f35522c = interfaceC4443b;
        this.f35523d = c4501f;
        c4502g.getClass();
        c4502g.f37841a.execute(new w(c4502g, 6));
    }

    public static o a() {
        j jVar = f35519e;
        if (jVar != null) {
            return (o) jVar.f35511f.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (f35519e == null) {
            synchronized (o.class) {
                try {
                    if (f35519e == null) {
                        H2.k kVar = new H2.k();
                        context.getClass();
                        kVar.f3757b = context;
                        f35519e = kVar.a();
                    }
                } finally {
                }
            }
        }
    }

    public final n c(C3920a c3920a) {
        byte[] bytes;
        Set setUnmodifiableSet = c3920a != null ? Collections.unmodifiableSet(C3920a.f34499d) : Collections.singleton(new C3845b("proto"));
        a2.f fVarA = i.a();
        c3920a.getClass();
        fVarA.f9076b = "cct";
        String str = c3920a.f34502a;
        String str2 = c3920a.f34503b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = AbstractC4549a.h("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        fVarA.f9077c = bytes;
        return new n(setUnmodifiableSet, fVarA.i(), this);
    }
}
