package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLite;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3057a0 extends Y {
    @Override // com.google.protobuf.Y
    public int extensionNumber(Map.Entry<?, ?> entry) {
        return ((C3114t0) entry.getKey()).getNumber();
    }

    @Override // com.google.protobuf.Y
    public Object findExtensionByNumber(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i7) {
        return extensionRegistryLite.findLiteExtensionByNumber(messageLite, i7);
    }

    @Override // com.google.protobuf.Y
    public C3094m0 getExtensions(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).extensions;
    }

    @Override // com.google.protobuf.Y
    public C3094m0 getMutableExtensions(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).ensureExtensionsAreMutable();
    }

    @Override // com.google.protobuf.Y
    public boolean hasExtensions(MessageLite messageLite) {
        return messageLite instanceof GeneratedMessageLite.ExtendableMessage;
    }

    @Override // com.google.protobuf.Y
    public void makeImmutable(Object obj) {
        getExtensions(obj).makeImmutable();
    }

    @Override // com.google.protobuf.Y
    public <UT, UB> UB parseExtension(Object obj, InterfaceC3112s1 interfaceC3112s1, Object obj2, ExtensionRegistryLite extensionRegistryLite, C3094m0 c3094m0, UB ub, AbstractC3059a2 abstractC3059a2) throws IOException {
        Object objValueOf;
        Object field;
        ArrayList arrayList;
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj2;
        int number = generatedExtension.getNumber();
        if (generatedExtension.descriptor.isRepeated() && generatedExtension.descriptor.isPacked()) {
            switch (Z.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    ((D) interfaceC3112s1).readDoubleList(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    ((D) interfaceC3112s1).readFloatList(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    ((D) interfaceC3112s1).readInt64List(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    ((D) interfaceC3112s1).readUInt64List(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    ((D) interfaceC3112s1).readInt32List(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    ((D) interfaceC3112s1).readFixed64List(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    ((D) interfaceC3112s1).readFixed32List(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    ((D) interfaceC3112s1).readBoolList(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    ((D) interfaceC3112s1).readUInt32List(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    ((D) interfaceC3112s1).readSFixed32List(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    ((D) interfaceC3112s1).readSFixed64List(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    ((D) interfaceC3112s1).readSInt32List(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    ((D) interfaceC3112s1).readSInt64List(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    ((D) interfaceC3112s1).readEnumList(arrayList);
                    ub = (UB) A1.filterUnknownEnumList(obj, number, arrayList, generatedExtension.descriptor.getEnumType(), ub, abstractC3059a2);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + generatedExtension.descriptor.getLiteType());
            }
            c3094m0.setField(generatedExtension.descriptor, arrayList);
        } else {
            if (generatedExtension.getLiteType() != WireFormat.FieldType.ENUM) {
                switch (Z.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()]) {
                    case 1:
                        objValueOf = Double.valueOf(((D) interfaceC3112s1).readDouble());
                        break;
                    case 2:
                        objValueOf = Float.valueOf(((D) interfaceC3112s1).readFloat());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(((D) interfaceC3112s1).readInt64());
                        break;
                    case 4:
                        objValueOf = Long.valueOf(((D) interfaceC3112s1).readUInt64());
                        break;
                    case 5:
                        objValueOf = Integer.valueOf(((D) interfaceC3112s1).readInt32());
                        break;
                    case 6:
                        objValueOf = Long.valueOf(((D) interfaceC3112s1).readFixed64());
                        break;
                    case 7:
                        objValueOf = Integer.valueOf(((D) interfaceC3112s1).readFixed32());
                        break;
                    case 8:
                        objValueOf = Boolean.valueOf(((D) interfaceC3112s1).readBool());
                        break;
                    case 9:
                        objValueOf = Integer.valueOf(((D) interfaceC3112s1).readUInt32());
                        break;
                    case 10:
                        objValueOf = Integer.valueOf(((D) interfaceC3112s1).readSFixed32());
                        break;
                    case 11:
                        objValueOf = Long.valueOf(((D) interfaceC3112s1).readSFixed64());
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(((D) interfaceC3112s1).readSInt32());
                        break;
                    case 13:
                        objValueOf = Long.valueOf(((D) interfaceC3112s1).readSInt64());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = ((D) interfaceC3112s1).readBytes();
                        break;
                    case 16:
                        objValueOf = ((D) interfaceC3112s1).readString();
                        break;
                    case 17:
                        if (!generatedExtension.isRepeated()) {
                            Object field2 = c3094m0.getField(generatedExtension.descriptor);
                            if (field2 instanceof GeneratedMessageLite) {
                                InterfaceC3130y1 interfaceC3130y1SchemaFor = C3104p1.getInstance().schemaFor(field2);
                                if (!((GeneratedMessageLite) field2).isMutable()) {
                                    Object objNewInstance = interfaceC3130y1SchemaFor.newInstance();
                                    interfaceC3130y1SchemaFor.mergeFrom(objNewInstance, field2);
                                    c3094m0.setField(generatedExtension.descriptor, objNewInstance);
                                    field2 = objNewInstance;
                                }
                                ((D) interfaceC3112s1).mergeGroupField(field2, interfaceC3130y1SchemaFor, extensionRegistryLite);
                                return ub;
                            }
                        }
                        objValueOf = ((D) interfaceC3112s1).readGroup(generatedExtension.getMessageDefaultInstance().getClass(), extensionRegistryLite);
                        break;
                    case 18:
                        if (!generatedExtension.isRepeated()) {
                            Object field3 = c3094m0.getField(generatedExtension.descriptor);
                            if (field3 instanceof GeneratedMessageLite) {
                                InterfaceC3130y1 interfaceC3130y1SchemaFor2 = C3104p1.getInstance().schemaFor(field3);
                                if (!((GeneratedMessageLite) field3).isMutable()) {
                                    Object objNewInstance2 = interfaceC3130y1SchemaFor2.newInstance();
                                    interfaceC3130y1SchemaFor2.mergeFrom(objNewInstance2, field3);
                                    c3094m0.setField(generatedExtension.descriptor, objNewInstance2);
                                    field3 = objNewInstance2;
                                }
                                ((D) interfaceC3112s1).mergeMessageField(field3, interfaceC3130y1SchemaFor2, extensionRegistryLite);
                                return ub;
                            }
                        }
                        objValueOf = ((D) interfaceC3112s1).readMessage(generatedExtension.getMessageDefaultInstance().getClass(), extensionRegistryLite);
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                int int32 = ((D) interfaceC3112s1).readInt32();
                if (generatedExtension.descriptor.getEnumType().findValueByNumber(int32) == null) {
                    return (UB) A1.storeUnknownEnum(obj, number, int32, ub, abstractC3059a2);
                }
                objValueOf = Integer.valueOf(int32);
            }
            if (generatedExtension.isRepeated()) {
                c3094m0.addRepeatedField(generatedExtension.descriptor, objValueOf);
            } else {
                int i7 = Z.$SwitchMap$com$google$protobuf$WireFormat$FieldType[generatedExtension.getLiteType().ordinal()];
                if ((i7 == 17 || i7 == 18) && (field = c3094m0.getField(generatedExtension.descriptor)) != null) {
                    objValueOf = Internal.mergeMessage(field, objValueOf);
                }
                c3094m0.setField(generatedExtension.descriptor, objValueOf);
            }
        }
        return ub;
    }

    @Override // com.google.protobuf.Y
    public void parseLengthPrefixedMessageSetItem(InterfaceC3112s1 interfaceC3112s1, Object obj, ExtensionRegistryLite extensionRegistryLite, C3094m0 c3094m0) throws IOException {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        c3094m0.setField(generatedExtension.descriptor, ((D) interfaceC3112s1).readMessage(generatedExtension.getMessageDefaultInstance().getClass(), extensionRegistryLite));
    }

    @Override // com.google.protobuf.Y
    public void parseMessageSetItem(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, C3094m0 c3094m0) throws IOException {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        MessageLite.Builder builderNewBuilderForType = generatedExtension.getMessageDefaultInstance().newBuilderForType();
        CodedInputStream codedInputStreamNewCodedInput = byteString.newCodedInput();
        builderNewBuilderForType.mergeFrom(codedInputStreamNewCodedInput, extensionRegistryLite);
        c3094m0.setField(generatedExtension.descriptor, builderNewBuilderForType.buildPartial());
        codedInputStreamNewCodedInput.checkLastTagWas(0);
    }

    @Override // com.google.protobuf.Y
    public void serializeExtension(A2 a22, Map.Entry<?, ?> entry) throws IOException {
        C3114t0 c3114t0 = (C3114t0) entry.getKey();
        if (c3114t0.isRepeated()) {
            switch (Z.$SwitchMap$com$google$protobuf$WireFormat$FieldType[c3114t0.getLiteType().ordinal()]) {
                case 1:
                    A1.writeDoubleList(c3114t0.getNumber(), (List) entry.getValue(), a22, c3114t0.isPacked());
                    break;
                case 2:
                    A1.writeFloatList(c3114t0.getNumber(), (List) entry.getValue(), a22, c3114t0.isPacked());
                    break;
                case 3:
                    A1.writeInt64List(c3114t0.getNumber(), (List) entry.getValue(), a22, c3114t0.isPacked());
                    break;
                case 4:
                    A1.writeUInt64List(c3114t0.getNumber(), (List) entry.getValue(), a22, c3114t0.isPacked());
                    break;
                case 5:
                    A1.writeInt32List(c3114t0.getNumber(), (List) entry.getValue(), a22, c3114t0.isPacked());
                    break;
                case 6:
                    A1.writeFixed64List(c3114t0.getNumber(), (List) entry.getValue(), a22, c3114t0.isPacked());
                    break;
                case 7:
                    A1.writeFixed32List(c3114t0.getNumber(), (List) entry.getValue(), a22, c3114t0.isPacked());
                    break;
                case 8:
                    A1.writeBoolList(c3114t0.getNumber(), (List) entry.getValue(), a22, c3114t0.isPacked());
                    break;
                case 9:
                    A1.writeUInt32List(c3114t0.getNumber(), (List) entry.getValue(), a22, c3114t0.isPacked());
                    break;
                case 10:
                    A1.writeSFixed32List(c3114t0.getNumber(), (List) entry.getValue(), a22, c3114t0.isPacked());
                    break;
                case 11:
                    A1.writeSFixed64List(c3114t0.getNumber(), (List) entry.getValue(), a22, c3114t0.isPacked());
                    break;
                case 12:
                    A1.writeSInt32List(c3114t0.getNumber(), (List) entry.getValue(), a22, c3114t0.isPacked());
                    break;
                case 13:
                    A1.writeSInt64List(c3114t0.getNumber(), (List) entry.getValue(), a22, c3114t0.isPacked());
                    break;
                case 14:
                    A1.writeInt32List(c3114t0.getNumber(), (List) entry.getValue(), a22, c3114t0.isPacked());
                    break;
                case 15:
                    A1.writeBytesList(c3114t0.getNumber(), (List) entry.getValue(), a22);
                    break;
                case 16:
                    A1.writeStringList(c3114t0.getNumber(), (List) entry.getValue(), a22);
                    break;
                case 17:
                    List list = (List) entry.getValue();
                    if (list != null && !list.isEmpty()) {
                        A1.writeGroupList(c3114t0.getNumber(), (List) entry.getValue(), a22, C3104p1.getInstance().schemaFor((Class) list.get(0).getClass()));
                        break;
                    }
                    break;
                case 18:
                    List list2 = (List) entry.getValue();
                    if (list2 != null && !list2.isEmpty()) {
                        A1.writeMessageList(c3114t0.getNumber(), (List) entry.getValue(), a22, C3104p1.getInstance().schemaFor((Class) list2.get(0).getClass()));
                        break;
                    }
                    break;
            }
        }
        switch (Z.$SwitchMap$com$google$protobuf$WireFormat$FieldType[c3114t0.getLiteType().ordinal()]) {
            case 1:
                ((N) a22).writeDouble(c3114t0.getNumber(), ((Double) entry.getValue()).doubleValue());
                break;
            case 2:
                ((N) a22).writeFloat(c3114t0.getNumber(), ((Float) entry.getValue()).floatValue());
                break;
            case 3:
                ((N) a22).writeInt64(c3114t0.getNumber(), ((Long) entry.getValue()).longValue());
                break;
            case 4:
                ((N) a22).writeUInt64(c3114t0.getNumber(), ((Long) entry.getValue()).longValue());
                break;
            case 5:
                ((N) a22).writeInt32(c3114t0.getNumber(), ((Integer) entry.getValue()).intValue());
                break;
            case 6:
                ((N) a22).writeFixed64(c3114t0.getNumber(), ((Long) entry.getValue()).longValue());
                break;
            case 7:
                ((N) a22).writeFixed32(c3114t0.getNumber(), ((Integer) entry.getValue()).intValue());
                break;
            case 8:
                ((N) a22).writeBool(c3114t0.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                break;
            case 9:
                ((N) a22).writeUInt32(c3114t0.getNumber(), ((Integer) entry.getValue()).intValue());
                break;
            case 10:
                ((N) a22).writeSFixed32(c3114t0.getNumber(), ((Integer) entry.getValue()).intValue());
                break;
            case 11:
                ((N) a22).writeSFixed64(c3114t0.getNumber(), ((Long) entry.getValue()).longValue());
                break;
            case 12:
                ((N) a22).writeSInt32(c3114t0.getNumber(), ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                ((N) a22).writeSInt64(c3114t0.getNumber(), ((Long) entry.getValue()).longValue());
                break;
            case 14:
                ((N) a22).writeInt32(c3114t0.getNumber(), ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                ((N) a22).writeBytes(c3114t0.getNumber(), (ByteString) entry.getValue());
                break;
            case 16:
                ((N) a22).writeString(c3114t0.getNumber(), (String) entry.getValue());
                break;
            case 17:
                ((N) a22).writeGroup(c3114t0.getNumber(), entry.getValue(), C3104p1.getInstance().schemaFor((Class) entry.getValue().getClass()));
                break;
            case 18:
                ((N) a22).writeMessage(c3114t0.getNumber(), entry.getValue(), C3104p1.getInstance().schemaFor((Class) entry.getValue().getClass()));
                break;
        }
    }

    @Override // com.google.protobuf.Y
    public void setExtensions(Object obj, C3094m0 c3094m0) {
        ((GeneratedMessageLite.ExtendableMessage) obj).extensions = c3094m0;
    }
}
