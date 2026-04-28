package p5;

import android.content.Context;
import x5.InterfaceC4591a;

/* JADX INFO: renamed from: p5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4211b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f36025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC4591a f36026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC4591a f36027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36028d;

    public C4211b(Context context, InterfaceC4591a interfaceC4591a, InterfaceC4591a interfaceC4591a2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f36025a = context;
        if (interfaceC4591a == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f36026b = interfaceC4591a;
        if (interfaceC4591a2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f36027c = interfaceC4591a2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f36028d = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f36025a.equals(((C4211b) cVar).f36025a)) {
            C4211b c4211b = (C4211b) cVar;
            if (this.f36026b.equals(c4211b.f36026b) && this.f36027c.equals(c4211b.f36027c) && this.f36028d.equals(c4211b.f36028d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f36025a.hashCode() ^ 1000003) * 1000003) ^ this.f36026b.hashCode()) * 1000003) ^ this.f36027c.hashCode()) * 1000003) ^ this.f36028d.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CreationContext{applicationContext=");
        sb2.append(this.f36025a);
        sb2.append(", wallClock=");
        sb2.append(this.f36026b);
        sb2.append(", monotonicClock=");
        sb2.append(this.f36027c);
        sb2.append(", backendName=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f36028d, "}");
    }
}
