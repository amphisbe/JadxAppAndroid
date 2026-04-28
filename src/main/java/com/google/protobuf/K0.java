package com.google.protobuf;

import com.google.protobuf.Internal;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class K0 extends L0 {
    private K0() {
        super();
    }

    public static <E> Internal.ProtobufList<E> getProtobufList(Object obj, long j) {
        return (Internal.ProtobufList) j2.getObject(obj, j);
    }

    @Override // com.google.protobuf.L0
    public void makeImmutableListAt(Object obj, long j) {
        getProtobufList(obj, j).makeImmutable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.google.protobuf.Internal$ProtobufList, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // com.google.protobuf.L0
    public <E> void mergeListsAt(Object obj, Object obj2, long j) {
        Internal.ProtobufList protobufList = getProtobufList(obj, j);
        ?? protobufList2 = getProtobufList(obj2, j);
        int size = protobufList.size();
        int size2 = protobufList2.size();
        ?? r02 = protobufList;
        r02 = protobufList;
        if (size > 0 && size2 > 0) {
            boolean zIsModifiable = protobufList.isModifiable();
            ?? MutableCopyWithCapacity = protobufList;
            if (!zIsModifiable) {
                MutableCopyWithCapacity = protobufList.mutableCopyWithCapacity2(size2 + size);
            }
            MutableCopyWithCapacity.addAll(protobufList2);
            r02 = MutableCopyWithCapacity;
        }
        if (size > 0) {
            protobufList2 = r02;
        }
        j2.putObject(obj, j, (Object) protobufList2);
    }

    @Override // com.google.protobuf.L0
    public <L> List<L> mutableListAt(Object obj, long j) {
        Internal.ProtobufList protobufList = getProtobufList(obj, j);
        if (protobufList.isModifiable()) {
            return protobufList;
        }
        int size = protobufList.size();
        Internal.ProtobufList protobufListMutableCopyWithCapacity = protobufList.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
        j2.putObject(obj, j, protobufListMutableCopyWithCapacity);
        return protobufListMutableCopyWithCapacity;
    }
}
