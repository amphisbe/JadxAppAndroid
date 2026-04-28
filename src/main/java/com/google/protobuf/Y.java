package com.google.protobuf;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Y {
    public abstract int extensionNumber(Map.Entry<?, ?> entry);

    public abstract Object findExtensionByNumber(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i7);

    public abstract C3094m0 getExtensions(Object obj);

    public abstract C3094m0 getMutableExtensions(Object obj);

    public abstract boolean hasExtensions(MessageLite messageLite);

    public abstract void makeImmutable(Object obj);

    public abstract <UT, UB> UB parseExtension(Object obj, InterfaceC3112s1 interfaceC3112s1, Object obj2, ExtensionRegistryLite extensionRegistryLite, C3094m0 c3094m0, UB ub, AbstractC3059a2 abstractC3059a2) throws IOException;

    public abstract void parseLengthPrefixedMessageSetItem(InterfaceC3112s1 interfaceC3112s1, Object obj, ExtensionRegistryLite extensionRegistryLite, C3094m0 c3094m0) throws IOException;

    public abstract void parseMessageSetItem(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, C3094m0 c3094m0) throws IOException;

    public abstract void serializeExtension(A2 a22, Map.Entry<?, ?> entry) throws IOException;

    public abstract void setExtensions(Object obj, C3094m0 c3094m0);
}
