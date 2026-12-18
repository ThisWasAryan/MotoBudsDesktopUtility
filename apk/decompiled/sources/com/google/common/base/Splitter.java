package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import defpackage.j;
import java.io.IOException;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class Splitter {
    public final Strategy a;

    /* JADX INFO: renamed from: com.google.common.base.Splitter$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements Strategy {

        /* JADX INFO: renamed from: com.google.common.base.Splitter$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class C00691 extends SplittingIterator {
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.Splitter$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 implements Strategy {

        /* JADX INFO: renamed from: com.google.common.base.Splitter$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass1 extends SplittingIterator {
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.Splitter$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass3 implements Strategy {

        /* JADX INFO: renamed from: com.google.common.base.Splitter$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass1 extends SplittingIterator {
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.Splitter$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass4 implements Strategy {

        /* JADX INFO: renamed from: com.google.common.base.Splitter$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass1 extends SplittingIterator {
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.Splitter$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass5 implements Iterable<String> {
        @Override // java.lang.Iterable
        public final Iterator<String> iterator() {
            throw null;
        }

        public final String toString() {
            Joiner joiner = new Joiner(", ");
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            try {
                joiner.a(sb, iterator());
                sb.append(']');
                return sb.toString();
            } catch (IOException e) {
                j.i(e);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class MapSplitter {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class SplittingIterator extends AbstractIterator<String> {
        @Override // com.google.common.base.AbstractIterator
        public final Object a() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface Strategy {
    }

    public Splitter(Strategy strategy) {
        this.a = strategy;
    }

    public static Splitter a(char c) {
        new CharMatcher.Is(c);
        return new Splitter(new AnonymousClass1());
    }

    public static void b() {
        Platform.a.getClass();
        Pattern patternCompile = Pattern.compile("\r\n|\n|\r");
        JdkPattern jdkPattern = new JdkPattern(patternCompile);
        Matcher matcher = patternCompile.matcher("");
        matcher.getClass();
        Preconditions.e(!matcher.matches(), "The pattern may not match the empty string: %s", jdkPattern);
    }

    public final void c() {
        CharMatcher.Whitespace.h.getClass();
    }
}
