package com.unity3d.ads.core.domain;

import J9.A;
import N9.d;
import P9.e;
import P9.j;
import W9.p;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import kotlin.Metadata;
import ob.InterfaceC4131A;
import rb.c0;

/* JADX INFO: loaded from: classes4.dex */
@e(c = "com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1", f = "CleanUpWhenOpportunityExpires.kt", l = {33, 34, 39}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "LJ9/A;", "<anonymous>", "(Lob/A;)V"}, k = 3, mv = {1, 8, 0})
public final class CleanUpWhenOpportunityExpires$invoke$job$1 extends j implements p {
    final /* synthetic */ AdObject $adObject;
    int label;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1, reason: invalid class name */
    @e(c = "com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1", f = "CleanUpWhenOpportunityExpires.kt", l = {41}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lob/A;", "LJ9/A;", "<anonymous>", "(Lob/A;)V"}, k = 3, mv = {1, 8, 0})
    public static final class AnonymousClass1 extends j implements p {
        final /* synthetic */ AdObject $adObject;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AdObject adObject, d dVar) {
            super(2, dVar);
            this.$adObject = adObject;
        }

        @Override // P9.a
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.$adObject, dVar);
        }

        @Override // P9.a
        public final Object invokeSuspend(Object obj) {
            O9.a aVar = O9.a.f6161a;
            int i7 = this.label;
            if (i7 == 0) {
                I4.d.u(obj);
                ((c0) this.$adObject.getState()).g(AdObjectState.EXPIRED);
                AdPlayer adPlayer = this.$adObject.getAdPlayer();
                this.label = 1;
                if (adPlayer.destroy(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                I4.d.u(obj);
            }
            return A.f4453a;
        }

        @Override // W9.p
        public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
            return ((AnonymousClass1) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanUpWhenOpportunityExpires$invoke$job$1(AdObject adObject, d dVar) {
        super(2, dVar);
        this.$adObject = adObject;
    }

    @Override // P9.a
    public final d create(Object obj, d dVar) {
        return new CleanUpWhenOpportunityExpires$invoke$job$1(this.$adObject, dVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    @Override // P9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            O9.a r0 = O9.a.f6161a
            int r1 = r7.label
            J9.A r2 = J9.A.f4453a
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L26
            if (r1 == r5) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            I4.d.u(r8)
            goto L89
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            I4.d.u(r8)
            goto L66
        L22:
            I4.d.u(r8)
            goto L51
        L26:
            I4.d.u(r8)
            com.unity3d.ads.core.data.model.AdObject r8 = r7.$adObject
            rb.P r8 = r8.getTtl()
            rb.c0 r8 = (rb.c0) r8
            java.lang.Object r8 = r8.getValue()
            nb.a r8 = (nb.C4088a) r8
            if (r8 == 0) goto L3c
            long r5 = r8.f35204a
            goto L55
        L3c:
            com.unity3d.ads.core.data.model.AdObject r8 = r7.$adObject
            rb.P r8 = r8.getTtl()
            o7.h r1 = new o7.h
            r6 = 5
            r1.<init>(r8, r6)
            r7.label = r5
            java.lang.Object r8 = rb.W.i(r1, r7)
            if (r8 != r0) goto L51
            return r0
        L51:
            nb.a r8 = (nb.C4088a) r8
            long r5 = r8.f35204a
        L55:
            r7.label = r4
            long r4 = ob.AbstractC4133C.E(r5)
            java.lang.Object r8 = ob.AbstractC4133C.k(r4, r7)
            if (r8 != r0) goto L62
            goto L63
        L62:
            r8 = r2
        L63:
            if (r8 != r0) goto L66
            return r0
        L66:
            com.unity3d.ads.core.data.model.AdObject r8 = r7.$adObject
            rb.P r8 = r8.getState()
            rb.c0 r8 = (rb.c0) r8
            java.lang.Object r8 = r8.getValue()
            com.unity3d.ads.core.data.model.AdObjectState r1 = com.unity3d.ads.core.data.model.AdObjectState.SHOWING
            if (r8 == r1) goto L89
            ob.t0 r8 = ob.t0.f35659a
            com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1 r1 = new com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1
            com.unity3d.ads.core.data.model.AdObject r4 = r7.$adObject
            r5 = 0
            r1.<init>(r4, r5)
            r7.label = r3
            java.lang.Object r8 = ob.AbstractC4133C.G(r8, r1, r7)
            if (r8 != r0) goto L89
            return r0
        L89:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // W9.p
    public final Object invoke(InterfaceC4131A interfaceC4131A, d dVar) {
        return ((CleanUpWhenOpportunityExpires$invoke$job$1) create(interfaceC4131A, dVar)).invokeSuspend(A.f4453a);
    }
}
