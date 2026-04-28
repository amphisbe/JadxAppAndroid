package C0;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class x extends k {
    public x(String str, int i7) {
        super(str, a(i7, 1));
    }

    public static int a(int i7, int i9) {
        if (i7 == 2000 && i9 == 1) {
            return 2001;
        }
        return i7;
    }

    public static x b(IOException iOException, int i7) {
        String message = iOException.getMessage();
        int i9 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !M4.l.H(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        return i9 == 2007 ? new w(2007, iOException, "Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted") : new x(i9, i7, iOException);
    }

    public x(int i7, int i9, IOException iOException) {
        super(iOException, a(i7, i9));
    }

    public x(int i7, IOException iOException, String str) {
        super(str, iOException, a(i7, 1));
    }
}
