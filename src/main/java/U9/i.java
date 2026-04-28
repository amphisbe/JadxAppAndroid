package U9;

import com.facebook.appevents.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f7866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ i[] f7867b;

    static {
        i iVar = new i("TOP_DOWN", 0);
        f7866a = iVar;
        i[] iVarArr = {iVar, new i("BOTTOM_UP", 1)};
        f7867b = iVarArr;
        n.m(iVarArr);
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f7867b.clone();
    }
}
