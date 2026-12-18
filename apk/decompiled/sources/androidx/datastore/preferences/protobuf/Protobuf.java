package androidx.datastore.preferences.protobuf;

import defpackage.j;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
final class Protobuf {
    public static final Protobuf c = new Protobuf();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ManifestSchemaFactory a = new ManifestSchemaFactory();

    public final Schema a(Class cls) {
        ExtensionSchema extensionSchema;
        Schema schemaX;
        Class cls2;
        Internal.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        Schema schema = (Schema) concurrentHashMap.get(cls);
        if (schema != null) {
            return schema;
        }
        ManifestSchemaFactory manifestSchemaFactory = this.a;
        manifestSchemaFactory.getClass();
        Class cls3 = SchemaUtil.a;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = SchemaUtil.a) != null && !cls2.isAssignableFrom(cls)) {
            j.x("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        MessageInfo messageInfoA = manifestSchemaFactory.a.a(cls);
        if (messageInfoA.a()) {
            if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
                schemaX = new MessageSetSchema(SchemaUtil.c, ExtensionSchemas.a, messageInfoA.b());
            } else {
                UnknownFieldSchema unknownFieldSchema = SchemaUtil.b;
                ExtensionSchema extensionSchema2 = ExtensionSchemas.b;
                if (extensionSchema2 == null) {
                    j.m("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                schemaX = new MessageSetSchema(unknownFieldSchema, extensionSchema2, messageInfoA.b());
            }
        } else if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            NewInstanceSchemaLite newInstanceSchemaLite = NewInstanceSchemas.b;
            ListFieldSchemaLite listFieldSchemaLite = ListFieldSchemas.b;
            UnknownFieldSetLiteSchema unknownFieldSetLiteSchema = SchemaUtil.c;
            ExtensionSchemaLite extensionSchemaLite = messageInfoA.c().ordinal() != 1 ? ExtensionSchemas.a : null;
            MapFieldSchemaLite mapFieldSchemaLite = MapFieldSchemas.b;
            if (!(messageInfoA instanceof RawMessageInfo)) {
                int[] iArr = MessageSchema.p;
                throw null;
            }
            schemaX = MessageSchema.x((RawMessageInfo) messageInfoA, newInstanceSchemaLite, listFieldSchemaLite, unknownFieldSetLiteSchema, extensionSchemaLite, mapFieldSchemaLite);
        } else {
            NewInstanceSchema newInstanceSchema = NewInstanceSchemas.a;
            ListFieldSchema listFieldSchema = ListFieldSchemas.a;
            UnknownFieldSchema unknownFieldSchema2 = SchemaUtil.b;
            if (messageInfoA.c().ordinal() != 1) {
                ExtensionSchema extensionSchema3 = ExtensionSchemas.b;
                if (extensionSchema3 == null) {
                    j.m("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                extensionSchema = extensionSchema3;
            } else {
                extensionSchema = null;
            }
            MapFieldSchema mapFieldSchema = MapFieldSchemas.a;
            if (!(messageInfoA instanceof RawMessageInfo)) {
                int[] iArr2 = MessageSchema.p;
                throw null;
            }
            schemaX = MessageSchema.x((RawMessageInfo) messageInfoA, newInstanceSchema, listFieldSchema, unknownFieldSchema2, extensionSchema, mapFieldSchema);
        }
        Schema schema2 = (Schema) concurrentHashMap.putIfAbsent(cls, schemaX);
        return schema2 != null ? schema2 : schemaX;
    }
}
