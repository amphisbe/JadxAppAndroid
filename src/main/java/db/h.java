package db;

import com.facebook.appevents.n;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f31168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f31169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f31170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ h[] f31171e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31172a;

    static {
        h hVar = new h("IN", 0, ScarConstants.IN_SIGNAL_KEY);
        f31168b = hVar;
        h hVar2 = new h("OUT", 1, "out");
        f31169c = hVar2;
        h hVar3 = new h("INV", 2, "");
        f31170d = hVar3;
        h[] hVarArr = {hVar, hVar2, hVar3};
        f31171e = hVarArr;
        n.m(hVarArr);
    }

    public h(String str, int i7, String str2) {
        this.f31172a = str2;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f31171e.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f31172a;
    }
}
