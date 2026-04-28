package Aa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ j[] f287d;

    static {
        j jVar = new j("FORCE_FLEXIBILITY", 0);
        f284a = jVar;
        j jVar2 = new j("NULLABLE", 1);
        f285b = jVar2;
        j jVar3 = new j("NOT_NULL", 2);
        f286c = jVar3;
        j[] jVarArr = {jVar, jVar2, jVar3};
        f287d = jVarArr;
        com.facebook.appevents.n.m(jVarArr);
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f287d.clone();
    }
}
