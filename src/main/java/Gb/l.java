package Gb;

import Fb.AbstractC0478b;
import K9.F;
import ba.InterfaceC0999d;
import com.applovin.impl.N;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f3431a = new m();

    public static final h a(Number value, String output) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(output, "output");
        return new h("Unexpected special floating-point value " + value + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m(output, -1)), 1);
    }

    public static final h b(Cb.g keyDescriptor) {
        Intrinsics.checkNotNullParameter(keyDescriptor, "keyDescriptor");
        return new h("Value of type '" + keyDescriptor.h() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + keyDescriptor.getKind() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.", 1);
    }

    public static final h c(int i7, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (i7 >= 0) {
            message = N.j(i7, "Unexpected JSON token at offset ", ": ", message);
        }
        return new h(message, 0);
    }

    public static final h d(int i7, String message, CharSequence input) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(input, "input");
        return c(i7, message + "\nJSON input: " + ((Object) m(input, i7)));
    }

    public static final Map e(Cb.g gVar) {
        String[] strArrNames;
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        int iD = gVar.d();
        ConcurrentHashMap concurrentHashMap = null;
        for (int i7 = 0; i7 < iD; i7++) {
            List listF = gVar.f(i7);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listF) {
                if (obj instanceof Fb.s) {
                    arrayList.add(obj);
                }
            }
            Fb.s sVar = (Fb.s) K9.t.V0(arrayList);
            if (sVar != null && (strArrNames = sVar.names()) != null) {
                for (String str : strArrNames) {
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap(gVar.d());
                    }
                    Intrinsics.checkNotNull(concurrentHashMap);
                    if (concurrentHashMap.containsKey(str)) {
                        StringBuilder sbK = com.mbridge.msdk.video.bt.component.e.k("The suggested name '", str, "' for property ");
                        sbK.append(gVar.e(i7));
                        sbK.append(" is already one of the names for property ");
                        sbK.append(gVar.e(((Number) F.y(concurrentHashMap, str)).intValue()));
                        sbK.append(" in ");
                        sbK.append(gVar);
                        throw new Ab.m(sbK.toString());
                    }
                    concurrentHashMap.put(str, Integer.valueOf(i7));
                }
            }
        }
        if (concurrentHashMap != null) {
            return concurrentHashMap;
        }
        F.x();
        return K9.x.f4883a;
    }

    public static final Cb.g f(Cb.g descriptor, Z5.e module) {
        Intrinsics.checkNotNullParameter(descriptor, "<this>");
        Intrinsics.checkNotNullParameter(module, "module");
        if (!Intrinsics.areEqual(descriptor.getKind(), Cb.l.f1093c)) {
            return descriptor.isInline() ? f(descriptor.g(0), module) : descriptor;
        }
        Intrinsics.checkNotNullParameter(module, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        InterfaceC0999d interfaceC0999dR = P4.f.r(descriptor);
        if (interfaceC0999dR == null) {
            return descriptor;
        }
        module.u(interfaceC0999dR, K9.w.f4882a);
        return descriptor;
    }

    public static final byte g(char c5) {
        if (c5 < '~') {
            return d.f3421b[c5];
        }
        return (byte) 0;
    }

    public static final String h(Cb.g gVar, AbstractC0478b json) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        for (Annotation annotation : gVar.getAnnotations()) {
            if (annotation instanceof Fb.g) {
                return ((Fb.g) annotation).discriminator();
            }
        }
        return json.f3081a.j;
    }

    public static final Object i(Fb.i iVar, Ab.c deserializer) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        if (!(deserializer instanceof Ab.g) || iVar.d().f3081a.f3109i) {
            return deserializer.deserialize(iVar);
        }
        Ab.g gVar = (Ab.g) deserializer;
        String strH = h(gVar.getDescriptor(), iVar.d());
        Fb.j jVarH = iVar.h();
        Cb.g descriptor = gVar.getDescriptor();
        if (!(jVarH instanceof Fb.w)) {
            throw c(-1, "Expected " + Reflection.getOrCreateKotlinClass(Fb.w.class) + " as the serialized body of " + descriptor.h() + ", but had " + Reflection.getOrCreateKotlinClass(jVarH.getClass()));
        }
        Fb.w jsonTree = (Fb.w) jVarH;
        Fb.j jVar = (Fb.j) jsonTree.get(strH);
        String strB = null;
        if (jVar != null) {
            Intrinsics.checkNotNullParameter(jVar, "<this>");
            Fb.z zVar = jVar instanceof Fb.z ? (Fb.z) jVar : null;
            if (zVar == null) {
                Yb.d.U(jVar, "JsonPrimitive");
                throw null;
            }
            strB = zVar.b();
        }
        ((Ab.g) deserializer).a(iVar);
        Intrinsics.checkNotNullParameter(jsonTree, "jsonTree");
        throw d(-1, Z1.a.l("Polymorphic serializer was not found for ", strB == null ? "missing class discriminator ('null')" : com.mbridge.msdk.video.bt.component.e.f('\'', "class discriminator '", strB)), jsonTree.toString());
    }

    public static final void j(AbstractC0478b json, A0.o sb2, Ab.c serializer, Object obj) {
        Intrinsics.checkNotNullParameter(json, "<this>");
        Intrinsics.checkNotNullParameter(sb2, "writer");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        A mode = A.OBJ;
        Fb.o[] modeReuseCache = new Fb.o[A.values().length];
        Intrinsics.checkNotNullParameter(sb2, "output");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(modeReuseCache, "modeReuseCache");
        Intrinsics.checkNotNullParameter(sb2, "sb");
        Intrinsics.checkNotNullParameter(json, "json");
        new w(json.f3081a.f3105e ? new f(sb2, json) : new D2.F(sb2), json, mode, modeReuseCache).v(serializer, obj);
    }

    public static final int k(Cb.g gVar, AbstractC0478b json, String name) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(name, "name");
        int iC = gVar.c(name);
        if (iC != -3 || !json.f3081a.f3110l) {
            return iC;
        }
        Intrinsics.checkNotNullParameter(json, "<this>");
        Integer num = (Integer) ((Map) json.f3083c.y(gVar, new k(0, gVar, l.class, "buildAlternativeNamesMap", "buildAlternativeNamesMap(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/util/Map;", 1, 0))).get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final int l(Cb.g gVar, AbstractC0478b json, String name, String suffix) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        int iK = k(gVar, json, name);
        if (iK != -3) {
            return iK;
        }
        throw new Ab.i(gVar.h() + " does not contain element with name '" + name + '\'' + suffix);
    }

    public static final CharSequence m(CharSequence charSequence, int i7) {
        if (charSequence.length() < 200) {
            return charSequence;
        }
        if (i7 == -1) {
            int length = charSequence.length() - 60;
            if (length <= 0) {
                return charSequence;
            }
            return "....." + charSequence.subSequence(length, charSequence.length()).toString();
        }
        int i9 = i7 - 30;
        int i10 = i7 + 30;
        String str = i9 <= 0 ? "" : ".....";
        String str2 = i10 >= charSequence.length() ? "" : ".....";
        StringBuilder sbB = AbstractC4428f.b(str);
        if (i9 < 0) {
            i9 = 0;
        }
        int length2 = charSequence.length();
        if (i10 > length2) {
            i10 = length2;
        }
        sbB.append(charSequence.subSequence(i9, i10).toString());
        sbB.append(str2);
        return sbB.toString();
    }

    public static final A n(Cb.g desc, AbstractC0478b abstractC0478b) {
        Intrinsics.checkNotNullParameter(abstractC0478b, "<this>");
        Intrinsics.checkNotNullParameter(desc, "desc");
        U8.b kind = desc.getKind();
        if (kind instanceof Cb.d) {
            return A.POLY_OBJ;
        }
        boolean zAreEqual = Intrinsics.areEqual(kind, Cb.m.f1096d);
        A a3 = A.LIST;
        if (!zAreEqual) {
            if (!Intrinsics.areEqual(kind, Cb.m.f1097e)) {
                return A.OBJ;
            }
            Cb.g gVarF = f(desc.g(0), abstractC0478b.f3082b);
            U8.b kind2 = gVarF.getKind();
            if ((kind2 instanceof Cb.f) || Intrinsics.areEqual(kind2, Cb.l.f1094d)) {
                return A.MAP;
            }
            if (!abstractC0478b.f3081a.f3104d) {
                throw b(gVarF);
            }
        }
        return a3;
    }

    public static final void o(y yVar, Number result) {
        Intrinsics.checkNotNullParameter(yVar, "<this>");
        Intrinsics.checkNotNullParameter(result, "result");
        y.s(yVar, "Unexpected special floating-point value " + result + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
        throw null;
    }

    public static final String p(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m(str2, -1));
    }
}
