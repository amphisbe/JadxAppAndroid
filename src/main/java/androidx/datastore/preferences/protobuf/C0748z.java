package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0748z extends IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    public static C0748z a() {
        return new C0748z("Protocol message had invalid UTF-8.");
    }

    public static C0747y b() {
        return new C0747y("Protocol message tag had invalid wire type.");
    }

    public static C0748z c() {
        return new C0748z("CodedInputStream encountered a malformed varint.");
    }

    public static C0748z d() {
        return new C0748z("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static C0748z e() {
        return new C0748z("Failed to parse the message.");
    }

    public static C0748z f() {
        return new C0748z("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
