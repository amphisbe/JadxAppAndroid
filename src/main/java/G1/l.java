package g1;

import A0.A;
import A0.u;
import L0.K;
import R0.AbstractC0619b;
import R0.B;
import R0.F;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l implements R0.n, B {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f32103i;
    public long j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public u f32104l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f32106n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f32107o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f32108p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public R0.p f32109q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public k[] f32110r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long[][] f32111s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f32112t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f32113u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f32114v;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f32102h = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f32100f = new n();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f32101g = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u f32098d = new u(16);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f32099e = new ArrayDeque();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f32095a = new u(AbstractC0619b.f6825t);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f32096b = new u(4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f32097c = new u();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f32105m = -1;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0482  */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // R0.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(R0.o r38, R0.q r39) {
        /*
            Method dump skipped, instruction units count: 1632
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.l.b(R0.o, R0.q):int");
    }

    @Override // R0.n
    public final boolean c(R0.o oVar) {
        return j.h(oVar, false, false);
    }

    @Override // R0.n
    public final void d(K k) {
        this.f32109q = k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01b5, code lost:
    
        if (r9 >= r12) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01b7, code lost:
    
        r21 = r11.d();
        r6 = r11.d();
        r30 = r0;
        r11.z(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01c8, code lost:
    
        if (r6 != 1835360622) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ca, code lost:
    
        r2 = r11.l(r21 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01da, code lost:
    
        if (r6 != 1851878757) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01dc, code lost:
    
        r4 = r11.l(r21 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01e6, code lost:
    
        if (r6 != 1684108385) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01e8, code lost:
    
        r14 = r21;
        r5 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01ec, code lost:
    
        r11.z(r21 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01f1, code lost:
    
        r0 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01f5, code lost:
    
        r30 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01f7, code lost:
    
        if (r2 == null) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01f9, code lost:
    
        if (r4 == null) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01fc, code lost:
    
        if (r5 != (-1)) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01ff, code lost:
    
        r11.y(r5);
        r11.z(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0211, code lost:
    
        r2 = new b1.l(r2, r4, r11.l(r14 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0214, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0215, code lost:
    
        r11.y(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x021a, code lost:
    
        r30 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x021f, code lost:
    
        r0 = 16777215 & r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0226, code lost:
    
        if (r0 != 6516084) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0228, code lost:
    
        r2 = g1.j.a(r5, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0230, code lost:
    
        if (r0 == 7233901) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0235, code lost:
    
        if (r0 != 7631467) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x023c, code lost:
    
        if (r0 == 6516589) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0241, code lost:
    
        if (r0 != 7828084) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0248, code lost:
    
        if (r0 != 6578553) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x024a, code lost:
    
        r2 = g1.j.e(r5, r11, "TDRC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0254, code lost:
    
        if (r0 != 4280916) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0256, code lost:
    
        r2 = g1.j.e(r5, r11, "TPE1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0260, code lost:
    
        if (r0 != 7630703) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0262, code lost:
    
        r2 = g1.j.e(r5, r11, "TSSE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x026c, code lost:
    
        if (r0 != 6384738) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x026e, code lost:
    
        r2 = g1.j.e(r5, r11, "TALB");
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0278, code lost:
    
        if (r0 != 7108978) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x027a, code lost:
    
        r2 = g1.j.e(r5, r11, "USLT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0284, code lost:
    
        if (r0 != 6776174) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0286, code lost:
    
        r2 = g1.j.e(r5, r11, "TCON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x028e, code lost:
    
        if (r0 != 6779504) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0290, code lost:
    
        r2 = g1.j.e(r5, r11, "TIT1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0298, code lost:
    
        r4 = java.lang.String.valueOf(C1.w.e(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02a6, code lost:
    
        if (r4.length() == 0) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02a8, code lost:
    
        r0 = "Skipped unknown metadata entry: ".concat(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02ad, code lost:
    
        r0 = new java.lang.String("Skipped unknown metadata entry: ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02b3, code lost:
    
        android.util.Log.d("MetadataUtil", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02b6, code lost:
    
        r11.y(r12);
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x02bb, code lost:
    
        r2 = g1.j.e(r5, r11, "TCOM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02c3, code lost:
    
        r2 = g1.j.e(r5, r11, "TIT2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02cb, code lost:
    
        if (r2 == null) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02cd, code lost:
    
        r3.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02d0, code lost:
    
        r0 = r30;
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02db, code lost:
    
        r11.y(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02de, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x02e4, code lost:
    
        if (r3.isEmpty() == false) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x02e6, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02e8, code lost:
    
        r0 = new y0.F(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x02ed, code lost:
    
        r21 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008f, code lost:
    
        r11.y(r0);
        r0 = r0 + r3;
        r11.z(r4);
        r3 = new java.util.ArrayList();
        r6 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009b, code lost:
    
        r5 = r11.f68a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
    
        if (r5 >= r0) goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009f, code lost:
    
        r12 = r11.d() + r5;
        r5 = r11.d();
        r4 = (r5 >> 24) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b2, code lost:
    
        if (r4 == 169) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b6, code lost:
    
        if (r4 != 253) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b8, code lost:
    
        r30 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c0, code lost:
    
        if (r5 != 1735291493) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c2, code lost:
    
        r4 = g1.j.g(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c6, code lost:
    
        if (r4 <= 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ca, code lost:
    
        if (r4 > 192) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cc, code lost:
    
        r4 = g1.j.f32088a[r4 - r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d2, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d3, code lost:
    
        if (r4 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d5, code lost:
    
        r2 = new b1.o("TCON", null, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00dc, code lost:
    
        android.util.Log.w("MetadataUtil", "Failed to parse standard genre code");
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e2, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e3, code lost:
    
        r11.y(r12);
        r30 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ef, code lost:
    
        if (r5 != 1684632427) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f1, code lost:
    
        r2 = g1.j.c(r5, r11, "TPOS");
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00fe, code lost:
    
        if (r5 != 1953655662) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0100, code lost:
    
        r2 = g1.j.c(r5, r11, "TRCK");
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x010a, code lost:
    
        if (r5 != 1953329263) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010c, code lost:
    
        r2 = g1.j.f(r5, "TBPM", r11, r6, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0117, code lost:
    
        if (r5 != 1668311404) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0119, code lost:
    
        r2 = g1.j.f(r5, "TCMP", r11, r6, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0123, code lost:
    
        if (r5 != 1668249202) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0125, code lost:
    
        r2 = g1.j.b(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012d, code lost:
    
        if (r5 != 1631670868) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012f, code lost:
    
        r2 = g1.j.e(r5, r11, "TPE2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0139, code lost:
    
        if (r5 != 1936682605) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x013b, code lost:
    
        r2 = g1.j.e(r5, r11, "TSOT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0145, code lost:
    
        if (r5 != 1936679276) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0147, code lost:
    
        r2 = g1.j.e(r5, r11, "TSO2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0151, code lost:
    
        if (r5 != 1936679282) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0153, code lost:
    
        r2 = g1.j.e(r5, r11, "TSOA");
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x015d, code lost:
    
        if (r5 != 1936679265) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x015f, code lost:
    
        r2 = g1.j.e(r5, r11, "TSOP");
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x016a, code lost:
    
        if (r5 != 1936679791) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x016c, code lost:
    
        r2 = g1.j.e(r5, r11, "TSOC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0177, code lost:
    
        if (r5 != 1920233063) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0179, code lost:
    
        r2 = g1.j.f(r5, "ITUNESADVISORY", r11, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0185, code lost:
    
        if (r5 != 1885823344) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0187, code lost:
    
        r2 = g1.j.f(r5, "ITUNESGAPLESS", r11, false, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0193, code lost:
    
        if (r5 != 1936683886) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0195, code lost:
    
        r2 = g1.j.e(r5, r11, "TVSHOWSORT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01a0, code lost:
    
        if (r5 != 1953919848) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01a2, code lost:
    
        r2 = g1.j.e(r5, r11, "TVSHOW");
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ad, code lost:
    
        if (r5 != 757935405) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01af, code lost:
    
        r2 = null;
        r4 = null;
        r5 = -1;
        r14 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01b3, code lost:
    
        r9 = r11.f68a;
     */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0579 A[PHI: r0
  0x0579: PHI (r0v23 y0.F) = (r0v9 y0.F), (r0v9 y0.F), (r0v17 y0.F), (r0v9 y0.F) binds: [B:281:0x057d, B:282:0x057f, B:381:0x0579, B:277:0x0573] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0619 A[LOOP:12: B:316:0x0616->B:318:0x0619, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x05f5 A[EDGE_INSN: B:376:0x05f5->B:315:0x05f5 BREAK  A[LOOP:9: B:243:0x04c7->B:314:0x05ea], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(long r33) throws y0.H {
        /*
            Method dump skipped, instruction units count: 1709
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.l.e(long):void");
    }

    @Override // R0.B
    public final long getDurationUs() {
        return this.f32113u;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e2 A[EDGE_INSN: B:74:0x00e2->B:66:0x00e2 BREAK  A[LOOP:1: B:31:0x006f->B:65:0x00da], SYNTHETIC] */
    @Override // R0.B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final R0.A getSeekPoints(long r22) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.l.getSeekPoints(long):R0.A");
    }

    @Override // R0.B
    public final boolean isSeekable() {
        return true;
    }

    @Override // R0.n
    public final void release() {
    }

    @Override // R0.n
    public final void seek(long j, long j9) {
        this.f32099e.clear();
        this.k = 0;
        this.f32105m = -1;
        this.f32106n = 0;
        this.f32107o = 0;
        this.f32108p = 0;
        if (j == 0) {
            if (this.f32102h != 3) {
                this.f32102h = 0;
                this.k = 0;
                return;
            } else {
                n nVar = this.f32100f;
                nVar.f32119a.clear();
                nVar.f32120b = 0;
                this.f32101g.clear();
                return;
            }
        }
        k[] kVarArr = this.f32110r;
        if (kVarArr != null) {
            for (k kVar : kVarArr) {
                r rVar = kVar.f32091b;
                int iF = A.f(rVar.f32157f, j9, false);
                while (true) {
                    if (iF < 0) {
                        iF = -1;
                        break;
                    } else if ((rVar.f32158g[iF] & 1) != 0) {
                        break;
                    } else {
                        iF--;
                    }
                }
                if (iF == -1) {
                    iF = rVar.a(j9);
                }
                kVar.f32094e = iF;
                F f5 = kVar.f32093d;
                if (f5 != null) {
                    f5.f6796b = false;
                    f5.f6797c = 0;
                }
            }
        }
    }
}
