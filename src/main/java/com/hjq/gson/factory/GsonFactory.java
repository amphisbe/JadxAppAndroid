package com.hjq.gson.factory;

import com.google.gson.A;
import com.google.gson.EnumC3030h;
import com.google.gson.G;
import com.google.gson.I;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.Y;
import com.google.gson.o;
import com.google.gson.p;
import com.google.gson.q;
import com.hjq.gson.factory.constructor.MainConstructor;
import com.hjq.gson.factory.data.BigDecimalTypeAdapter;
import com.hjq.gson.factory.data.BooleanTypeAdapter;
import com.hjq.gson.factory.data.DoubleTypeAdapter;
import com.hjq.gson.factory.data.FloatTypeAdapter;
import com.hjq.gson.factory.data.IntegerTypeAdapter;
import com.hjq.gson.factory.data.JSONArrayTypeAdapter;
import com.hjq.gson.factory.data.JSONObjectTypeAdapter;
import com.hjq.gson.factory.data.LongTypeAdapter;
import com.hjq.gson.factory.data.StringTypeAdapter;
import com.hjq.gson.factory.element.CollectionTypeAdapterFactory;
import com.hjq.gson.factory.element.MapTypeAdapterFactory;
import com.hjq.gson.factory.element.ReflectiveTypeAdapterFactory;
import com.hjq.gson.factory.other.AutoToNumberStrategy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class GsonFactory {
    private static volatile o sGson;
    private static ParseExceptionCallback sParseExceptionCallback;
    private static final HashMap<Type, q> INSTANCE_CREATORS = new HashMap<>(0);
    private static final List<I> TYPE_ADAPTER_FACTORIES = new ArrayList();
    private static final List<A> REFLECTION_ACCESS_FILTERS = new ArrayList();
    private static G sObjectToNumberStrategy = new AutoToNumberStrategy();

    private GsonFactory() {
    }

    public static void addReflectionAccessFilter(A a3) {
        if (a3 == null) {
            return;
        }
        REFLECTION_ACCESS_FILTERS.add(0, a3);
    }

    public static ParseExceptionCallback getParseExceptionCallback() {
        return sParseExceptionCallback;
    }

    public static o getSingletonGson() {
        if (sGson == null) {
            synchronized (GsonFactory.class) {
                try {
                    if (sGson == null) {
                        sGson = newGsonBuilder().a();
                    }
                } finally {
                }
            }
        }
        return sGson;
    }

    public static p newGsonBuilder() {
        p pVar = new p();
        MainConstructor mainConstructor = new MainConstructor(INSTANCE_CREATORS, true, REFLECTION_ACCESS_FILTERS);
        G g10 = sObjectToNumberStrategy;
        if (g10 != null) {
            pVar.f20685m = g10;
        }
        I iB = Y.b(String.class, new StringTypeAdapter());
        ArrayList arrayList = pVar.f20679e;
        arrayList.add(iB);
        arrayList.add(Y.c(Boolean.TYPE, Boolean.class, new BooleanTypeAdapter()));
        arrayList.add(Y.c(Integer.TYPE, Integer.class, new IntegerTypeAdapter()));
        arrayList.add(Y.c(Long.TYPE, Long.class, new LongTypeAdapter()));
        arrayList.add(Y.c(Float.TYPE, Float.class, new FloatTypeAdapter()));
        arrayList.add(Y.c(Double.TYPE, Double.class, new DoubleTypeAdapter()));
        arrayList.add(Y.b(BigDecimal.class, new BigDecimalTypeAdapter()));
        arrayList.add(new CollectionTypeAdapterFactory(mainConstructor));
        arrayList.add(new ReflectiveTypeAdapterFactory(mainConstructor, EnumC3030h.f20514a, Excluder.f20516c));
        arrayList.add(new MapTypeAdapterFactory(mainConstructor, false));
        arrayList.add(Y.b(JSONObject.class, new JSONObjectTypeAdapter()));
        arrayList.add(Y.b(JSONArray.class, new JSONArrayTypeAdapter()));
        for (I i7 : TYPE_ADAPTER_FACTORIES) {
            Objects.requireNonNull(i7);
            arrayList.add(i7);
        }
        return pVar;
    }

    public static void registerInstanceCreator(Type type, q qVar) {
        INSTANCE_CREATORS.put(type, qVar);
    }

    public static void registerTypeAdapterFactory(I i7) {
        TYPE_ADAPTER_FACTORIES.add(i7);
    }

    public static void setObjectToNumberStrategy(G g10) {
        sObjectToNumberStrategy = g10;
    }

    public static void setParseExceptionCallback(ParseExceptionCallback parseExceptionCallback) {
        sParseExceptionCallback = parseExceptionCallback;
    }

    public static void setSingletonGson(o oVar) {
        sGson = oVar;
    }
}
