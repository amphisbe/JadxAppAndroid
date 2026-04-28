package M;

/* JADX INFO: renamed from: M.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0591y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5578b;

    public /* synthetic */ C0591y(int i7, int i9) {
        this.f5577a = i7;
        this.f5578b = i9;
    }

    public int a() {
        int i7 = this.f5578b;
        if (i7 == 2) {
            return 10;
        }
        if (i7 == 5) {
            return 11;
        }
        if (i7 == 29) {
            return 12;
        }
        if (i7 == 42) {
            return 16;
        }
        if (i7 != 22) {
            return i7 != 23 ? 0 : 15;
        }
        return 1073741824;
    }
}
