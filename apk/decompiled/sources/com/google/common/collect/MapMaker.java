package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Ascii;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import defpackage.h9;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@J2ktIncompatible
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class MapMaker {
    public boolean a;
    public MapMakerInternalMap.Strength.AnonymousClass2 b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Dummy {
        public static final Dummy f;
        public static final /* synthetic */ Dummy[] g;

        static {
            Dummy dummy = new Dummy("VALUE", 0);
            f = dummy;
            g = new Dummy[]{dummy};
        }

        public static Dummy valueOf(String str) {
            return (Dummy) Enum.valueOf(Dummy.class, str);
        }

        public static Dummy[] values() {
            return (Dummy[]) g.clone();
        }
    }

    public final ConcurrentMap a() {
        if (!this.a) {
            return new ConcurrentHashMap(16, 0.75f, 4);
        }
        MapMakerInternalMap.AnonymousClass1 anonymousClass1 = MapMakerInternalMap.o;
        MapMakerInternalMap.Strength.AnonymousClass2 anonymousClass2 = this.b;
        MapMakerInternalMap.Strength.AnonymousClass1 anonymousClass3 = MapMakerInternalMap.Strength.f;
        if (((MapMakerInternalMap.Strength) MoreObjects.a(anonymousClass2, anonymousClass3)) == anonymousClass3) {
            return new MapMakerInternalMap(this, MapMakerInternalMap.StrongKeyStrongValueEntry.Helper.a);
        }
        if (((MapMakerInternalMap.Strength) MoreObjects.a(this.b, anonymousClass3)) == MapMakerInternalMap.Strength.g) {
            return new MapMakerInternalMap(this, MapMakerInternalMap.WeakKeyStrongValueEntry.Helper.a);
        }
        h9.q();
        return null;
    }

    public final void b() {
        MapMakerInternalMap.Strength.AnonymousClass2 anonymousClass2 = this.b;
        Preconditions.m(anonymousClass2 == null, "Key strength was already set to %s", anonymousClass2);
        this.b = MapMakerInternalMap.Strength.g;
        this.a = true;
    }

    public final String toString() {
        MoreObjects.ToStringHelper toStringHelperB = MoreObjects.b(this);
        MapMakerInternalMap.Strength.AnonymousClass2 anonymousClass2 = this.b;
        if (anonymousClass2 != null) {
            toStringHelperB.a(Ascii.a(anonymousClass2.toString()), "keyStrength");
        }
        return toStringHelperB.toString();
    }
}
