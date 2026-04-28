package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3075g {
    public final ExtensionRegistryLite extensionRegistry;
    public int int1;
    public long long1;
    public Object object1;
    public int recursionDepth;

    public C3075g() {
        this.extensionRegistry = ExtensionRegistryLite.getEmptyRegistry();
    }

    public C3075g(ExtensionRegistryLite extensionRegistryLite) {
        extensionRegistryLite.getClass();
        this.extensionRegistry = extensionRegistryLite;
    }
}
