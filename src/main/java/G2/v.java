package g2;

import android.graphics.ImageDecoder;
import android.os.Build;
import dc.A;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class v implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f32215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p2.l f32216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32217c;

    public v(w wVar, p2.l lVar, boolean z3) {
        this.f32215a = wVar;
        this.f32216b = lVar;
        this.f32217c = z3;
    }

    public static final ImageDecoder.Source b(v vVar, w wVar) {
        vVar.getClass();
        A aH = wVar.h();
        if (aH != null) {
            return ImageDecoder.createSource(aH.e());
        }
        J4.i iVarK = wVar.k();
        boolean z3 = iVarK instanceof C3505a;
        p2.l lVar = vVar.f32216b;
        if (z3) {
            return ImageDecoder.createSource(lVar.f35894a.getAssets(), ((C3505a) iVarK).f32160g);
        }
        if (iVarK instanceof e) {
            return ImageDecoder.createSource(lVar.f35894a.getContentResolver(), ((e) iVarK).f32172g);
        }
        if (iVarK instanceof y) {
            y yVar = (y) iVarK;
            if (Intrinsics.areEqual(yVar.f32220g, lVar.f35894a.getPackageName())) {
                return ImageDecoder.createSource(lVar.f35894a.getResources(), yVar.f32221h);
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        return i7 >= 31 ? ImageDecoder.createSource(wVar.l().D()) : i7 == 30 ? ImageDecoder.createSource(ByteBuffer.wrap(wVar.l().D())) : ImageDecoder.createSource(wVar.d().e());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // g2.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(N9.d r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof g2.r
            if (r0 == 0) goto L13
            r0 = r8
            g2.r r0 = (g2.r) r0
            int r1 = r0.f32206e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f32206e = r1
            goto L1a
        L13:
            g2.r r0 = new g2.r
            P9.c r8 = (P9.c) r8
            r0.<init>(r7, r8)
        L1a:
            java.lang.Object r8 = r0.f32204c
            O9.a r1 = O9.a.f6161a
            int r2 = r0.f32206e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r0 = r0.f32202a
            kotlin.jvm.internal.Ref$BooleanRef r0 = (kotlin.jvm.internal.Ref.BooleanRef) r0
            I4.d.u(r8)
            goto L71
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L38:
            kotlin.jvm.internal.Ref$BooleanRef r2 = r0.f32203b
            java.lang.Object r4 = r0.f32202a
            g2.v r4 = (g2.v) r4
            I4.d.u(r8)
            goto L60
        L42:
            I4.d.u(r8)
            kotlin.jvm.internal.Ref$BooleanRef r8 = new kotlin.jvm.internal.Ref$BooleanRef
            r8.<init>()
            g2.t r2 = new g2.t
            r2.<init>(r7, r8)
            r0.f32202a = r7
            r0.f32203b = r8
            r0.f32206e = r4
            java.lang.Object r2 = ob.AbstractC4133C.C(r2, r0)
            if (r2 != r1) goto L5c
            return r1
        L5c:
            r4 = r7
            r6 = r2
            r2 = r8
            r8 = r6
        L60:
            android.graphics.drawable.Drawable r8 = (android.graphics.drawable.Drawable) r8
            r0.f32202a = r2
            r5 = 0
            r0.f32203b = r5
            r0.f32206e = r3
            android.graphics.drawable.Drawable r8 = r4.c(r8, r0)
            if (r8 != r1) goto L70
            return r1
        L70:
            r0 = r2
        L71:
            android.graphics.drawable.Drawable r8 = (android.graphics.drawable.Drawable) r8
            boolean r0 = r0.element
            g2.f r1 = new g2.f
            r1.<init>(r8, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g2.v.a(N9.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.drawable.Drawable c(android.graphics.drawable.Drawable r5, P9.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof g2.u
            if (r0 == 0) goto L13
            r0 = r6
            g2.u r0 = (g2.u) r0
            int r1 = r0.f32214c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f32214c = r1
            goto L18
        L13:
            g2.u r0 = new g2.u
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f32212a
            O9.a r1 = O9.a.f6161a
            int r0 = r0.f32214c
            if (r0 == 0) goto L31
            r5 = 1
            if (r0 != r5) goto L29
            I4.d.u(r6)
            r5 = 0
            r6 = r5
            goto L67
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            I4.d.u(r6)
            boolean r6 = com.google.android.gms.internal.consent_sdk.a.s(r5)
            if (r6 != 0) goto L3b
            return r5
        L3b:
            android.graphics.drawable.AnimatedImageDrawable r6 = com.google.android.gms.internal.consent_sdk.a.g(r5)
            p2.l r0 = r4.f32216b
            p2.m r1 = r0.f35903l
            java.util.Map r1 = r1.f35908a
            java.lang.String r2 = "coil#repeat_count"
            java.lang.Object r1 = r1.get(r2)
            if (r1 != 0) goto L7d
            com.google.android.gms.internal.consent_sdk.a.p(r6)
            p2.m r6 = r0.f35903l
            java.util.Map r0 = r6.f35908a
            java.lang.String r1 = "coil#animation_start_callback"
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L77
            java.util.Map r6 = r6.f35908a
            java.lang.String r0 = "coil#animation_end_callback"
            java.lang.Object r6 = r6.get(r0)
            if (r6 != 0) goto L71
            r6 = r4
        L67:
            i2.c r0 = new i2.c
            p2.l r6 = r6.f32216b
            int r6 = r6.f35898e
            r0.<init>(r5, r6)
            return r0
        L71:
            java.lang.ClassCastException r5 = new java.lang.ClassCastException
            r5.<init>()
            throw r5
        L77:
            java.lang.ClassCastException r5 = new java.lang.ClassCastException
            r5.<init>()
            throw r5
        L7d:
            java.lang.ClassCastException r5 = new java.lang.ClassCastException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: g2.v.c(android.graphics.drawable.Drawable, P9.c):android.graphics.drawable.Drawable");
    }
}
