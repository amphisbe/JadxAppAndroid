package nb;

import com.facebook.appevents.n;
import java.util.concurrent.TimeUnit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f35206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f35207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f35208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f35209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f35210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f35211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ c[] f35212h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeUnit f35213a;

    static {
        c cVar = new c("NANOSECONDS", 0, TimeUnit.NANOSECONDS);
        f35206b = cVar;
        c cVar2 = new c("MICROSECONDS", 1, TimeUnit.MICROSECONDS);
        c cVar3 = new c("MILLISECONDS", 2, TimeUnit.MILLISECONDS);
        f35207c = cVar3;
        c cVar4 = new c("SECONDS", 3, TimeUnit.SECONDS);
        f35208d = cVar4;
        c cVar5 = new c("MINUTES", 4, TimeUnit.MINUTES);
        f35209e = cVar5;
        c cVar6 = new c("HOURS", 5, TimeUnit.HOURS);
        f35210f = cVar6;
        c cVar7 = new c("DAYS", 6, TimeUnit.DAYS);
        f35211g = cVar7;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7};
        f35212h = cVarArr;
        n.m(cVarArr);
    }

    public c(String str, int i7, TimeUnit timeUnit) {
        this.f35213a = timeUnit;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f35212h.clone();
    }
}
