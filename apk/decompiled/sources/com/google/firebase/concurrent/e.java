package com.google.firebase.concurrent;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ DelegatingScheduledExecutorService g;
    public final /* synthetic */ Runnable h;
    public final /* synthetic */ DelegatingScheduledFuture.AnonymousClass1 i;

    public /* synthetic */ e(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, DelegatingScheduledFuture.AnonymousClass1 anonymousClass1, int i) {
        this.f = i;
        this.g = delegatingScheduledExecutorService;
        this.h = runnable;
        this.i = anonymousClass1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        final DelegatingScheduledFuture.AnonymousClass1 anonymousClass1 = this.i;
        final Runnable runnable = this.h;
        DelegatingScheduledExecutorService delegatingScheduledExecutorService = this.g;
        switch (i) {
            case 0:
                final int i2 = 0;
                delegatingScheduledExecutorService.f.execute(new Runnable() { // from class: com.google.firebase.concurrent.c
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i3 = i2;
                        DelegatingScheduledFuture.AnonymousClass1 anonymousClass2 = anonymousClass1;
                        Runnable runnable2 = runnable;
                        switch (i3) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    anonymousClass2.b(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    anonymousClass2.b(e2);
                                    return;
                                }
                            default:
                                try {
                                    runnable2.run();
                                    anonymousClass2.a(null);
                                    return;
                                } catch (Exception e3) {
                                    anonymousClass2.b(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final int i3 = 2;
                delegatingScheduledExecutorService.f.execute(new Runnable() { // from class: com.google.firebase.concurrent.c
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i4 = i3;
                        DelegatingScheduledFuture.AnonymousClass1 anonymousClass2 = anonymousClass1;
                        Runnable runnable2 = runnable;
                        switch (i4) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    anonymousClass2.b(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    anonymousClass2.b(e2);
                                    return;
                                }
                            default:
                                try {
                                    runnable2.run();
                                    anonymousClass2.a(null);
                                    return;
                                } catch (Exception e3) {
                                    anonymousClass2.b(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final int i4 = 1;
                delegatingScheduledExecutorService.f.execute(new Runnable() { // from class: com.google.firebase.concurrent.c
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i5 = i4;
                        DelegatingScheduledFuture.AnonymousClass1 anonymousClass2 = anonymousClass1;
                        Runnable runnable2 = runnable;
                        switch (i5) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    anonymousClass2.b(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    anonymousClass2.b(e2);
                                    return;
                                }
                            default:
                                try {
                                    runnable2.run();
                                    anonymousClass2.a(null);
                                    return;
                                } catch (Exception e3) {
                                    anonymousClass2.b(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
