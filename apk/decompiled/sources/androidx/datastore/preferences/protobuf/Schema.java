package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
interface Schema<T> {
    void a(Object obj, Object obj2);

    void b(Object obj, Reader reader, ExtensionRegistryLite extensionRegistryLite);

    void c(Object obj);

    int d(AbstractMessageLite abstractMessageLite);

    boolean e(Object obj);

    int f(GeneratedMessageLite generatedMessageLite);

    void g(Object obj, Writer writer);

    boolean h(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2);

    Object i();
}
