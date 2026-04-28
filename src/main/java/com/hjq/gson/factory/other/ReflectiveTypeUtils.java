package com.hjq.gson.factory.other;

import b7.InterfaceC0980a;
import b7.InterfaceC0981b;
import com.google.gson.H;
import com.google.gson.I;
import com.google.gson.InterfaceC3031i;
import com.google.gson.o;
import com.hjq.gson.factory.constructor.MainConstructor;
import com.hjq.gson.factory.element.CollectionTypeAdapter;
import com.hjq.gson.factory.element.MapTypeAdapter;
import com.hjq.gson.factory.element.ReflectiveTypeAdapter;
import com.hjq.gson.factory.element.TypeAdapterRuntimeTypeWrapper;
import f7.C3471a;
import g7.C3517a;
import g7.C3519c;
import java.io.IOException;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes3.dex */
public class ReflectiveTypeUtils {
    private static final ArrayList<Class<?>> TYPE_TOKENS;

    static {
        ArrayList<Class<?>> arrayList = new ArrayList<>();
        TYPE_TOKENS = arrayList;
        arrayList.add(String.class);
        arrayList.add(Integer.class);
        arrayList.add(Boolean.class);
        arrayList.add(Byte.class);
        arrayList.add(Short.class);
        arrayList.add(Long.class);
        arrayList.add(Double.class);
        arrayList.add(Float.class);
        arrayList.add(Number.class);
        arrayList.add(AtomicInteger.class);
        arrayList.add(AtomicBoolean.class);
        arrayList.add(AtomicLong.class);
        arrayList.add(AtomicLongArray.class);
        arrayList.add(AtomicIntegerArray.class);
        arrayList.add(Character.class);
        arrayList.add(StringBuilder.class);
        arrayList.add(StringBuffer.class);
        arrayList.add(BigDecimal.class);
        arrayList.add(BigInteger.class);
        arrayList.add(URL.class);
        arrayList.add(URI.class);
        arrayList.add(UUID.class);
        arrayList.add(Currency.class);
        arrayList.add(Locale.class);
        arrayList.add(InetAddress.class);
        arrayList.add(BitSet.class);
        arrayList.add(Date.class);
        arrayList.add(GregorianCalendar.class);
        arrayList.add(Calendar.class);
        arrayList.add(Time.class);
        arrayList.add(java.sql.Date.class);
        arrayList.add(Timestamp.class);
        arrayList.add(Class.class);
    }

    public static boolean containsClass(Class<?> cls) {
        return TYPE_TOKENS.contains(cls);
    }

    public static ReflectiveFieldBound createBoundField(o oVar, MainConstructor mainConstructor, Field field, String str, C3471a<?> c3471a, boolean z3, boolean z7) {
        return new ReflectiveFieldBound(str, z3, z7, oVar, mainConstructor, field, c3471a, str) { // from class: com.hjq.gson.factory.other.ReflectiveTypeUtils.1
            final H typeAdapter;
            final /* synthetic */ Field val$field;
            final /* synthetic */ String val$fieldName;
            final /* synthetic */ C3471a val$fieldType;
            final /* synthetic */ o val$gson;
            final /* synthetic */ MainConstructor val$mainConstructor;

            {
                this.val$gson = oVar;
                this.val$mainConstructor = mainConstructor;
                this.val$field = field;
                this.val$fieldType = c3471a;
                this.val$fieldName = str;
                this.typeAdapter = ReflectiveTypeUtils.getFieldAdapter(oVar, mainConstructor, field, c3471a, str);
            }

            @Override // com.hjq.gson.factory.other.ReflectiveFieldBound
            public void read(C3517a c3517a, Object obj) throws IllegalAccessException, IOException {
                Object obj2 = this.typeAdapter.read(c3517a);
                if (obj2 == null) {
                    return;
                }
                this.val$field.set(obj, obj2);
            }

            @Override // com.hjq.gson.factory.other.ReflectiveFieldBound
            public void write(C3519c c3519c, Object obj) throws IllegalAccessException, IOException {
                new TypeAdapterRuntimeTypeWrapper(this.val$gson, this.typeAdapter, this.val$fieldType.f31914b).write(c3519c, this.val$field.get(obj));
            }

            @Override // com.hjq.gson.factory.other.ReflectiveFieldBound
            public boolean writeField(Object obj) throws IllegalAccessException, IOException {
                return isSerialized() && this.val$field.get(obj) != obj;
            }
        };
    }

    public static H getFieldAdapter(o oVar, MainConstructor mainConstructor, Field field, C3471a<?> c3471a, String str) {
        InterfaceC0980a interfaceC0980a = (InterfaceC0980a) field.getAnnotation(InterfaceC0980a.class);
        H typeAdapter = interfaceC0980a != null ? getTypeAdapter(mainConstructor, oVar, c3471a, interfaceC0980a) : null;
        if (typeAdapter == null) {
            typeAdapter = oVar.d(c3471a);
        }
        if (typeAdapter instanceof CollectionTypeAdapter) {
            ((CollectionTypeAdapter) typeAdapter).setReflectiveType(new C3471a<>(field.getDeclaringClass()), str);
        }
        if (typeAdapter instanceof ReflectiveTypeAdapter) {
            ((ReflectiveTypeAdapter) typeAdapter).setReflectiveType(new C3471a<>(field.getDeclaringClass()), str);
        }
        if (typeAdapter instanceof MapTypeAdapter) {
            ((MapTypeAdapter) typeAdapter).setReflectiveType(new C3471a<>(field.getDeclaringClass()), str);
        }
        return typeAdapter;
    }

    public static List<String> getFieldNames(InterfaceC3031i interfaceC3031i, Field field) {
        InterfaceC0981b interfaceC0981b = (InterfaceC0981b) field.getAnnotation(InterfaceC0981b.class);
        if (interfaceC0981b == null) {
            return Collections.singletonList(interfaceC3031i.a(field));
        }
        String strValue = interfaceC0981b.value();
        String[] strArrAlternate = interfaceC0981b.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        Collections.addAll(arrayList, strArrAlternate);
        return arrayList;
    }

    public static H getTypeAdapter(MainConstructor mainConstructor, o oVar, C3471a<?> c3471a, InterfaceC0980a interfaceC0980a) {
        H hCreate;
        Class clsValue = interfaceC0980a.value();
        if (H.class.isAssignableFrom(clsValue)) {
            hCreate = (H) mainConstructor.get(oVar, new C3471a(clsValue)).construct();
        } else {
            if (!I.class.isAssignableFrom(clsValue)) {
                throw new IllegalArgumentException("@JsonAdapter value must be TypeAdapter or TypeAdapterFactory reference.");
            }
            hCreate = ((I) mainConstructor.get(oVar, new C3471a(clsValue)).construct()).create(oVar, c3471a);
        }
        return hCreate != null ? hCreate.nullSafe() : hCreate;
    }
}
