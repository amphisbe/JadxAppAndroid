package D0;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f1179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f1180f;

    public h(String str, long j, long j9, long j10, File file) {
        this.f1175a = str;
        this.f1176b = j;
        this.f1177c = j9;
        this.f1178d = file != null;
        this.f1179e = file;
        this.f1180f = j10;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(h hVar) {
        String str = hVar.f1175a;
        String str2 = this.f1175a;
        if (!str2.equals(str)) {
            return str2.compareTo(hVar.f1175a);
        }
        long j = this.f1176b - hVar.f1176b;
        if (j == 0) {
            return 0;
        }
        return j < 0 ? -1 : 1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(44);
        sb2.append("[");
        sb2.append(this.f1176b);
        sb2.append(", ");
        return Z1.a.g(this.f1177c, "]", sb2);
    }
}
