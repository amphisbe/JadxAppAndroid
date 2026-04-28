package com.hjq.gson.factory.constructor;

import c7.AbstractC1079d;
import c7.m;
import c7.p;
import com.google.gson.A;
import com.google.gson.o;
import com.google.gson.q;
import com.google.gson.z;
import e7.c;
import f7.C3471a;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;

/* JADX INFO: loaded from: classes3.dex */
public final class MainConstructor {
    private final Map<Type, q> mInstanceCreators;
    private final List<A> mReflectionFilters;
    private final boolean mUseJdkUnsafe;

    public MainConstructor(Map<Type, q> map, boolean z3, List<A> list) {
        this.mInstanceCreators = map;
        this.mUseJdkUnsafe = z3;
        this.mReflectionFilters = list;
    }

    public static String checkInstantiable(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    private static <T> m newDefaultConstructor(MainConstructor mainConstructor, o oVar, Class<? super T> cls, z zVar) {
        String strG;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(null);
            z zVar2 = z.f20692a;
            if (zVar == zVar2 || (p.f12213a.a(null, declaredConstructor) && (zVar != z.f20693b || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return (zVar != zVar2 || (strG = c.g(declaredConstructor)) == null) ? new ReflectCreatorConstructor(mainConstructor, oVar, cls, declaredConstructor) : new ExceptionConstructor(strG);
            }
            return new ExceptionConstructor("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private static <T> m newDefaultImplementationConstructor(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? SortedSetConstructor.getInstance() : Set.class.isAssignableFrom(cls) ? SetConstructor.getInstance() : Queue.class.isAssignableFrom(cls) ? QueueConstructor.getInstance() : ListConstructor.getInstance();
        }
        if (Map.class.isAssignableFrom(cls)) {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? ConcurrentSkipListMapConstructor.getInstance() : ConcurrentMap.class.isAssignableFrom(cls) ? ConcurrentMapConstructor.getInstance() : SortedMap.class.isAssignableFrom(cls) ? SortedMapConstructor.getInstance() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(new C3471a(((ParameterizedType) type).getActualTypeArguments()[0]).f31913a)) ? LinkedTreeMapConstructor.getInstance() : LinkedHashMapConstructor.getInstance();
        }
        return null;
    }

    private static <T> m newSpecialCollectionConstructor(Type type, Class<? super T> cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new EnumSetConstructor(type);
        }
        if (cls == EnumMap.class) {
            return new EnumMapConstructor(type);
        }
        return null;
    }

    private <T> m newUnsafeAllocator(o oVar, Class<? super T> cls) {
        if (this.mUseJdkUnsafe) {
            return new ReflectSafeCreatorConstructor(this, oVar, cls);
        }
        return new ExceptionConstructor("Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
    }

    public <T> m get(o oVar, C3471a<T> c3471a) {
        Type type = c3471a.f31914b;
        if (this.mInstanceCreators.get(type) != null) {
            throw new ClassCastException();
        }
        Map<Type, q> map = this.mInstanceCreators;
        Class<? super T> cls = c3471a.f31913a;
        if (map.get(cls) != null) {
            throw new ClassCastException();
        }
        m mVarNewSpecialCollectionConstructor = newSpecialCollectionConstructor(type, cls);
        if (mVarNewSpecialCollectionConstructor != null) {
            return mVarNewSpecialCollectionConstructor;
        }
        AbstractC1079d.f(this.mReflectionFilters);
        m mVarNewDefaultConstructor = newDefaultConstructor(this, oVar, cls, z.f20692a);
        if (mVarNewDefaultConstructor != null) {
            return mVarNewDefaultConstructor;
        }
        m mVarNewDefaultImplementationConstructor = newDefaultImplementationConstructor(type, cls);
        if (mVarNewDefaultImplementationConstructor != null) {
            return mVarNewDefaultImplementationConstructor;
        }
        String strCheckInstantiable = checkInstantiable(cls);
        return strCheckInstantiable != null ? new ExceptionConstructor(strCheckInstantiable) : newUnsafeAllocator(oVar, cls);
    }

    public String toString() {
        return this.mInstanceCreators.toString();
    }
}
