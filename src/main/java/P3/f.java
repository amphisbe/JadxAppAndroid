package P3;

import com.facebook.appevents.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f6313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f6314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f6315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f6316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f[] f6317e;

    static {
        f fVar = new f("LOADING", 0);
        f6313a = fVar;
        f fVar2 = new f("EMPTY", 1);
        f6314b = fVar2;
        f fVar3 = new f("ERROR", 2);
        f6315c = fVar3;
        f fVar4 = new f("CONTENT", 3);
        f6316d = fVar4;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4};
        f6317e = fVarArr;
        n.m(fVarArr);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f6317e.clone();
    }
}
