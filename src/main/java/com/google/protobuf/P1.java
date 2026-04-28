package com.google.protobuf;

/* JADX INFO: loaded from: classes3.dex */
public final class P1 implements X0 {
    private final int[] checkInitialized;
    private final MessageLite defaultInstance;
    private final C3082i0[] fields;
    private final boolean messageSetWireFormat;
    private final ProtoSyntax syntax;

    public P1(ProtoSyntax protoSyntax, boolean z3, int[] iArr, C3082i0[] c3082i0Arr, Object obj) {
        this.syntax = protoSyntax;
        this.messageSetWireFormat = z3;
        this.checkInitialized = iArr;
        this.fields = c3082i0Arr;
        this.defaultInstance = (MessageLite) Internal.checkNotNull(obj, "defaultInstance");
    }

    public static StructuralMessageInfo$Builder newBuilder() {
        return new StructuralMessageInfo$Builder();
    }

    public int[] getCheckInitialized() {
        return this.checkInitialized;
    }

    @Override // com.google.protobuf.X0
    public MessageLite getDefaultInstance() {
        return this.defaultInstance;
    }

    public C3082i0[] getFields() {
        return this.fields;
    }

    @Override // com.google.protobuf.X0
    public ProtoSyntax getSyntax() {
        return this.syntax;
    }

    @Override // com.google.protobuf.X0
    public boolean isMessageSetWireFormat() {
        return this.messageSetWireFormat;
    }

    public static StructuralMessageInfo$Builder newBuilder(int i7) {
        return new StructuralMessageInfo$Builder(i7);
    }
}
