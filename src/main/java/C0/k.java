package C0;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class k extends IOException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f676b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f677a;

    public k(int i7) {
        this.f677a = i7;
    }

    public k(Exception exc, int i7) {
        super(exc);
        this.f677a = i7;
    }

    public k(String str, int i7) {
        super(str);
        this.f677a = i7;
    }

    public k(String str, Exception exc, int i7) {
        super(str, exc);
        this.f677a = i7;
    }
}
