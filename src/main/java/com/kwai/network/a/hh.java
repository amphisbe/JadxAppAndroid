package com.kwai.network.a;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b&\u0018\u00002\u00020\u0001:\u0003\u001e\u001f B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0011\u001a\u0004\u0018\u00010\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018¨\u0006!"}, d2 = {"Lcom/kwai/network/library/neo/Operator;", "", "", "op", "", "prec", "assoc", "argc", "flag", "<init>", "(Ljava/lang/String;IIII)V", "toString", "()Ljava/lang/String;", "Lcom/kwai/network/library/neo/Context;", "ctx", "a", "b", "eval", "(Lcom/kwai/network/library/neo/Context;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "useCustomArgc", "()Z", "I", "getArgc", "()I", "getAssoc", "getFlag", "Ljava/lang/String;", "getOp", "getPrec", "ArithmeticOperator", "Companion", "CompareOperator", "neoDsl_release"}, k = 1, mv = {1, 4, 1})
public abstract class hh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22309e;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final y f22285C = new y();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final hh f22286f = new r("*", 13);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final hh f22287g = new n("/", 13);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final hh f22288h = new q("%", 13);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final hh f22289i = new b("+", 12);
    public static final hh j = new v("-", 12);
    public static final hh k = new s("!", 14, 2, 1, 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final hh f22290l = new k("<", 10);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final hh f22291m = new l("<=", 10);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final hh f22292n = new i(">", 10);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final hh f22293o = new j(">=", 10);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final hh f22294p = new h("==", 9);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final hh f22295q = new m("!=", 9);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final hh f22296r = new o("&&", 5, 1, 2, 0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final hh f22297s = new p("||", 4, 1, 2, 0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final hh f22298t = new w("?", 3, 2, 1, 0);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final hh f22299u = new x(":", 2, 1, 3, 0);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final hh f22300v = new u("=", 1, 1, 2, 4);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final hh f22301w = new c("(", 0, 0, 0, 0);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final hh f22302x = new d(")", 0, 0, 0, 0);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final hh f22303y = new g(",", 0, 1, 0, 0);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final hh f22304z = new e("{", -1, 0, 0, 0);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final hh f22283A = new f("}", -1, 0, 0, 0);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final hh f22284B = new t(";", -1, 0, 0, 0);

    public static abstract class a extends hh {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String op, int i7) {
            super(op, i7, 1, 2, 0);
            Intrinsics.checkNotNullParameter(op, "op");
        }

        public abstract double a(eh ehVar, double d9, double d10);

        public abstract int a(eh ehVar, int i7, int i9);

        @Override // com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            if (obj == null) {
                obj = 0;
            }
            if (obj2 == null) {
                obj2 = 0;
            }
            if ((obj instanceof Number) && (obj2 instanceof Number)) {
                return ((obj instanceof Integer) && (obj2 instanceof Integer)) ? Integer.valueOf(a(ehVar, ((Number) obj).intValue(), ((Number) obj2).intValue())) : Double.valueOf(a(ehVar, ((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
            }
            throw new ArithmeticException("arithmetic op " + this.f22305a + " not supported on " + obj + " and " + obj2);
        }
    }

    public static final class b extends a {
        public b(String str, int i7) {
            super(str, i7);
        }

        @Override // com.kwai.network.a.hh.a
        public double a(eh ehVar, double d9, double d10) {
            return d9 + d10;
        }

        @Override // com.kwai.network.a.hh.a
        public int a(eh ehVar, int i7, int i9) {
            return i7 + i9;
        }

        @Override // com.kwai.network.a.hh.a, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            if (!(obj instanceof String) && !(obj2 instanceof String)) {
                return super.a(ehVar, obj, obj2);
            }
            if (obj == null) {
                return obj2;
            }
            if (obj2 == null) {
                return obj;
            }
            return obj.toString() + obj2.toString();
        }
    }

    public static final class c extends hh {
        public c(String str, int i7, int i9, int i10, int i11) {
            super(str, i7, i9, i10, i11);
        }

        @Override // com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static final class d extends hh {
        public d(String str, int i7, int i9, int i10, int i11) {
            super(str, i7, i9, i10, i11);
        }

        @Override // com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static final class e extends hh {
        public e(String str, int i7, int i9, int i10, int i11) {
            super(str, i7, i9, i10, i11);
        }

        @Override // com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static final class f extends hh {
        public f(String str, int i7, int i9, int i10, int i11) {
            super(str, i7, i9, i10, i11);
        }

        @Override // com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static final class g extends hh {
        public g(String str, int i7, int i9, int i10, int i11) {
            super(str, i7, i9, i10, i11);
        }

        @Override // com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static final class h extends z {
        public h(String str, int i7) {
            super(str, i7);
        }

        @Override // com.kwai.network.a.hh.z
        public Object a(int i7, boolean z3) {
            return Integer.valueOf((!z3 && i7 == 0) ? 1 : 0);
        }
    }

    public static final class i extends z {
        public i(String str, int i7) {
            super(str, i7);
        }

        @Override // com.kwai.network.a.hh.z
        public Object a(int i7, boolean z3) {
            return Integer.valueOf((!z3 && i7 > 0) ? 1 : 0);
        }
    }

    public static final class j extends z {
        public j(String str, int i7) {
            super(str, i7);
        }

        @Override // com.kwai.network.a.hh.z
        public Object a(int i7, boolean z3) {
            return Integer.valueOf((!z3 && i7 >= 0) ? 1 : 0);
        }
    }

    public static final class k extends z {
        public k(String str, int i7) {
            super(str, i7);
        }

        @Override // com.kwai.network.a.hh.z
        public Object a(int i7, boolean z3) {
            return Integer.valueOf((!z3 && i7 < 0) ? 1 : 0);
        }
    }

    public static final class l extends z {
        public l(String str, int i7) {
            super(str, i7);
        }

        @Override // com.kwai.network.a.hh.z
        public Object a(int i7, boolean z3) {
            return Integer.valueOf((!z3 && i7 <= 0) ? 1 : 0);
        }
    }

    public static final class m extends z {
        public m(String str, int i7) {
            super(str, i7);
        }

        @Override // com.kwai.network.a.hh.z
        public Object a(int i7, boolean z3) {
            return Integer.valueOf((!z3 && i7 == 0) ? 0 : 1);
        }
    }

    public static final class n extends a {
        public n(String str, int i7) {
            super(str, i7);
        }

        @Override // com.kwai.network.a.hh.a
        public double a(eh ehVar, double d9, double d10) {
            return d9 / d10;
        }

        @Override // com.kwai.network.a.hh.a
        public int a(eh ehVar, int i7, int i9) {
            return i7 / i9;
        }
    }

    public static final class o extends hh {
        public o(String str, int i7, int i9, int i10, int i11) {
            super(str, i7, i9, i10, i11);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x003c  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
        @Override // com.kwai.network.a.hh
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(com.kwai.network.a.eh r5, java.lang.Object r6, java.lang.Object r7) {
            /*
                r4 = this;
                boolean r5 = r6 instanceof java.lang.Integer
                r0 = 0
                r2 = 0
                r3 = 1
                if (r5 == 0) goto L11
                java.lang.Number r6 = (java.lang.Number) r6
                int r5 = r6.intValue()
                if (r5 == 0) goto L3c
                goto L3a
            L11:
                boolean r5 = r6 instanceof java.lang.Number
                if (r5 == 0) goto L20
                java.lang.Number r6 = (java.lang.Number) r6
                double r5 = r6.doubleValue()
                int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r5 == 0) goto L3c
                goto L3a
            L20:
                boolean r5 = r6 instanceof java.lang.String
                if (r5 == 0) goto L2d
                java.lang.String r6 = (java.lang.String) r6
                int r5 = r6.length()
                if (r5 <= 0) goto L3c
                goto L3a
            L2d:
                boolean r5 = r6 instanceof java.lang.Boolean
                if (r5 == 0) goto L38
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r5 = r6.booleanValue()
                goto L3d
            L38:
                if (r6 == 0) goto L3c
            L3a:
                r5 = r3
                goto L3d
            L3c:
                r5 = r2
            L3d:
                if (r5 == 0) goto L7b
                boolean r5 = r7 instanceof java.lang.Integer
                if (r5 == 0) goto L4c
                java.lang.Number r7 = (java.lang.Number) r7
                int r5 = r7.intValue()
                if (r5 == 0) goto L77
                goto L75
            L4c:
                boolean r5 = r7 instanceof java.lang.Number
                if (r5 == 0) goto L5b
                java.lang.Number r7 = (java.lang.Number) r7
                double r5 = r7.doubleValue()
                int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r5 == 0) goto L77
                goto L75
            L5b:
                boolean r5 = r7 instanceof java.lang.String
                if (r5 == 0) goto L68
                java.lang.String r7 = (java.lang.String) r7
                int r5 = r7.length()
                if (r5 <= 0) goto L77
                goto L75
            L68:
                boolean r5 = r7 instanceof java.lang.Boolean
                if (r5 == 0) goto L73
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r5 = r7.booleanValue()
                goto L78
            L73:
                if (r7 == 0) goto L77
            L75:
                r5 = r3
                goto L78
            L77:
                r5 = r2
            L78:
                if (r5 == 0) goto L7b
                r2 = r3
            L7b:
                java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.hh.o.a(com.kwai.network.a.eh, java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    public static final class p extends hh {
        public p(String str, int i7, int i9, int i10, int i11) {
            super(str, i7, i9, i10, i11);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x003c  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
        @Override // com.kwai.network.a.hh
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(com.kwai.network.a.eh r5, java.lang.Object r6, java.lang.Object r7) {
            /*
                r4 = this;
                boolean r5 = r6 instanceof java.lang.Integer
                r0 = 0
                r2 = 0
                r3 = 1
                if (r5 == 0) goto L11
                java.lang.Number r6 = (java.lang.Number) r6
                int r5 = r6.intValue()
                if (r5 == 0) goto L3c
                goto L3a
            L11:
                boolean r5 = r6 instanceof java.lang.Number
                if (r5 == 0) goto L20
                java.lang.Number r6 = (java.lang.Number) r6
                double r5 = r6.doubleValue()
                int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r5 == 0) goto L3c
                goto L3a
            L20:
                boolean r5 = r6 instanceof java.lang.String
                if (r5 == 0) goto L2d
                java.lang.String r6 = (java.lang.String) r6
                int r5 = r6.length()
                if (r5 <= 0) goto L3c
                goto L3a
            L2d:
                boolean r5 = r6 instanceof java.lang.Boolean
                if (r5 == 0) goto L38
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r5 = r6.booleanValue()
                goto L3d
            L38:
                if (r6 == 0) goto L3c
            L3a:
                r5 = r3
                goto L3d
            L3c:
                r5 = r2
            L3d:
                if (r5 != 0) goto L7a
                boolean r5 = r7 instanceof java.lang.Integer
                if (r5 == 0) goto L4c
                java.lang.Number r7 = (java.lang.Number) r7
                int r5 = r7.intValue()
                if (r5 == 0) goto L77
                goto L75
            L4c:
                boolean r5 = r7 instanceof java.lang.Number
                if (r5 == 0) goto L5b
                java.lang.Number r7 = (java.lang.Number) r7
                double r5 = r7.doubleValue()
                int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r5 == 0) goto L77
                goto L75
            L5b:
                boolean r5 = r7 instanceof java.lang.String
                if (r5 == 0) goto L68
                java.lang.String r7 = (java.lang.String) r7
                int r5 = r7.length()
                if (r5 <= 0) goto L77
                goto L75
            L68:
                boolean r5 = r7 instanceof java.lang.Boolean
                if (r5 == 0) goto L73
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r5 = r7.booleanValue()
                goto L78
            L73:
                if (r7 == 0) goto L77
            L75:
                r5 = r3
                goto L78
            L77:
                r5 = r2
            L78:
                if (r5 == 0) goto L7b
            L7a:
                r2 = r3
            L7b:
                java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.hh.p.a(com.kwai.network.a.eh, java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    public static final class q extends a {
        public q(String str, int i7) {
            super(str, i7);
        }

        @Override // com.kwai.network.a.hh.a
        public double a(eh ehVar, double d9, double d10) {
            return d9 % d10;
        }

        @Override // com.kwai.network.a.hh.a
        public int a(eh ehVar, int i7, int i9) {
            return i7 % i9;
        }
    }

    public static final class r extends a {
        public r(String str, int i7) {
            super(str, i7);
        }

        @Override // com.kwai.network.a.hh.a
        public double a(eh ehVar, double d9, double d10) {
            return d9 * d10;
        }

        @Override // com.kwai.network.a.hh.a
        public int a(eh ehVar, int i7, int i9) {
            return i7 * i9;
        }
    }

    public static final class s extends hh {
        public s(String str, int i7, int i9, int i10, int i11) {
            super(str, i7, i9, i10, i11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
        @Override // com.kwai.network.a.hh
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(com.kwai.network.a.eh r3, java.lang.Object r4, java.lang.Object r5) {
            /*
                r2 = this;
                boolean r3 = r4 instanceof java.lang.Integer
                r5 = 1
                if (r3 == 0) goto Le
                java.lang.Number r4 = (java.lang.Number) r4
                int r3 = r4.intValue()
                if (r3 == 0) goto L3b
                goto L39
            Le:
                boolean r3 = r4 instanceof java.lang.Number
                if (r3 == 0) goto L1f
                java.lang.Number r4 = (java.lang.Number) r4
                double r3 = r4.doubleValue()
                r0 = 0
                int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r3 == 0) goto L3b
                goto L39
            L1f:
                boolean r3 = r4 instanceof java.lang.String
                if (r3 == 0) goto L2c
                java.lang.String r4 = (java.lang.String) r4
                int r3 = r4.length()
                if (r3 <= 0) goto L3b
                goto L39
            L2c:
                boolean r3 = r4 instanceof java.lang.Boolean
                if (r3 == 0) goto L37
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r3 = r4.booleanValue()
                goto L3c
            L37:
                if (r4 == 0) goto L3b
            L39:
                r3 = r5
                goto L3c
            L3b:
                r3 = 0
            L3c:
                r3 = r3 ^ r5
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.hh.s.a(com.kwai.network.a.eh, java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    public static final class t extends hh {
        public t(String str, int i7, int i9, int i10, int i11) {
            super(str, i7, i9, i10, i11);
        }

        @Override // com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static final class u extends hh {
        public u(String str, int i7, int i9, int i10, int i11) {
            super(str, i7, i9, i10, i11);
        }

        @Override // com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            if (!(obj instanceof nh)) {
                throw new IllegalArgumentException("setval must be Ref");
            }
            ((nh) obj).b(ehVar, obj2);
            return obj2;
        }
    }

    public static final class v extends a {
        public v(String str, int i7) {
            super(str, i7);
        }

        @Override // com.kwai.network.a.hh.a
        public double a(eh ehVar, double d9, double d10) {
            return d9 - d10;
        }

        @Override // com.kwai.network.a.hh.a
        public int a(eh ehVar, int i7, int i9) {
            return i7 - i9;
        }
    }

    public static final class w extends hh {
        public w(String str, int i7, int i9, int i10, int i11) {
            super(str, i7, i9, i10, i11);
        }

        @Override // com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            return obj;
        }
    }

    public static final class x extends hh {
        public x(String str, int i7, int i9, int i10, int i11) {
            super(str, i7, i9, i10, i11);
        }

        @Override // com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            throw new IllegalStateException("not supposed to call");
        }
    }

    public static final class y {
    }

    public static abstract class z extends hh {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(String op, int i7) {
            super(op, i7, 1, 2, 0);
            Intrinsics.checkNotNullParameter(op, "op");
        }

        public abstract Object a(int i7, boolean z3);

        @Override // com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            int iCompareTo;
            if (!(obj instanceof Integer) || !(obj2 instanceof Integer)) {
                if ((obj instanceof Number) && (obj2 instanceof Number)) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    double dDoubleValue2 = ((Number) obj2).doubleValue();
                    return a(Double.compare(dDoubleValue, dDoubleValue2), Double.isNaN(dDoubleValue) || Double.isNaN(dDoubleValue2));
                }
                if ((obj instanceof String) || (obj2 instanceof String)) {
                    if (obj == null) {
                        iCompareTo = -1;
                    } else {
                        if (obj2 == null) {
                            return a(1, false);
                        }
                        if ((obj instanceof String) && (obj2 instanceof String)) {
                            iCompareTo = ((String) obj).compareTo((String) obj2);
                        }
                    }
                }
                return obj == obj2 ? a(0, false) : a(-2, true);
            }
            iCompareTo = Intrinsics.compare(((Number) obj).intValue(), ((Number) obj2).intValue());
            return a(iCompareTo, false);
        }
    }

    public hh(String op, int i7, int i9, int i10, int i11) {
        Intrinsics.checkNotNullParameter(op, "op");
        this.f22305a = op;
        this.f22306b = i7;
        this.f22307c = i9;
        this.f22308d = i10;
        this.f22309e = i11;
    }

    public abstract Object a(eh ehVar, Object obj, Object obj2);

    /* JADX INFO: renamed from: toString, reason: from getter */
    public String getF22305a() {
        return this.f22305a;
    }
}
