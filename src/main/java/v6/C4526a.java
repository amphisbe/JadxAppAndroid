package v6;

import java.io.File;
import y6.C4677B;

/* JADX INFO: renamed from: v6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4526a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4677B f38208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f38210c;

    public C4526a(C4677B c4677b, String str, File file) {
        this.f38208a = c4677b;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f38209b = str;
        this.f38210c = file;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4526a)) {
            return false;
        }
        C4526a c4526a = (C4526a) obj;
        return this.f38208a.equals(c4526a.f38208a) && this.f38209b.equals(c4526a.f38209b) && this.f38210c.equals(c4526a.f38210c);
    }

    public final int hashCode() {
        return ((((this.f38208a.hashCode() ^ 1000003) * 1000003) ^ this.f38209b.hashCode()) * 1000003) ^ this.f38210c.hashCode();
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f38208a + ", sessionId=" + this.f38209b + ", reportFile=" + this.f38210c + "}";
    }
}
