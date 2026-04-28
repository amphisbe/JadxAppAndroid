package rc;

import Pb.D;
import Pb.F;
import Pb.Q;
import Pb.X;
import java.io.IOException;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends IOException {
    private final String errorCode;
    private final F httpUrl;
    private final String requestMethod;
    private final D responseHeaders;

    public b(String str, String str2, X x3) {
        super(str2);
        this.errorCode = str;
        Q q10 = x3.f6528a;
        this.requestMethod = q10.f6505b;
        this.httpUrl = q10.f6504a;
        this.responseHeaders = x3.f6533f;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public F getHttpUrl() {
        return this.httpUrl;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.errorCode;
    }

    public String getRequestMethod() {
        return this.requestMethod;
    }

    public String getRequestUrl() {
        return this.httpUrl.f6421i;
    }

    public D getResponseHeaders() {
        return this.responseHeaders;
    }

    @Override // java.lang.Throwable
    public String toString() {
        String str = getClass().getName() + ": code is " + this.errorCode;
        String message = getMessage();
        return (message == null || message.trim().isEmpty()) ? str : AbstractC3879d.n(str, ", ", message);
    }
}
