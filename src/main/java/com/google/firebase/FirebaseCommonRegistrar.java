package com.google.firebase;

import F0.r;
import N6.d;
import N6.e;
import N6.f;
import N6.g;
import V6.a;
import V6.b;
import Yb.l;
import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import o6.InterfaceC4124a;
import p6.C4212a;
import p6.C4213b;
import p6.C4220i;
import p6.q;

/* JADX INFO: loaded from: classes3.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String string;
        ArrayList arrayList = new ArrayList();
        C4212a c4212aA = C4213b.a(b.class);
        c4212aA.a(new C4220i(a.class, 2, 0));
        c4212aA.f36042f = new B4.b(17);
        arrayList.add(c4212aA.b());
        q qVar = new q(InterfaceC4124a.class, Executor.class);
        C4212a c4212a = new C4212a(d.class, new Class[]{f.class, g.class});
        c4212a.a(C4220i.a(Context.class));
        c4212a.a(C4220i.a(k6.g.class));
        c4212a.a(new C4220i(e.class, 2, 0));
        c4212a.a(new C4220i(b.class, 1, 1));
        c4212a.a(new C4220i(qVar, 1, 0));
        c4212a.f36042f = new r(qVar, 5);
        arrayList.add(c4212a.b());
        arrayList.add(l.M("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(l.M("fire-core", "21.0.0"));
        arrayList.add(l.M("device-name", a(Build.PRODUCT)));
        arrayList.add(l.M("device-model", a(Build.DEVICE)));
        arrayList.add(l.M("device-brand", a(Build.BRAND)));
        arrayList.add(l.U("android-target-sdk", new com.facebook.appevents.l(14)));
        arrayList.add(l.U("android-min-sdk", new com.facebook.appevents.l(15)));
        arrayList.add(l.U("android-platform", new com.facebook.appevents.l(16)));
        arrayList.add(l.U("android-installer", new com.facebook.appevents.l(17)));
        try {
            string = J9.f.f4462e.toString();
        } catch (NoClassDefFoundError unused) {
            string = null;
        }
        if (string != null) {
            arrayList.add(l.M("kotlin", string));
        }
        return arrayList;
    }
}
