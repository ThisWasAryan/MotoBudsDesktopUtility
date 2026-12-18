package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public class Joiner {
    public final String a;

    /* JADX INFO: renamed from: com.google.common.base.Joiner$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass2 extends Joiner {
        @Override // com.google.common.base.Joiner
        public final void a(StringBuilder sb, Iterator it) {
            Preconditions.h(it, "parts");
            while (it.hasNext()) {
                if (it.next() != null) {
                    throw null;
                }
            }
            while (it.hasNext()) {
                if (it.next() != null) {
                    throw null;
                }
            }
        }

        @Override // com.google.common.base.Joiner
        public final Joiner c() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.Joiner$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass3 extends AbstractList<Object> {
        @Override // java.util.AbstractList, java.util.List
        public final Object get(int i) {
            if (i == 0 || i == 1) {
                return null;
            }
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class MapJoiner {
        public final Joiner a;

        public MapJoiner(Joiner joiner) {
            this.a = joiner;
        }

        public final void a(StringBuilder sb, Iterator it) {
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Joiner joiner = this.a;
                sb.append(joiner.b(key));
                sb.append("=");
                sb.append(joiner.b(entry.getValue()));
                while (it.hasNext()) {
                    sb.append((CharSequence) joiner.a);
                    Map.Entry entry2 = (Map.Entry) it.next();
                    sb.append(joiner.b(entry2.getKey()));
                    sb.append("=");
                    sb.append(joiner.b(entry2.getValue()));
                }
            }
        }
    }

    public Joiner(String str) {
        str.getClass();
        this.a = str;
    }

    public void a(StringBuilder sb, Iterator it) {
        if (it.hasNext()) {
            sb.append(b(it.next()));
            while (it.hasNext()) {
                sb.append((CharSequence) this.a);
                sb.append(b(it.next()));
            }
        }
    }

    public CharSequence b(Object obj) {
        java.util.Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public Joiner c() {
        return new Joiner(this) { // from class: com.google.common.base.Joiner.1
            @Override // com.google.common.base.Joiner
            public final CharSequence b(Object obj) {
                return obj == null ? "null" : Joiner.this.b(obj);
            }

            @Override // com.google.common.base.Joiner
            public final Joiner c() {
                throw null;
            }
        };
    }

    public Joiner(Joiner joiner) {
        this.a = joiner.a;
    }
}
