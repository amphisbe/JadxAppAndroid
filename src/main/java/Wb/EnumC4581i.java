package wb;

import com.facebook.appevents.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: wb.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4581i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4581i f38657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4581i f38658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC4581i f38659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC4581i f38660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC4581i[] f38661e;

    static {
        EnumC4581i enumC4581i = new EnumC4581i("SUCCESSFUL", 0);
        f38657a = enumC4581i;
        EnumC4581i enumC4581i2 = new EnumC4581i("REREGISTER", 1);
        f38658b = enumC4581i2;
        EnumC4581i enumC4581i3 = new EnumC4581i("CANCELLED", 2);
        f38659c = enumC4581i3;
        EnumC4581i enumC4581i4 = new EnumC4581i("ALREADY_SELECTED", 3);
        f38660d = enumC4581i4;
        EnumC4581i[] enumC4581iArr = {enumC4581i, enumC4581i2, enumC4581i3, enumC4581i4};
        f38661e = enumC4581iArr;
        n.m(enumC4581iArr);
    }

    public static EnumC4581i valueOf(String str) {
        return (EnumC4581i) Enum.valueOf(EnumC4581i.class, str);
    }

    public static EnumC4581i[] values() {
        return (EnumC4581i[]) f38661e.clone();
    }
}
