package O0;

import java.io.IOException;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public final class i extends IOException {
    public i(Throwable th) {
        String simpleName = th.getClass().getSimpleName();
        String message = th.getMessage();
        StringBuilder sb2 = new StringBuilder(AbstractC3879d.g(simpleName.length() + 13, message));
        sb2.append("Unexpected ");
        sb2.append(simpleName);
        sb2.append(": ");
        sb2.append(message);
        super(sb2.toString(), th);
    }
}
