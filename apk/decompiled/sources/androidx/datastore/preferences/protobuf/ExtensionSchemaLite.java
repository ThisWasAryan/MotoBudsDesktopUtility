package androidx.datastore.preferences.protobuf;

import defpackage.j;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
final class ExtensionSchemaLite extends ExtensionSchema<GeneratedMessageLite.ExtensionDescriptor> {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.ExtensionSchemaLite$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            a = iArr;
            try {
                iArr[WireFormat.FieldType.h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WireFormat.FieldType.i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.l.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.m.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.n.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.o.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.t.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.v.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.w.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.x.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[WireFormat.FieldType.y.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[WireFormat.FieldType.u.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[WireFormat.FieldType.s.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[WireFormat.FieldType.p.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[WireFormat.FieldType.q.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[WireFormat.FieldType.r.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.ExtensionSchema
    public final int a(Map.Entry entry) {
        ((GeneratedMessageLite.ExtensionDescriptor) entry.getKey()).getClass();
        return 1001;
    }

    @Override // androidx.datastore.preferences.protobuf.ExtensionSchema
    public final GeneratedMessageLite.GeneratedExtension b(ExtensionRegistryLite extensionRegistryLite, MessageLite messageLite, int i) {
        return (GeneratedMessageLite.GeneratedExtension) extensionRegistryLite.a.get(new ExtensionRegistryLite.ObjectIntPair(i, messageLite));
    }

    @Override // androidx.datastore.preferences.protobuf.ExtensionSchema
    public final FieldSet c(Object obj) {
        return ((GeneratedMessageLite.ExtendableMessage) obj).extensions;
    }

    @Override // androidx.datastore.preferences.protobuf.ExtensionSchema
    public final FieldSet d(Object obj) {
        GeneratedMessageLite.ExtendableMessage extendableMessage = (GeneratedMessageLite.ExtendableMessage) obj;
        FieldSet<GeneratedMessageLite.ExtensionDescriptor> fieldSet = extendableMessage.extensions;
        if (fieldSet.b) {
            extendableMessage.extensions = fieldSet.clone();
        }
        return extendableMessage.extensions;
    }

    @Override // androidx.datastore.preferences.protobuf.ExtensionSchema
    public final boolean e(MessageLite messageLite) {
        return messageLite instanceof GeneratedMessageLite.ExtendableMessage;
    }

    @Override // androidx.datastore.preferences.protobuf.ExtensionSchema
    public final void f(Object obj) {
        ((GeneratedMessageLite.ExtendableMessage) obj).extensions.j();
    }

    @Override // androidx.datastore.preferences.protobuf.ExtensionSchema
    public final Object g(Object obj, Reader reader, Object obj2, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet, Object obj3, UnknownFieldSchema unknownFieldSchema) {
        Object objValueOf;
        Object objE;
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj2;
        GeneratedMessageLite.ExtensionDescriptor extensionDescriptor = generatedExtension.b;
        MessageLite messageLite = generatedExtension.a;
        extensionDescriptor.getClass();
        WireFormat.FieldType fieldType = extensionDescriptor.f;
        if (fieldType == WireFormat.FieldType.u) {
            reader.G();
            extensionDescriptor.getClass();
            throw null;
        }
        switch (fieldType.ordinal()) {
            case 0:
                objValueOf = Double.valueOf(reader.readDouble());
                break;
            case 1:
                objValueOf = Float.valueOf(reader.readFloat());
                break;
            case 2:
                objValueOf = Long.valueOf(reader.N());
                break;
            case 3:
                objValueOf = Long.valueOf(reader.b());
                break;
            case 4:
                objValueOf = Integer.valueOf(reader.G());
                break;
            case 5:
                objValueOf = Long.valueOf(reader.c());
                break;
            case 6:
                objValueOf = Integer.valueOf(reader.h());
                break;
            case 7:
                objValueOf = Boolean.valueOf(reader.i());
                break;
            case 8:
                objValueOf = reader.A();
                break;
            case 9:
                extensionDescriptor.getClass();
                Object objE2 = fieldSet.e(extensionDescriptor);
                if (objE2 instanceof GeneratedMessageLite) {
                    Protobuf protobuf = Protobuf.c;
                    protobuf.getClass();
                    Schema schemaA = protobuf.a(objE2.getClass());
                    if (!((GeneratedMessageLite) objE2).r()) {
                        Object objI = schemaA.i();
                        schemaA.a(objI, objE2);
                        fieldSet.l(extensionDescriptor, objI);
                        objE2 = objI;
                    }
                    reader.u(objE2, schemaA, extensionRegistryLite);
                    return obj3;
                }
                objValueOf = reader.l(messageLite.getClass(), extensionRegistryLite);
                break;
            case 10:
                extensionDescriptor.getClass();
                Object objE3 = fieldSet.e(extensionDescriptor);
                if (objE3 instanceof GeneratedMessageLite) {
                    Protobuf protobuf2 = Protobuf.c;
                    protobuf2.getClass();
                    Schema schemaA2 = protobuf2.a(objE3.getClass());
                    if (!((GeneratedMessageLite) objE3).r()) {
                        Object objI2 = schemaA2.i();
                        schemaA2.a(objI2, objE3);
                        fieldSet.l(extensionDescriptor, objI2);
                        objE3 = objI2;
                    }
                    reader.p(objE3, schemaA2, extensionRegistryLite);
                    return obj3;
                }
                objValueOf = reader.d(messageLite.getClass(), extensionRegistryLite);
                break;
            case 11:
                objValueOf = reader.E();
                break;
            case 12:
                objValueOf = Integer.valueOf(reader.m());
                break;
            case 13:
                j.m("Shouldn't reach here.");
                return null;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                objValueOf = Integer.valueOf(reader.J());
                break;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                objValueOf = Long.valueOf(reader.j());
                break;
            case 16:
                objValueOf = Integer.valueOf(reader.x());
                break;
            case 17:
                objValueOf = Long.valueOf(reader.y());
                break;
            default:
                objValueOf = null;
                break;
        }
        extensionDescriptor.getClass();
        int iOrdinal = extensionDescriptor.f.ordinal();
        if ((iOrdinal == 9 || iOrdinal == 10) && (objE = fieldSet.e(extensionDescriptor)) != null) {
            GeneratedMessageLite.Builder builderF = ((MessageLite) objE).f();
            MessageLite messageLite2 = (MessageLite) objValueOf;
            if (!builderF.f.getClass().isInstance(messageLite2)) {
                j.x("mergeFrom(MessageLite) can only merge messages of the same type.");
                return null;
            }
            builderF.o((GeneratedMessageLite) ((AbstractMessageLite) messageLite2));
            objValueOf = builderF.H();
        }
        fieldSet.l(extensionDescriptor, objValueOf);
        return obj3;
    }

    @Override // androidx.datastore.preferences.protobuf.ExtensionSchema
    public final void h(Reader reader, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet) {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        fieldSet.l(generatedExtension.b, reader.d(generatedExtension.a.getClass(), extensionRegistryLite));
    }

    @Override // androidx.datastore.preferences.protobuf.ExtensionSchema
    public final void i(ByteString byteString, Object obj, ExtensionRegistryLite extensionRegistryLite, FieldSet fieldSet) throws IOException {
        GeneratedMessageLite.GeneratedExtension generatedExtension = (GeneratedMessageLite.GeneratedExtension) obj;
        GeneratedMessageLite.Builder builderI = generatedExtension.a.i();
        CodedInputStream codedInputStreamO = byteString.o();
        builderI.m();
        try {
            Protobuf protobuf = Protobuf.c;
            GeneratedMessageLite generatedMessageLite = builderI.g;
            protobuf.getClass();
            Schema schemaA = protobuf.a(generatedMessageLite.getClass());
            GeneratedMessageLite generatedMessageLite2 = builderI.g;
            CodedInputStreamReader codedInputStreamReader = codedInputStreamO.b;
            if (codedInputStreamReader == null) {
                codedInputStreamReader = new CodedInputStreamReader(codedInputStreamO);
            }
            schemaA.b(generatedMessageLite2, codedInputStreamReader, extensionRegistryLite);
            fieldSet.l(generatedExtension.b, builderI.H());
            codedInputStreamO.a(0);
        } catch (RuntimeException e) {
            if (!(e.getCause() instanceof IOException)) {
                throw e;
            }
            throw ((IOException) e.getCause());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.ExtensionSchema
    public final void j(Writer writer, Map.Entry entry) {
        GeneratedMessageLite.ExtensionDescriptor extensionDescriptor = (GeneratedMessageLite.ExtensionDescriptor) entry.getKey();
        extensionDescriptor.getClass();
        switch (extensionDescriptor.f.ordinal()) {
            case 0:
                writer.u(((Double) entry.getValue()).doubleValue(), 1001);
                break;
            case 1:
                writer.E(1001, ((Float) entry.getValue()).floatValue());
                break;
            case 2:
                writer.J(((Long) entry.getValue()).longValue(), 1001);
                break;
            case 3:
                writer.h(((Long) entry.getValue()).longValue(), 1001);
                break;
            case 4:
                writer.t(1001, ((Integer) entry.getValue()).intValue());
                break;
            case 5:
                writer.n(((Long) entry.getValue()).longValue(), 1001);
                break;
            case 6:
                writer.d(1001, ((Integer) entry.getValue()).intValue());
                break;
            case 7:
                writer.q(1001, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 8:
                writer.m(1001, (String) entry.getValue());
                break;
            case 9:
                writer.P(1001, entry.getValue(), Protobuf.c.a(entry.getValue().getClass()));
                break;
            case 10:
                writer.z(1001, entry.getValue(), Protobuf.c.a(entry.getValue().getClass()));
                break;
            case 11:
                writer.x(1001, (ByteString) entry.getValue());
                break;
            case 12:
                writer.b(1001, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                writer.t(1001, ((Integer) entry.getValue()).intValue());
                break;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                writer.r(1001, ((Integer) entry.getValue()).intValue());
                break;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                writer.D(((Long) entry.getValue()).longValue(), 1001);
                break;
            case 16:
                writer.N(1001, ((Integer) entry.getValue()).intValue());
                break;
            case 17:
                writer.e(((Long) entry.getValue()).longValue(), 1001);
                break;
        }
    }
}
