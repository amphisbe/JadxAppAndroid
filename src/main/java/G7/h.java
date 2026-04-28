package G7;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;

/* JADX INFO: loaded from: classes3.dex */
public enum h {
    NATIVE("native"),
    JAVASCRIPT("javascript"),
    NONE(DevicePublicKeyStringDef.NONE);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3295a;

    h(String str) {
        this.f3295a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f3295a;
    }
}
