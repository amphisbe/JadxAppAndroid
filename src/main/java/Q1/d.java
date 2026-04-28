package Q1;

import java.util.Objects;
import n3.C4015c;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4015c[] f6654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6656c;

    public d(String str, C4015c[] c4015cArr) {
        this.f6655b = str;
        this.f6654a = c4015cArr;
        this.f6656c = 0;
    }

    public final String a() {
        int i7 = this.f6656c;
        if (i7 == 0) {
            return this.f6655b;
        }
        throw new IllegalStateException(Z1.a.m(new StringBuilder("Wrong data accessor type detected. "), i7 != 0 ? i7 != 1 ? "Unknown" : "ArrayBuffer" : "String", " expected, but got ", "String"));
    }

    public d(byte[] bArr, C4015c[] c4015cArr) {
        Objects.requireNonNull(bArr);
        this.f6655b = null;
        this.f6654a = c4015cArr;
        this.f6656c = 1;
    }
}
