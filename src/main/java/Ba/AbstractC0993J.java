package ba;

/* JADX INFO: renamed from: ba.J, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC0993J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f11843a;

    static {
        int[] iArr = new int[EnumC0988E.values().length];
        try {
            EnumC0988E enumC0988E = EnumC0988E.f11829a;
            iArr[1] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            EnumC0988E enumC0988E2 = EnumC0988E.f11829a;
            iArr[0] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            EnumC0988E enumC0988E3 = EnumC0988E.f11829a;
            iArr[2] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f11843a = iArr;
    }
}
