package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
final class MapFieldSchemas {
    public static final MapFieldSchema a;
    public static final MapFieldSchemaLite b;

    static {
        Protobuf protobuf = Protobuf.c;
        MapFieldSchema mapFieldSchema = null;
        try {
            mapFieldSchema = (MapFieldSchema) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = mapFieldSchema;
        b = new MapFieldSchemaLite();
    }
}
