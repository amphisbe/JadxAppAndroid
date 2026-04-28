package jc;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f33538a;

    static {
        e eVar;
        try {
            Class.forName("android.os.Build");
            eVar = new d();
        } catch (ClassNotFoundException unused) {
            eVar = new e();
        }
        f33538a = eVar;
    }
}
