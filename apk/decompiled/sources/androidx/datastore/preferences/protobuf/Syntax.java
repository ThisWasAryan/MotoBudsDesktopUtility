package androidx.datastore.preferences.protobuf;

import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public enum Syntax implements Internal.EnumLite {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    SYNTAX_EDITIONS(2),
    UNRECOGNIZED(-1);

    public final int f;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.Syntax$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements Internal.EnumLiteMap<Syntax> {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SyntaxVerifier implements Internal.EnumVerifier {
        @Override // androidx.datastore.preferences.protobuf.Internal.EnumVerifier
        public final boolean a(int i) {
            Syntax syntax;
            if (i == 0) {
                syntax = Syntax.SYNTAX_PROTO2;
            } else if (i != 1) {
                syntax = i != 2 ? null : Syntax.SYNTAX_EDITIONS;
            } else {
                syntax = Syntax.SYNTAX_PROTO3;
            }
            return syntax != null;
        }
    }

    Syntax(int i) {
        this.f = i;
    }

    @Override // androidx.datastore.preferences.protobuf.Internal.EnumLite
    public final int g() {
        if (this != UNRECOGNIZED) {
            return this.f;
        }
        j.x("Can't get the number of an unknown enum value.");
        return 0;
    }
}
