package v7;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;

/* JADX INFO: loaded from: classes3.dex */
public enum g {
    NATIVE("native"),
    /* JADX INFO: Fake field, exist only in values array */
    JAVASCRIPT("javascript"),
    NONE(DevicePublicKeyStringDef.NONE);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38330a;

    g(String str) {
        this.f38330a = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f38330a;
    }
}
