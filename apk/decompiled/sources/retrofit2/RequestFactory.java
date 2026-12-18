package retrofit2;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
final class RequestFactory {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder {
        static {
            Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
            Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");
        }
    }
}
