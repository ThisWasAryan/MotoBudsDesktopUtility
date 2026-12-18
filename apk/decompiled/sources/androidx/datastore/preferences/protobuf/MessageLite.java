package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
public interface MessageLite extends MessageLiteOrBuilder {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface Builder extends MessageLiteOrBuilder, Cloneable {
        MessageLite H();
    }

    ByteString b();

    int c();

    GeneratedMessageLite.Builder f();

    void h(CodedOutputStream codedOutputStream);

    GeneratedMessageLite.Builder i();
}
