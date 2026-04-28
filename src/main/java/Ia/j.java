package Ia;

import com.facebook.appevents.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f4147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f4148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f4149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ j[] f4150d;

    static {
        j jVar = new j("BEGINNING", 0);
        f4147a = jVar;
        j jVar2 = new j("MIDDLE", 1);
        f4148b = jVar2;
        j jVar3 = new j("AFTER_DOT", 2);
        f4149c = jVar3;
        j[] jVarArr = {jVar, jVar2, jVar3};
        f4150d = jVarArr;
        n.m(jVarArr);
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f4150d.clone();
    }
}
