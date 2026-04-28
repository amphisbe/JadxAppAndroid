package y0;

import android.media.AudioAttributes;
import com.ss.ttvideoengine.TTVideoEngineInterface;

/* JADX INFO: renamed from: y0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4641c implements InterfaceC4644f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4641c f39055f = new C4641c(0, 0, 1, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f39057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f39059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AudioAttributes f39060e;

    public C4641c(int i7, int i9, int i10, int i11) {
        this.f39056a = i7;
        this.f39057b = i9;
        this.f39058c = i10;
        this.f39059d = i11;
    }

    public final AudioAttributes a() {
        if (this.f39060e == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f39056a).setFlags(this.f39057b).setUsage(this.f39058c);
            if (A0.A.f7a >= 29) {
                usage.setAllowedCapturePolicy(this.f39059d);
            }
            this.f39060e = usage.build();
        }
        return this.f39060e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4641c.class != obj.getClass()) {
            return false;
        }
        C4641c c4641c = (C4641c) obj;
        return this.f39056a == c4641c.f39056a && this.f39057b == c4641c.f39057b && this.f39058c == c4641c.f39058c && this.f39059d == c4641c.f39059d;
    }

    public final int hashCode() {
        return ((((((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.f39056a) * 31) + this.f39057b) * 31) + this.f39058c) * 31) + this.f39059d;
    }
}
