package ja;

import K9.K;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ja.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3731s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashSet f33504a = K.F(Ba.g.g("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashSet f33505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashSet f33506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashSet f33507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final LinkedHashSet f33508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final LinkedHashSet f33509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LinkedHashSet f33510g;

    static {
        List<Qa.c> listF0 = K9.p.f0(Qa.c.BOOLEAN, Qa.c.CHAR);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Qa.c cVar : listF0) {
            Ia.c cVar2 = cVar.f6772d;
            if (cVar2 == null) {
                Qa.c.a(15);
                throw null;
            }
            String strB = cVar2.f().b();
            Intrinsics.checkNotNullExpressionValue(strB, "asString(...)");
            K9.r.o0(Ba.g.f(strB, cVar.f6770b + "Value()" + cVar.c()), linkedHashSet);
        }
        f33505b = K.E(K.E(K.E(K.E(K.E(K.E(linkedHashSet, Ba.g.g("List", "sort(Ljava/util/Comparator;)V", "reversed()Ljava/util/List;")), Ba.g.f("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), Ba.g.f("Double", "isInfinite()Z", "isNaN()Z")), Ba.g.f("Float", "isInfinite()Z", "isNaN()Z")), Ba.g.f("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), Ba.g.f("CharSequence", "isEmpty()Z"));
        f33506c = Ba.g.g("List", "getFirst()Ljava/lang/Object;", "getLast()Ljava/lang/Object;");
        f33507d = K.E(K.E(K.E(K.E(K.E(K.E(Ba.g.f("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), Ba.g.g("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), Ba.g.f("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), Ba.g.f("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), Ba.g.g("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), Ba.g.g("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), Ba.g.g("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
        f33508e = K.E(K.E(Ba.g.g("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), Ba.g.g("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V", "addFirst(Ljava/lang/Object;)V", "addLast(Ljava/lang/Object;)V", "removeFirst()Ljava/lang/Object;", "removeLast()Ljava/lang/Object;")), Ba.g.g("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
        Qa.c cVar3 = Qa.c.BOOLEAN;
        Qa.c cVar4 = Qa.c.BYTE;
        List listF02 = K9.p.f0(cVar3, cVar4, Qa.c.DOUBLE, Qa.c.FLOAT, cVar4, Qa.c.INT, Qa.c.LONG, Qa.c.SHORT);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = listF02.iterator();
        while (it.hasNext()) {
            Ia.c cVar5 = ((Qa.c) it.next()).f6772d;
            if (cVar5 == null) {
                Qa.c.a(15);
                throw null;
            }
            String strB2 = cVar5.f().b();
            Intrinsics.checkNotNullExpressionValue(strB2, "asString(...)");
            String[] strArrB = Ba.g.b("Ljava/lang/String;");
            K9.r.o0(Ba.g.f(strB2, (String[]) Arrays.copyOf(strArrB, strArrB.length)), linkedHashSet2);
        }
        String[] strArrB2 = Ba.g.b("D");
        LinkedHashSet linkedHashSetE = K.E(linkedHashSet2, Ba.g.f("Float", (String[]) Arrays.copyOf(strArrB2, strArrB2.length)));
        String[] strArrB3 = Ba.g.b("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
        f33509f = K.E(linkedHashSetE, Ba.g.f("String", (String[]) Arrays.copyOf(strArrB3, strArrB3.length)));
        String[] strArrB4 = Ba.g.b("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
        f33510g = Ba.g.f("Throwable", (String[]) Arrays.copyOf(strArrB4, strArrB4.length));
    }

    public static boolean a(Ia.e arrayFqName) {
        Intrinsics.checkNotNullParameter(arrayFqName, "fqName");
        if (!Intrinsics.areEqual(arrayFqName, ha.o.f32897g)) {
            Intrinsics.checkNotNullParameter(arrayFqName, "arrayFqName");
            if (ha.o.f32894d0.get(arrayFqName) == null) {
                return false;
            }
        }
        return true;
    }
}
