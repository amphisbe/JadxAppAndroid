package com.kwai.network.a;

import com.applovin.sdk.AppLovinMediationProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0001\u0014B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0016\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000b0\u0010\"\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/kwai/network/library/neo/Function;", "Lcom/kwai/network/library/neo/Operator;", "", "name", "", "argc", "flags", "<init>", "(Ljava/lang/String;II)V", "Lcom/kwai/network/library/neo/Context;", "ctx", "", "a", "b", "eval", "(Lcom/kwai/network/library/neo/Context;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "args", "eval2", "(Lcom/kwai/network/library/neo/Context;[Ljava/lang/Object;)Ljava/lang/Object;", "Companion", "neoDsl_release"}, k = 1, mv = {1, 4, 1})
public abstract class gh extends hh {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static Y9.e f22205e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final b0 f22206f0 = new b0();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final gh f22179D = new h(AppLovinMediationProvider.MAX, 2);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final gh f22180E = new i("min", 2);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final gh f22181F = new j("round", 1);

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final gh f22182G = new e("ceil", 1);
    public static final gh H = new f("floor", 1);

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final gh f22183I = new d("abs", 1);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final gh f22184J = new g("isNan", 1);

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final gh f22185K = new n("contains", 2);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final gh f22186L = new r("startsWith", 2);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final gh f22187M = new o("endsWith", 2);

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final gh f22188N = new t("toUpperCase", 1);

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final gh f22189O = new s("toLowerCase", 1);

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final gh f22190P = new q("split", 2);

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final gh f22191Q = new p("replace", 3);

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final gh f22192R = new a0("while", 2);

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final gh f22193S = new y("toString", 1);

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final gh f22194T = new x("toInt", 1);

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final gh f22195U = new w("toDouble", 1);

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final gh f22196V = new v("toBool", 1);

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final gh f22197W = new u("time", 0);

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final gh f22198X = new l("print", 1);

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final gh f22199Y = new b("eval", 1);

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final gh f22200Z = new c("eval2", 2);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final gh f22201a0 = new k("if", 3);

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final gh f22202b0 = new a("coalesce", 2);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final gh f22203c0 = new z("compareVersion", 2);

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final gh f22204d0 = new m("random", 1);

    public static final class a extends gh {
        public a(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            return obj != null ? obj : obj2;
        }
    }

    public static final class a0 extends gh {
        public a0(String str, int i7) {
            super(str, i7, 0, 4);
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(com.kwai.network.a.eh r6, java.lang.Object r7, java.lang.Object r8) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.kwai.network.a.dh
                if (r0 == 0) goto L5a
                boolean r0 = r8 instanceof com.kwai.network.a.dh
                if (r0 == 0) goto L5a
                r0 = 0
            L9:
                r1 = r7
                com.kwai.network.a.dh r1 = (com.kwai.network.a.dh) r1
                java.lang.String r2 = "while()"
                java.lang.Object r1 = r1.a(r6, r2)
                boolean r2 = r1 instanceof java.lang.Integer
                if (r2 == 0) goto L1f
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                if (r1 == 0) goto L4c
                goto L4a
            L1f:
                boolean r2 = r1 instanceof java.lang.Number
                if (r2 == 0) goto L30
                java.lang.Number r1 = (java.lang.Number) r1
                double r1 = r1.doubleValue()
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 == 0) goto L4c
                goto L4a
            L30:
                boolean r2 = r1 instanceof java.lang.String
                if (r2 == 0) goto L3d
                java.lang.String r1 = (java.lang.String) r1
                int r1 = r1.length()
                if (r1 <= 0) goto L4c
                goto L4a
            L3d:
                boolean r2 = r1 instanceof java.lang.Boolean
                if (r2 == 0) goto L48
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                goto L4d
            L48:
                if (r1 == 0) goto L4c
            L4a:
                r1 = 1
                goto L4d
            L4c:
                r1 = 0
            L4d:
                if (r1 == 0) goto L59
                r0 = r8
                com.kwai.network.a.dh r0 = (com.kwai.network.a.dh) r0
                java.lang.String r1 = "while{}"
                java.lang.Object r0 = r0.a(r6, r1)
                goto L9
            L59:
                return r0
            L5a:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.String r7 = "while() arg must be a block"
                r6.<init>(r7)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.gh.a0.a(com.kwai.network.a.eh, java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    public static final class b extends gh {
        public b(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            if (obj instanceof fh) {
                return ((fh) obj).a(ehVar, "eval");
            }
            throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "eval() must be block: "));
        }
    }

    public static final class b0 {
    }

    public static final class c extends gh {
        public c(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            if (!(obj instanceof fh)) {
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "eval2() must be block: "));
            }
            eh ehVar2 = new eh();
            Intrinsics.checkNotNull(ehVar);
            ehVar2.f22022a = ehVar.f22022a;
            HashMap<String, Object> map = ehVar.f22023b;
            if (map != null) {
                ehVar2.f22023b = map;
            }
            ehVar2.f22022a = obj2;
            return ((fh) obj).a(ehVar2, "eval2");
        }
    }

    public static final class d extends gh {
        public d(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            if (obj instanceof Integer) {
                return Integer.valueOf(Math.abs(((Number) obj).intValue()));
            }
            if (obj instanceof Number) {
                return Double.valueOf(Math.abs(((Number) obj).doubleValue()));
            }
            throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "abs "));
        }
    }

    public static final class e extends gh {
        public e(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            if (obj instanceof Integer) {
                return obj;
            }
            if (!(obj instanceof Number)) {
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "ceil "));
            }
            double dCeil = Math.ceil(((Number) obj).doubleValue());
            return (dCeil > ((double) Integer.MAX_VALUE) || dCeil < ((double) Integer.MIN_VALUE)) ? Double.valueOf(dCeil) : Integer.valueOf((int) dCeil);
        }
    }

    public static final class f extends gh {
        public f(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            if (obj instanceof Integer) {
                return obj;
            }
            if (!(obj instanceof Number)) {
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "floor "));
            }
            double dFloor = Math.floor(((Number) obj).doubleValue());
            return (dFloor > ((double) Integer.MAX_VALUE) || dFloor < ((double) Integer.MIN_VALUE)) ? Double.valueOf(dFloor) : Integer.valueOf((int) dFloor);
        }
    }

    public static final class g extends gh {
        public g(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            int i7 = 0;
            if (obj instanceof Integer) {
                return 0;
            }
            if ((obj instanceof Number) && Double.isNaN(((Number) obj).doubleValue())) {
                i7 = 1;
            }
            return Integer.valueOf(i7);
        }
    }

    public static final class h extends gh {
        public h(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            if ((obj instanceof Integer) && (obj2 instanceof Integer)) {
                return Integer.valueOf(Math.max(((Number) obj).intValue(), ((Number) obj2).intValue()));
            }
            if ((obj instanceof Number) || (obj2 instanceof Number)) {
                return obj == null ? obj2 : obj2 == null ? obj : Double.valueOf(Math.max(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
            }
            throw new IllegalArgumentException("max " + obj + ',' + obj2);
        }
    }

    public static final class i extends gh {
        public i(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            if ((obj instanceof Integer) && (obj2 instanceof Integer)) {
                return Integer.valueOf(Math.min(((Number) obj).intValue(), ((Number) obj2).intValue()));
            }
            if ((obj instanceof Number) || (obj2 instanceof Number)) {
                return obj == null ? obj2 : obj2 == null ? obj : Double.valueOf(Math.min(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
            }
            throw new IllegalArgumentException("min " + obj + ',' + obj2);
        }
    }

    public static final class j extends gh {
        public j(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            if (obj instanceof Integer) {
                return obj;
            }
            if (!(obj instanceof Number)) {
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "round "));
            }
            double dRint = Math.rint(((Number) obj).doubleValue());
            return (dRint > ((double) Integer.MAX_VALUE) || dRint < ((double) Integer.MIN_VALUE)) ? Double.valueOf(dRint) : Integer.valueOf((int) dRint);
        }
    }

    public static final class k extends gh {
        public k(String str, int i7) {
            super(str, i7, 0, 4);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
        @Override // com.kwai.network.a.gh
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(com.kwai.network.a.eh r7, java.lang.Object... r8) {
            /*
                r6 = this;
                java.lang.String r0 = "args"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                r0 = 0
                r1 = r8[r0]
                boolean r2 = r1 instanceof java.lang.Integer
                r3 = 1
                if (r2 == 0) goto L16
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                if (r1 == 0) goto L42
                goto L41
            L16:
                boolean r2 = r1 instanceof java.lang.Number
                if (r2 == 0) goto L27
                java.lang.Number r1 = (java.lang.Number) r1
                double r1 = r1.doubleValue()
                r4 = 0
                int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r1 == 0) goto L42
                goto L41
            L27:
                boolean r2 = r1 instanceof java.lang.String
                if (r2 == 0) goto L34
                java.lang.String r1 = (java.lang.String) r1
                int r1 = r1.length()
                if (r1 <= 0) goto L42
                goto L41
            L34:
                boolean r2 = r1 instanceof java.lang.Boolean
                if (r2 == 0) goto L3f
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r0 = r1.booleanValue()
                goto L42
            L3f:
                if (r1 == 0) goto L42
            L41:
                r0 = r3
            L42:
                java.lang.String r1 = "null cannot be cast to non-null type com.kwai.network.library.neo.Evalable"
                if (r0 == 0) goto L5d
                r8 = r8[r3]
                boolean r0 = r8 instanceof com.kwai.network.a.fh
                if (r0 == 0) goto L71
                if (r8 == 0) goto L57
                com.kwai.network.a.fh r8 = (com.kwai.network.a.fh) r8
                java.lang.String r0 = "if"
            L52:
                java.lang.Object r8 = r8.a(r7, r0)
                goto L71
            L57:
                java.lang.NullPointerException r7 = new java.lang.NullPointerException
                r7.<init>(r1)
                throw r7
            L5d:
                r0 = 2
                r8 = r8[r0]
                boolean r0 = r8 instanceof com.kwai.network.a.fh
                if (r0 == 0) goto L71
                if (r8 == 0) goto L6b
                com.kwai.network.a.fh r8 = (com.kwai.network.a.fh) r8
                java.lang.String r0 = "if.else"
                goto L52
            L6b:
                java.lang.NullPointerException r7 = new java.lang.NullPointerException
                r7.<init>(r1)
                throw r7
            L71:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.gh.k.a(com.kwai.network.a.eh, java.lang.Object[]):java.lang.Object");
        }
    }

    public static final class l extends gh {
        public l(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            return 1;
        }
    }

    public static final class m extends gh {
        public m(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            int iIntValue = ((Integer) obj).intValue();
            if (gh.f22205e0 == null) {
                gh.f22205e0 = T8.a.a(System.currentTimeMillis());
            }
            Y9.e eVar = gh.f22205e0;
            Intrinsics.checkNotNull(eVar);
            return Integer.valueOf(eVar.c(iIntValue));
        }
    }

    public static final class n extends gh {
        public n(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            int i7 = 0;
            if (obj2 instanceof String) {
                if (obj instanceof String) {
                    if (mb.u.F((CharSequence) obj, (String) obj2, false)) {
                        i7 = 1;
                    }
                } else if (obj != null) {
                    throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "contains() must be string: "));
                }
            } else if (obj2 != null) {
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj2, "contains() must be string: "));
            }
            return Integer.valueOf(i7);
        }
    }

    public static final class o extends gh {
        public o(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            int i7 = 0;
            if (obj2 instanceof String) {
                if (obj instanceof String) {
                    if (mb.u.H((String) obj, (String) obj2, false)) {
                        i7 = 1;
                    }
                } else if (obj != null) {
                    throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "endsWith() must be string: "));
                }
            } else if (obj2 != null) {
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj2, "endsWith() must be string: "));
            }
            return Integer.valueOf(i7);
        }
    }

    public static final class p extends gh {
        public p(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh
        public Object a(eh ehVar, Object... args) {
            Intrinsics.checkNotNullParameter(args, "args");
            Object obj = args[0];
            if (obj == null) {
                return null;
            }
            if (obj instanceof String) {
                Object obj2 = args[1];
                if (obj2 instanceof String) {
                    Object obj3 = args[2];
                    if (obj3 instanceof String) {
                        String str = (String) obj;
                        if (obj2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                        String str2 = (String) obj2;
                        if (obj3 != null) {
                            return mb.u.a0(str, str2, (String) obj3);
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    }
                }
            }
            throw new IllegalArgumentException("replace() must be string: " + args[0] + ", " + args[1] + ", " + args[2]);
        }
    }

    public static final class q extends gh {
        public q(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            List listX;
            Collection collectionZ0;
            if (!(obj2 instanceof String)) {
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj2, "split() must be string: "));
            }
            if (!(obj instanceof String)) {
                if (obj == null) {
                    return null;
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "split() must be string: "));
            }
            CharSequence input = (CharSequence) obj;
            String str = (String) obj2;
            Pattern patternM = com.mbridge.msdk.video.bt.component.e.m(str, "pattern", str, "compile(...)", "nativePattern");
            Intrinsics.checkNotNullParameter(input, "input");
            mb.u.b0(0);
            Matcher matcher = patternM.matcher(input);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int iEnd = 0;
                do {
                    arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
                    iEnd = matcher.end();
                } while (matcher.find());
                arrayList.add(input.subSequence(iEnd, input.length()).toString());
                listX = arrayList;
            } else {
                listX = Yb.l.X(input.toString());
            }
            if (listX.isEmpty()) {
                collectionZ0 = K9.w.f4882a;
            } else {
                ListIterator listIterator = listX.listIterator(listX.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        collectionZ0 = K9.t.Z0(listX, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                collectionZ0 = K9.w.f4882a;
            }
            Object[] array = collectionZ0.toArray(new String[0]);
            if (array != null) {
                return (String[]) array;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
    }

    public static final class r extends gh {
        public r(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            int i7 = 0;
            if (obj2 instanceof String) {
                if (obj instanceof String) {
                    if (mb.u.g0((String) obj, (String) obj2, false)) {
                        i7 = 1;
                    }
                } else if (obj != null) {
                    throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "startsWith() must be string: "));
                }
            } else if (obj2 != null) {
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj2, "startsWith() must be string: "));
            }
            return Integer.valueOf(i7);
        }
    }

    public static final class s extends gh {
        public s(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            if (obj instanceof String) {
                String lowerCase = ((String) obj).toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                return lowerCase;
            }
            if (obj == null) {
                return null;
            }
            throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj2, "toLowerCase() must be string: "));
        }
    }

    public static final class t extends gh {
        public t(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            if (obj instanceof String) {
                String upperCase = ((String) obj).toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase()");
                return upperCase;
            }
            if (obj == null) {
                return null;
            }
            throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj2, "toUpperCase() must be string: "));
        }
    }

    public static final class u extends gh {
        public u(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            return Double.valueOf(System.currentTimeMillis() / 1000.0d);
        }
    }

    public static final class v extends gh {
        public v(String str, int i7) {
            super(str, i7, 0, 4);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0038  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object a(com.kwai.network.a.eh r3, java.lang.Object r4, java.lang.Object r5) {
            /*
                r2 = this;
                boolean r3 = r4 instanceof java.lang.Integer
                if (r3 == 0) goto Ld
                java.lang.Number r4 = (java.lang.Number) r4
                int r3 = r4.intValue()
                if (r3 == 0) goto L3a
                goto L38
            Ld:
                boolean r3 = r4 instanceof java.lang.Number
                if (r3 == 0) goto L1e
                java.lang.Number r4 = (java.lang.Number) r4
                double r3 = r4.doubleValue()
                r0 = 0
                int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r3 == 0) goto L3a
                goto L38
            L1e:
                boolean r3 = r4 instanceof java.lang.String
                if (r3 == 0) goto L2b
                java.lang.String r4 = (java.lang.String) r4
                int r3 = r4.length()
                if (r3 <= 0) goto L3a
                goto L38
            L2b:
                boolean r3 = r4 instanceof java.lang.Boolean
                if (r3 == 0) goto L36
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r3 = r4.booleanValue()
                goto L3b
            L36:
                if (r4 == 0) goto L3a
            L38:
                r3 = 1
                goto L3b
            L3a:
                r3 = 0
            L3b:
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.gh.v.a(com.kwai.network.a.eh, java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    public static final class w extends gh {
        public w(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            if (obj == null) {
                return 0;
            }
            if (obj instanceof Number) {
                return Double.valueOf(((Number) obj).doubleValue());
            }
            if (obj instanceof Boolean) {
                return Double.valueOf(((Boolean) obj).booleanValue() ? 1.0d : 0.0d);
            }
            return Double.valueOf(Double.parseDouble(obj.toString()));
        }
    }

    public static final class x extends gh {
        public x(String str, int i7) {
            super(str, i7, 0, 4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v9 */
        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            return Integer.valueOf((int) (obj == null ? 0 : obj instanceof Number ? ((Number) obj).intValue() : obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Integer.parseInt(obj.toString())));
        }
    }

    public static final class y extends gh {
        public y(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            String string;
            return (obj == null || (string = obj.toString()) == null) ? "" : string;
        }
    }

    public static final class z extends gh {
        public z(String str, int i7) {
            super(str, i7, 0, 4);
        }

        @Override // com.kwai.network.a.gh, com.kwai.network.a.hh
        public Object a(eh ehVar, Object obj, Object obj2) {
            int iA;
            if (obj == null) {
                iA = obj2 == null ? 0 : -1;
            } else if (obj2 == null) {
                iA = 1;
            } else {
                if (!(obj instanceof String) || !(obj2 instanceof String)) {
                    throw new IllegalArgumentException("compareVersion " + obj + ',' + obj2 + " is not supported");
                }
                iA = rh.f23195a.a((String) obj, (String) obj2);
            }
            return Integer.valueOf(iA);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh(String name, int i7, int i9) {
        super(name, 0, 0, i7, i9 | 1);
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // com.kwai.network.a.hh
    public Object a(eh ehVar, Object obj, Object obj2) {
        return a(ehVar, obj, obj2);
    }

    public /* synthetic */ gh(String str, int i7, int i9, int i10) {
        this(str, i7, (i10 & 4) != 0 ? 0 : i9);
    }

    public Object a(eh ehVar, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        throw new IllegalStateException("argc>2 not implemented");
    }
}
