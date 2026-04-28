package Pb;

import dc.InterfaceC3339j;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class Z extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6544a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6546c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC3339j f6547d;

    public Z(J j, long j9, InterfaceC3339j interfaceC3339j) {
        this.f6546c = j;
        this.f6545b = j9;
        this.f6547d = interfaceC3339j;
    }

    @Override // Pb.b0
    public final long contentLength() {
        switch (this.f6544a) {
        }
        return this.f6545b;
    }

    @Override // Pb.b0
    public final J contentType() {
        Object obj = this.f6546c;
        switch (this.f6544a) {
            case 0:
                return (J) obj;
            default:
                String str = (String) obj;
                if (str == null) {
                    return null;
                }
                Pattern pattern = J.f6422d;
                return I.b(str);
        }
    }

    @Override // Pb.b0
    public final InterfaceC3339j source() {
        switch (this.f6544a) {
            case 0:
                return this.f6547d;
            default:
                return (dc.D) this.f6547d;
        }
    }

    public Z(String str, long j, dc.D source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f6546c = str;
        this.f6545b = j;
        this.f6547d = source;
    }
}
