package com.google.protobuf;

import com.google.protobuf.Internal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class J0 extends L0 {
    private static final Class<?> UNMODIFIABLE_LIST_CLASS = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private J0() {
        super();
    }

    public static <E> List<E> getList(Object obj, long j) {
        return (List) j2.getObject(obj, j);
    }

    @Override // com.google.protobuf.L0
    public void makeImmutableListAt(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) j2.getObject(obj, j);
        if (list instanceof LazyStringList) {
            objUnmodifiableList = ((LazyStringList) list).getUnmodifiableView();
        } else {
            if (UNMODIFIABLE_LIST_CLASS.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof InterfaceC3101o1) && (list instanceof Internal.ProtobufList)) {
                Internal.ProtobufList protobufList = (Internal.ProtobufList) list;
                if (protobufList.isModifiable()) {
                    protobufList.makeImmutable();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        j2.putObject(obj, j, objUnmodifiableList);
    }

    @Override // com.google.protobuf.L0
    public <E> void mergeListsAt(Object obj, Object obj2, long j) {
        List list = getList(obj2, j);
        List listMutableListAt = mutableListAt(obj, j, list.size());
        int size = listMutableListAt.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listMutableListAt.addAll(list);
        }
        if (size > 0) {
            list = listMutableListAt;
        }
        j2.putObject(obj, j, list);
    }

    @Override // com.google.protobuf.L0
    public <L> List<L> mutableListAt(Object obj, long j) {
        return mutableListAt(obj, j, 10);
    }

    private static <L> List<L> mutableListAt(Object obj, long j, int i7) {
        Object obj2;
        List<L> list = getList(obj, j);
        if (list.isEmpty()) {
            List<L> lazyStringArrayList = list instanceof LazyStringList ? new LazyStringArrayList(i7) : ((list instanceof InterfaceC3101o1) && (list instanceof Internal.ProtobufList)) ? ((Internal.ProtobufList) list).mutableCopyWithCapacity2(i7) : new ArrayList<>(i7);
            j2.putObject(obj, j, lazyStringArrayList);
            return lazyStringArrayList;
        }
        if (UNMODIFIABLE_LIST_CLASS.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i7);
            arrayList.addAll(list);
            j2.putObject(obj, j, arrayList);
            obj2 = arrayList;
        } else {
            if (!(list instanceof UnmodifiableLazyStringList)) {
                if (!(list instanceof InterfaceC3101o1) || !(list instanceof Internal.ProtobufList)) {
                    return list;
                }
                Internal.ProtobufList protobufList = (Internal.ProtobufList) list;
                if (protobufList.isModifiable()) {
                    return list;
                }
                Internal.ProtobufList protobufListMutableCopyWithCapacity = protobufList.mutableCopyWithCapacity2(list.size() + i7);
                j2.putObject(obj, j, protobufListMutableCopyWithCapacity);
                return protobufListMutableCopyWithCapacity;
            }
            LazyStringArrayList lazyStringArrayList2 = new LazyStringArrayList(list.size() + i7);
            lazyStringArrayList2.addAll((UnmodifiableLazyStringList) list);
            j2.putObject(obj, j, lazyStringArrayList2);
            obj2 = lazyStringArrayList2;
        }
        return (List<L>) obj2;
    }
}
