package n7;

import B.I;
import J9.j;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.example.shortsky.modules.mine.PlayListActivity;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import o2.InterfaceC4102e;
import x5.InterfaceC4591a;

/* JADX INFO: renamed from: n7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4040b implements e, InterfaceC4102e, InterfaceC4591a {
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006c A[EDGE_INSN: B:91:0x006c->B:46:0x006c BREAK  A[LOOP:2: B:47:0x006e->B:58:0x0085], EDGE_INSN: B:92:0x006c->B:46:0x006c BREAK  A[LOOP:2: B:47:0x006e->B:58:0x0085, LOOP_LABEL: LOOP:2: B:47:0x006e->B:58:0x0085]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a2 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(r0.C4300b r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n7.C4040b.a(r0.b, android.text.Editable, int, int, boolean):boolean");
    }

    public static void d(Context context, int i7) {
        Intrinsics.checkNotNullParameter(context, "context");
        j[] jVarArr = (j[]) Arrays.copyOf(new j[]{new j(TextureRenderKeys.KEY_IS_INDEX, Integer.valueOf(i7))}, 1);
        Intent intent = new Intent(context, (Class<?>) PlayListActivity.class);
        if (jVarArr.length != 0) {
            com.bumptech.glide.d.A0(intent, (j[]) Arrays.copyOf(jVarArr, jVarArr.length));
        }
        if (!(context instanceof Activity)) {
            com.bumptech.glide.d.f0(intent);
        }
        context.startActivity(intent);
    }

    @Override // n7.e
    public void b(I i7) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) 0);
        while (true) {
            if (!i7.b()) {
                break;
            }
            sb2.append(i7.a());
            int i9 = i7.f348b + 1;
            i7.f348b = i9;
            if (J4.i.s(i7.f347a, i9, 5) != 5) {
                i7.f349c = 0;
                break;
            }
        }
        int length = sb2.length() - 1;
        StringBuilder sb3 = (StringBuilder) i7.f352f;
        int length2 = sb3.length() + length + 1;
        i7.d(length2);
        boolean z3 = ((g) i7.f353g).f35023b - length2 > 0;
        if (i7.b() || z3) {
            if (length <= 249) {
                sb2.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
                }
                sb2.setCharAt(0, (char) ((length / 250) + 249));
                sb2.insert(1, (char) (length % 250));
            }
        }
        int length3 = sb2.length();
        for (int i10 = 0; i10 < length3; i10++) {
            int length4 = (((sb3.length() + 1) * 149) % 255) + 1 + sb2.charAt(i10);
            if (length4 > 255) {
                length4 -= 256;
            }
            i7.e((char) length4);
        }
    }

    @Override // o2.InterfaceC4102e
    public boolean c() {
        return true;
    }

    @Override // x5.InterfaceC4591a
    public long getTime() {
        return System.currentTimeMillis();
    }

    @Override // o2.InterfaceC4102e
    public void shutdown() {
    }
}
