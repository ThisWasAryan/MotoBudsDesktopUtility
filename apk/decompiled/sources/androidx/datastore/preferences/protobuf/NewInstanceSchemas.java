package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
final class NewInstanceSchemas {
    public static final NewInstanceSchema a;
    public static final NewInstanceSchemaLite b;

    static {
        Protobuf protobuf = Protobuf.c;
        NewInstanceSchema newInstanceSchema = null;
        try {
            newInstanceSchema = (NewInstanceSchema) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = newInstanceSchema;
        b = new NewInstanceSchemaLite();
    }
}
