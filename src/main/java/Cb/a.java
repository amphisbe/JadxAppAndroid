package Cb;

import K9.w;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f1059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f1061c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f1062d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f1063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f1064f;

    public a(String serialName) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.f1059a = w.f4882a;
        this.f1060b = new ArrayList();
        this.f1061c = new HashSet();
        this.f1062d = new ArrayList();
        this.f1063e = new ArrayList();
        this.f1064f = new ArrayList();
    }

    public static void a(a aVar, String elementName, g descriptor) {
        w annotations = w.f4882a;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        if (!aVar.f1061c.add(elementName)) {
            throw new IllegalArgumentException(AbstractC4549a.g("Element with name '", elementName, "' is already registered").toString());
        }
        aVar.f1060b.add(elementName);
        aVar.f1062d.add(descriptor);
        aVar.f1063e.add(annotations);
        aVar.f1064f.add(false);
    }
}
