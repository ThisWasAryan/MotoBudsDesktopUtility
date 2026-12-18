package com.google.firebase.components;

import com.google.firebase.events.Publisher;
import com.google.firebase.inject.Provider;
import defpackage.h9;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class RestrictedComponentContainer implements ComponentContainer {
    public final Set a;
    public final Set b;
    public final Set c;
    public final Set d;
    public final Set e;
    public final Set f;
    public final ComponentContainer g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class RestrictedPublisher implements Publisher {
        public final Set a;
        public final Publisher b;

        public RestrictedPublisher(Set set, Publisher publisher) {
            this.a = set;
            this.b = publisher;
        }
    }

    public RestrictedComponentContainer(Component component, ComponentContainer componentContainer) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        Set<Dependency> set = component.c;
        Set set2 = component.g;
        for (Dependency dependency : set) {
            int i = dependency.c;
            int i2 = dependency.b;
            boolean z = i == 0;
            Qualified qualified = dependency.a;
            if (z) {
                if (i2 == 2) {
                    hashSet4.add(qualified);
                } else {
                    hashSet.add(qualified);
                }
            } else if (i == 2) {
                hashSet3.add(qualified);
            } else if (i2 == 2) {
                hashSet5.add(qualified);
            } else {
                hashSet2.add(qualified);
            }
        }
        if (!set2.isEmpty()) {
            hashSet.add(Qualified.a(Publisher.class));
        }
        this.a = Collections.unmodifiableSet(hashSet);
        this.b = Collections.unmodifiableSet(hashSet2);
        this.c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = set2;
        this.g = componentContainer;
    }

    @Override // com.google.firebase.components.ComponentContainer
    public final Object a(Class cls) {
        if (this.a.contains(Qualified.a(cls))) {
            Object objA = this.g.a(cls);
            return !cls.equals(Publisher.class) ? objA : new RestrictedPublisher(this.f, (Publisher) objA);
        }
        h9.z(cls, ".", "Attempting to request an undeclared dependency ");
        return null;
    }

    @Override // com.google.firebase.components.ComponentContainer
    public final Provider b(Qualified qualified) {
        if (this.b.contains(qualified)) {
            return this.g.b(qualified);
        }
        h9.z(qualified, ">.", "Attempting to request an undeclared dependency Provider<");
        return null;
    }

    @Override // com.google.firebase.components.ComponentContainer
    public final Provider c(Class cls) {
        return b(Qualified.a(cls));
    }

    @Override // com.google.firebase.components.ComponentContainer
    public final Set d(Qualified qualified) {
        if (this.d.contains(qualified)) {
            return this.g.d(qualified);
        }
        h9.z(qualified, ">.", "Attempting to request an undeclared dependency Set<");
        return null;
    }

    @Override // com.google.firebase.components.ComponentContainer
    public final Provider e(Qualified qualified) {
        if (this.e.contains(qualified)) {
            return this.g.e(qualified);
        }
        h9.z(qualified, ">>.", "Attempting to request an undeclared dependency Provider<Set<");
        return null;
    }

    @Override // com.google.firebase.components.ComponentContainer
    public final Object f(Qualified qualified) {
        if (this.a.contains(qualified)) {
            return this.g.f(qualified);
        }
        h9.z(qualified, ".", "Attempting to request an undeclared dependency ");
        return null;
    }
}
