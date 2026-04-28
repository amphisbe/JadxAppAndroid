package K0;

import a1.C0693a;
import b1.C0835j;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import d1.c;
import y0.C4655q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4605a = new a();

    public final fc.a a(C4655q c4655q) {
        String str = c4655q.f39178l;
        if (str != null) {
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new X0.b(0);
                case "application/x-icy":
                    return new C0693a();
                case "application/id3":
                    return new C0835j(null);
                case "application/x-emsg":
                    return new X0.b(1);
                case "application/x-scte35":
                    return new c();
            }
        }
        String strValueOf = String.valueOf(str);
        throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
    }

    public final boolean b(C4655q c4655q) {
        String str = c4655q.f39178l;
        return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }
}
