package dc;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class I extends C3334e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Socket f31199m;

    public I(Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        this.f31199m = socket;
    }

    @Override // dc.C3334e
    public final void j() {
        Socket socket = this.f31199m;
        try {
            socket.close();
        } catch (AssertionError e2) {
            if (!U8.b.x(e2)) {
                throw e2;
            }
            x.f31261a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e2);
        } catch (Exception e10) {
            x.f31261a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e10);
        }
    }

    public final IOException k(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
