package Eb;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Eb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0431c extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M f2487c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0431c(Ab.c element, char c5) {
        super(element);
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // Eb.AbstractC0428a
    public final Object a() {
        switch (this.f2486b) {
            case 0:
                return new ArrayList();
            case 1:
                return new HashSet();
            default:
                return new LinkedHashSet();
        }
    }

    @Override // Eb.AbstractC0428a
    public final int b(Object obj) {
        switch (this.f2486b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                Intrinsics.checkNotNullParameter(arrayList, "<this>");
                return arrayList.size();
            case 1:
                HashSet hashSet = (HashSet) obj;
                Intrinsics.checkNotNullParameter(hashSet, "<this>");
                return hashSet.size();
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
                return linkedHashSet.size();
        }
    }

    @Override // Eb.AbstractC0428a
    public final Iterator c(Object obj) {
        Collection collection = (Collection) obj;
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return collection.iterator();
    }

    @Override // Eb.AbstractC0428a
    public final int d(Object obj) {
        Collection collection = (Collection) obj;
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return collection.size();
    }

    @Override // Eb.AbstractC0428a
    public final Object g(Object obj) {
        switch (this.f2486b) {
            case 0:
                Intrinsics.checkNotNullParameter(null, "<this>");
                return new ArrayList((Collection) null);
            case 1:
                Intrinsics.checkNotNullParameter(null, "<this>");
                return new HashSet((Collection) null);
            default:
                Intrinsics.checkNotNullParameter(null, "<this>");
                return new LinkedHashSet((Collection) null);
        }
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        switch (this.f2486b) {
        }
        return (C0430b) this.f2487c;
    }

    @Override // Eb.AbstractC0428a
    public final Object h(Object obj) {
        switch (this.f2486b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                Intrinsics.checkNotNullParameter(arrayList, "<this>");
                return arrayList;
            case 1:
                HashSet hashSet = (HashSet) obj;
                Intrinsics.checkNotNullParameter(hashSet, "<this>");
                return hashSet;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
                return linkedHashSet;
        }
    }

    @Override // Eb.r
    public final void i(int i7, Object obj, Object obj2) {
        switch (this.f2486b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                Intrinsics.checkNotNullParameter(arrayList, "<this>");
                arrayList.add(i7, obj2);
                break;
            case 1:
                HashSet hashSet = (HashSet) obj;
                Intrinsics.checkNotNullParameter(hashSet, "<this>");
                hashSet.add(obj2);
                break;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                Intrinsics.checkNotNullParameter(linkedHashSet, "<this>");
                linkedHashSet.add(obj2);
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0431c(Ab.c eSerializer, int i7) {
        this(eSerializer, (char) 0);
        this.f2486b = i7;
        switch (i7) {
            case 1:
                Intrinsics.checkNotNullParameter(eSerializer, "eSerializer");
                this(eSerializer, (char) 0);
                Cb.g elementDesc = eSerializer.getDescriptor();
                Intrinsics.checkNotNullParameter(elementDesc, "elementDesc");
                this.f2487c = new C0430b(elementDesc, 2);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(eSerializer, "eSerializer");
                this(eSerializer, (char) 0);
                Cb.g elementDesc2 = eSerializer.getDescriptor();
                Intrinsics.checkNotNullParameter(elementDesc2, "elementDesc");
                this.f2487c = new C0430b(elementDesc2, 3);
                break;
            default:
                Intrinsics.checkNotNullParameter(eSerializer, "element");
                Cb.g elementDesc3 = eSerializer.getDescriptor();
                Intrinsics.checkNotNullParameter(elementDesc3, "elementDesc");
                this.f2487c = new C0430b(elementDesc3, 1);
                break;
        }
    }
}
