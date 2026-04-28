package F2;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Y2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MessageDigest f2919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y2.e f2920b = new Y2.e();

    public g(MessageDigest messageDigest) {
        this.f2919a = messageDigest;
    }

    @Override // Y2.b
    public final Y2.e a() {
        return this.f2920b;
    }
}
