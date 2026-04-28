package y6;

import java.util.List;

/* JADX INFO: renamed from: y6.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4679D extends q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f39449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f39450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f39451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f39452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f39453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f39454i;

    public C4679D(int i7, String str, int i9, int i10, long j, long j9, long j10, String str2, List list) {
        this.f39446a = i7;
        this.f39447b = str;
        this.f39448c = i9;
        this.f39449d = i10;
        this.f39450e = j;
        this.f39451f = j9;
        this.f39452g = j10;
        this.f39453h = str2;
        this.f39454i = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        if (this.f39446a == ((C4679D) q0Var).f39446a) {
            C4679D c4679d = (C4679D) q0Var;
            if (this.f39447b.equals(c4679d.f39447b) && this.f39448c == c4679d.f39448c && this.f39449d == c4679d.f39449d && this.f39450e == c4679d.f39450e && this.f39451f == c4679d.f39451f && this.f39452g == c4679d.f39452g) {
                String str = c4679d.f39453h;
                String str2 = this.f39453h;
                if (str2 != null ? str2.equals(str) : str == null) {
                    List list = c4679d.f39454i;
                    List list2 = this.f39454i;
                    if (list2 == null) {
                        if (list == null) {
                            return true;
                        }
                    } else if (list2.equals(list)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f39446a ^ 1000003) * 1000003) ^ this.f39447b.hashCode()) * 1000003) ^ this.f39448c) * 1000003) ^ this.f39449d) * 1000003;
        long j = this.f39450e;
        int i7 = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j9 = this.f39451f;
        int i9 = (i7 ^ ((int) (j9 ^ (j9 >>> 32)))) * 1000003;
        long j10 = this.f39452g;
        int i10 = (i9 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        String str = this.f39453h;
        int iHashCode2 = (i10 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f39454i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "ApplicationExitInfo{pid=" + this.f39446a + ", processName=" + this.f39447b + ", reasonCode=" + this.f39448c + ", importance=" + this.f39449d + ", pss=" + this.f39450e + ", rss=" + this.f39451f + ", timestamp=" + this.f39452g + ", traceFile=" + this.f39453h + ", buildIdMappingForArch=" + this.f39454i + "}";
    }
}
