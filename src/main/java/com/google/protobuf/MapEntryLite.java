package com.google.protobuf;

import com.google.protobuf.MessageLite;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MapEntryLite<K, V> {
    private static final int KEY_FIELD_NUMBER = 1;
    private static final int VALUE_FIELD_NUMBER = 2;
    private final K key;
    private final T0 metadata;
    private final V value;

    private MapEntryLite(WireFormat.FieldType fieldType, K k, WireFormat.FieldType fieldType2, V v10) {
        this.metadata = new T0(fieldType, k, fieldType2, v10);
        this.key = k;
        this.value = v10;
    }

    public static <K, V> int computeSerializedSize(T0 t02, K k, V v10) {
        return C3094m0.computeElementSize(t02.valueType, 2, v10) + C3094m0.computeElementSize(t02.keyType, 1, k);
    }

    public static <K, V> MapEntryLite<K, V> newDefaultInstance(WireFormat.FieldType fieldType, K k, WireFormat.FieldType fieldType2, V v10) {
        return new MapEntryLite<>(fieldType, k, fieldType2, v10);
    }

    public static <T> T parseField(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite, WireFormat.FieldType fieldType, T t10) throws IOException {
        int i7 = S0.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()];
        if (i7 == 1) {
            MessageLite.Builder builder = ((MessageLite) t10).toBuilder();
            codedInputStream.readMessage(builder, extensionRegistryLite);
            return (T) builder.buildPartial();
        }
        if (i7 == 2) {
            return (T) Integer.valueOf(codedInputStream.readEnum());
        }
        if (i7 != 3) {
            return (T) C3094m0.readPrimitiveField(codedInputStream, fieldType, true);
        }
        throw new RuntimeException("Groups are not allowed in maps.");
    }

    public static <K, V> void writeTo(CodedOutputStream codedOutputStream, T0 t02, K k, V v10) throws IOException {
        C3094m0.writeElement(codedOutputStream, t02.keyType, 1, k);
        C3094m0.writeElement(codedOutputStream, t02.valueType, 2, v10);
    }

    public int computeMessageSize(int i7, K k, V v10) {
        return CodedOutputStream.computeLengthDelimitedFieldSize(computeSerializedSize(this.metadata, k, v10)) + CodedOutputStream.computeTagSize(i7);
    }

    public K getKey() {
        return this.key;
    }

    public T0 getMetadata() {
        return this.metadata;
    }

    public V getValue() {
        return this.value;
    }

    public Map.Entry<K, V> parseEntry(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return parseEntry(byteString.newCodedInput(), this.metadata, extensionRegistryLite);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void parseInto(MapFieldLite<K, V> mapFieldLite, CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
        T0 t02 = this.metadata;
        Object field = t02.defaultKey;
        Object field2 = t02.defaultValue;
        while (true) {
            int tag = codedInputStream.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == WireFormat.makeTag(1, this.metadata.keyType.getWireType())) {
                field = parseField(codedInputStream, extensionRegistryLite, this.metadata.keyType, field);
            } else if (tag == WireFormat.makeTag(2, this.metadata.valueType.getWireType())) {
                field2 = parseField(codedInputStream, extensionRegistryLite, this.metadata.valueType, field2);
            } else if (!codedInputStream.skipField(tag)) {
                break;
            }
        }
        codedInputStream.checkLastTagWas(0);
        codedInputStream.popLimit(iPushLimit);
        mapFieldLite.put(field, field2);
    }

    public void serializeTo(CodedOutputStream codedOutputStream, int i7, K k, V v10) throws IOException {
        codedOutputStream.writeTag(i7, 2);
        codedOutputStream.writeUInt32NoTag(computeSerializedSize(this.metadata, k, v10));
        writeTo(codedOutputStream, this.metadata, k, v10);
    }

    public static <K, V> Map.Entry<K, V> parseEntry(CodedInputStream codedInputStream, T0 t02, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        Object field = t02.defaultKey;
        Object field2 = t02.defaultValue;
        while (true) {
            int tag = codedInputStream.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == WireFormat.makeTag(1, t02.keyType.getWireType())) {
                field = parseField(codedInputStream, extensionRegistryLite, t02.keyType, field);
            } else if (tag == WireFormat.makeTag(2, t02.valueType.getWireType())) {
                field2 = parseField(codedInputStream, extensionRegistryLite, t02.valueType, field2);
            } else if (!codedInputStream.skipField(tag)) {
                break;
            }
        }
        return new AbstractMap.SimpleImmutableEntry(field, field2);
    }

    private MapEntryLite(T0 t02, K k, V v10) {
        this.metadata = t02;
        this.key = k;
        this.value = v10;
    }
}
