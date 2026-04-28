package com.unity3d.services.core.extensions;

import J9.A;
import J9.k;
import O9.a;
import P9.e;
import P9.j;
import W9.l;
import W9.p;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ob.AbstractC4133C;
import ob.F;
import ob.InterfaceC4131A;
import xb.InterfaceC4636a;
import xb.c;
import xb.d;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a0\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a0\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001aA\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\t\u001a\u00020\b2\u001e\b\u0004\u0010\f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\b0\nH\u0086Hø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000e\";\u0010\u0012\u001a&\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000fj\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0010`\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\u0082\u0002\u000b\n\u0005\b\u009920\u0001\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"R", "Lkotlin/Function0;", "block", "LJ9/l;", "runSuspendCatching", "(LW9/a;)Ljava/lang/Object;", "runReturnSuspendCatching", "T", "", "key", "Lkotlin/Function1;", "LN9/d;", TextureRenderKeys.KEY_IS_ACTION, "memoize", "(Ljava/lang/Object;LW9/l;LN9/d;)Ljava/lang/Object;", "Ljava/util/LinkedHashMap;", "Lob/F;", "Lkotlin/collections/LinkedHashMap;", "deferreds", "Ljava/util/LinkedHashMap;", "getDeferreds", "()Ljava/util/LinkedHashMap;", "Lxb/a;", "mutex", "Lxb/a;", "getMutex", "()Lxb/a;", "unity-ads_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoroutineExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExtensions.kt\ncom/unity3d/services/core/extensions/CoroutineExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n14#1,6:48\n1#2:54\n*S KotlinDebug\n*F\n+ 1 CoroutineExtensions.kt\ncom/unity3d/services/core/extensions/CoroutineExtensionsKt\n*L\n24#1:48,6\n*E\n"})
public final class CoroutineExtensionsKt {
    private static final LinkedHashMap<Object, F> deferreds = new LinkedHashMap<Object, F>() { // from class: com.unity3d.services.core.extensions.CoroutineExtensionsKt$deferreds$1
        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof F) {
                return containsValue((F) obj);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<Object, F>> entrySet() {
            return getEntries();
        }

        public /* bridge */ Set<Map.Entry<Object, F>> getEntries() {
            return super.entrySet();
        }

        public /* bridge */ Set<Object> getKeys() {
            return super.keySet();
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        public /* bridge */ Collection<F> getValues() {
            return super.values();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Object> keySet() {
            return getKeys();
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if (obj != null && (obj2 instanceof F)) {
                return remove(obj, (F) obj2);
            }
            return false;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<Object, F> eldest) {
            Intrinsics.checkNotNullParameter(eldest, "eldest");
            return size() > 100;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<F> values() {
            return getValues();
        }

        public /* bridge */ boolean containsValue(F f5) {
            return super.containsValue((Object) f5);
        }

        public /* bridge */ boolean remove(Object obj, F f5) {
            return super.remove(obj, (Object) f5);
        }
    };
    private static final InterfaceC4636a mutex = d.a();

    /* JADX INFO: renamed from: com.unity3d.services.core.extensions.CoroutineExtensionsKt$memoize$2, reason: invalid class name */
    @e(c = "com.unity3d.services.core.extensions.CoroutineExtensionsKt$memoize$2", f = "CoroutineExtensions.kt", l = {53, 45}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lob/A;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nCoroutineExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExtensions.kt\ncom/unity3d/services/core/extensions/CoroutineExtensionsKt$memoize$2\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,47:1\n107#2,8:48\n116#2:63\n115#2,2:64\n361#3,7:56\n*S KotlinDebug\n*F\n+ 1 CoroutineExtensions.kt\ncom/unity3d/services/core/extensions/CoroutineExtensionsKt$memoize$2\n*L\n40#1:48,8\n40#1:63\n40#1:64,2\n41#1:56,7\n*E\n"})
    public static final class AnonymousClass2 extends j implements p {
        final /* synthetic */ l $action;
        final /* synthetic */ Object $key;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Object obj, l lVar, N9.d dVar) {
            super(2, dVar);
            this.$key = obj;
            this.$action = lVar;
        }

        @Override // P9.a
        public final N9.d create(Object obj, N9.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$key, this.$action, dVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // P9.a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4131A interfaceC4131A;
            Object obj2;
            l lVar;
            InterfaceC4636a interfaceC4636a;
            a aVar = a.f6161a;
            int i7 = this.label;
            try {
                if (i7 == 0) {
                    I4.d.u(obj);
                    interfaceC4131A = (InterfaceC4131A) this.L$0;
                    InterfaceC4636a mutex = CoroutineExtensionsKt.getMutex();
                    Object obj3 = this.$key;
                    l lVar2 = this.$action;
                    this.L$0 = interfaceC4131A;
                    this.L$1 = mutex;
                    this.L$2 = obj3;
                    this.L$3 = lVar2;
                    this.label = 1;
                    c cVar = (c) mutex;
                    if (cVar.d(this) == aVar) {
                        return aVar;
                    }
                    obj2 = obj3;
                    lVar = lVar2;
                    interfaceC4636a = cVar;
                } else {
                    if (i7 != 1) {
                        if (i7 == 2) {
                            I4.d.u(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    lVar = (l) this.L$3;
                    obj2 = this.L$2;
                    interfaceC4636a = (InterfaceC4636a) this.L$1;
                    interfaceC4131A = (InterfaceC4131A) this.L$0;
                    I4.d.u(obj);
                }
                LinkedHashMap<Object, F> deferreds = CoroutineExtensionsKt.getDeferreds();
                F fG = deferreds.get(obj2);
                if (fG == null) {
                    fG = AbstractC4133C.g(interfaceC4131A, new CoroutineExtensionsKt$memoize$2$deferred$1$1$1(lVar, null));
                    deferreds.put(obj2, fG);
                }
                F f5 = fG;
                ((c) interfaceC4636a).e(null);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                obj = f5.c(this);
                return obj == aVar ? aVar : obj;
            } catch (Throwable th) {
                ((c) interfaceC4636a).e(null);
                throw th;
            }
        }

        public final Object invokeSuspend$$forInline(Object obj) {
            InterfaceC4131A interfaceC4131A = (InterfaceC4131A) this.L$0;
            InterfaceC4636a mutex = CoroutineExtensionsKt.getMutex();
            Object obj2 = this.$key;
            l lVar = this.$action;
            InlineMarker.mark(0);
            c cVar = (c) mutex;
            cVar.d(this);
            InlineMarker.mark(1);
            try {
                LinkedHashMap<Object, F> deferreds = CoroutineExtensionsKt.getDeferreds();
                F fG = deferreds.get(obj2);
                if (fG == null) {
                    fG = AbstractC4133C.g(interfaceC4131A, new CoroutineExtensionsKt$memoize$2$deferred$1$1$1(lVar, null));
                    deferreds.put(obj2, fG);
                }
                F f5 = fG;
                cVar.e(null);
                InlineMarker.mark(0);
                Object objC = f5.c(this);
                InlineMarker.mark(1);
                return objC;
            } catch (Throwable th) {
                cVar.e(null);
                throw th;
            }
        }

        @Override // W9.p
        public final Object invoke(InterfaceC4131A interfaceC4131A, N9.d dVar) {
            return ((AnonymousClass2) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
        }
    }

    public static final LinkedHashMap<Object, F> getDeferreds() {
        return deferreds;
    }

    public static final InterfaceC4636a getMutex() {
        return mutex;
    }

    public static final <T> Object memoize(Object obj, l lVar, N9.d dVar) {
        return AbstractC4133C.j(new AnonymousClass2(obj, lVar, null), dVar);
    }

    private static final <T> Object memoize$$forInline(Object obj, l lVar, N9.d dVar) throws Throwable {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(obj, lVar, null);
        InlineMarker.mark(0);
        Object objJ = AbstractC4133C.j(anonymousClass2, dVar);
        InlineMarker.mark(1);
        return objJ;
    }

    public static final <R> Object runReturnSuspendCatching(W9.a block) {
        Object objE;
        Throwable thA;
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            objE = block.invoke();
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th) {
            objE = I4.d.e(th);
        }
        return ((objE instanceof k) && (thA = J9.l.a(objE)) != null) ? I4.d.e(thA) : objE;
    }

    public static final <R> Object runSuspendCatching(W9.a block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke();
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th) {
            return I4.d.e(th);
        }
    }
}
