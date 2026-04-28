package com.unity3d.services.core.network.domain;

import J9.j;
import K9.C0527k;
import K9.t;
import K9.w;
import U9.h;
import U9.i;
import W9.p;
import a5.AbstractC0702b;
import fc.a;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lb.e;
import lb.f;
import lb.k;
import lb.n;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/unity3d/services/core/network/domain/CleanupDirectory;", "", "<init>", "()V", "Ljava/io/File;", "directory", "", "sizeLimitMb", "", "ageLimitMs", "LJ9/A;", "invoke", "(Ljava/io/File;IJ)V", "unity-ads_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCleanupDirectory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CleanupDirectory.kt\ncom/unity3d/services/core/network/domain/CleanupDirectory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n1#2:40\n2689#3,10:41\n603#3:53\n179#3,2:54\n1855#4,2:51\n1855#4,2:56\n*S KotlinDebug\n*F\n+ 1 CleanupDirectory.kt\ncom/unity3d/services/core/network/domain/CleanupDirectory\n*L\n15#1:41,10\n28#1:53\n32#1:54,2\n21#1:51,2\n36#1:56,2\n*E\n"})
public final class CleanupDirectory {
    /* JADX WARN: Type inference failed for: r4v0, types: [com.unity3d.services.core.network.domain.CleanupDirectory$invoke$$inlined$sortedBy$1, java.lang.Object] */
    public final void invoke(File directory, int sizeLimitMb, long ageLimitMs) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        if (!directory.exists() || !directory.isDirectory()) {
            throw new IllegalArgumentException(("Directory does not exist or is not a directory: " + directory).toString());
        }
        i direction = i.f7866a;
        Intrinsics.checkNotNullParameter(directory, "<this>");
        Intrinsics.checkNotNullParameter(direction, "direction");
        f fVarN = k.N(new h(directory, direction), CleanupDirectory$invoke$cachedFiles$1.INSTANCE);
        e eVar = new e(fVarN);
        long length = 0;
        long length2 = 0;
        while (eVar.hasNext()) {
            length2 += ((File) eVar.next()).length();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        e eVar2 = new e(fVarN);
        while (eVar2.hasNext()) {
            Object next = eVar2.next();
            if (((File) next).lastModified() + ageLimitMs < jCurrentTimeMillis) {
                arrayList.add(next);
            } else {
                arrayList2.add(next);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            length += ((File) it.next()).length();
        }
        long j = length2 - length;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((File) it2.next()).delete();
        }
        long j9 = 1048576 * sizeLimitMb;
        if (j > j9) {
            C0527k c0527kU0 = t.u0(arrayList2);
            ?? comparator = new Comparator() { // from class: com.unity3d.services.core.network.domain.CleanupDirectory$invoke$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return AbstractC0702b.i(Long.valueOf(((File) t10).lastModified()), Long.valueOf(((File) t11).lastModified()));
                }
            };
            Intrinsics.checkNotNullParameter(c0527kU0, "<this>");
            Intrinsics.checkNotNullParameter(comparator, "comparator");
            h hVar = new h(c0527kU0, (CleanupDirectory$invoke$$inlined$sortedBy$1) comparator);
            j jVar = new j(Long.valueOf(j), w.f4882a);
            CleanupDirectory$invoke$additionalFiles$2 operation = new p() { // from class: com.unity3d.services.core.network.domain.CleanupDirectory$invoke$additionalFiles$2
                @Override // W9.p
                public final j invoke(j jVar2, File file) {
                    Intrinsics.checkNotNullParameter(jVar2, "<name for destructuring parameter 0>");
                    Intrinsics.checkNotNullParameter(file, "file");
                    return new j(Long.valueOf(((Number) jVar2.f4471a).longValue() - file.length()), t.R0((List) jVar2.f4472b, file));
                }
            };
            Intrinsics.checkNotNullParameter(hVar, "<this>");
            Intrinsics.checkNotNullParameter(operation, "operation");
            Object obj = null;
            n block = new n(jVar, hVar, operation, null);
            Intrinsics.checkNotNullParameter(block, "block");
            Intrinsics.checkNotNullParameter(block, "block");
            lb.j jVar2 = new lb.j();
            jVar2.f34250d = a.i(jVar2, jVar2, block);
            while (true) {
                if (!jVar2.hasNext()) {
                    break;
                }
                Object next2 = jVar2.next();
                if (((Number) ((j) next2).f4471a).longValue() <= j9) {
                    obj = next2;
                    break;
                }
            }
            j jVar3 = (j) obj;
            List list = arrayList2;
            if (jVar3 != null) {
                List list2 = (List) jVar3.f4472b;
                list = arrayList2;
                if (list2 != null) {
                    list = list2;
                }
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                ((File) it3.next()).delete();
            }
        }
    }
}
