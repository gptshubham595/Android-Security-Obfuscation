package w3;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i extends r0 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3679h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f3680i;

    public /* synthetic */ i(int i4, Object obj) {
        this.f3679h = i4;
        this.f3680i = obj;
    }

    @Override // w3.r0
    public final boolean k() {
        switch (this.f3679h) {
        }
        return false;
    }

    @Override // w3.r0
    public final void l(Throwable th) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        switch (this.f3679h) {
            case 0:
                g gVar = (g) this.f3680i;
                CancellationException cancellationExceptionG = j().g();
                if (gVar.v()) {
                    b4.f fVar = (b4.f) gVar.f3667g;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b4.f.f601k;
                    while (true) {
                        Object obj = atomicReferenceFieldUpdater.get(fVar);
                        b4.u uVar = b4.a.f591c;
                        if (p3.g.a(obj, uVar)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(fVar, uVar, cancellationExceptionG)) {
                                if (atomicReferenceFieldUpdater.get(fVar) != uVar) {
                                    break;
                                }
                            }
                            break;
                        } else if (obj instanceof Throwable) {
                            break;
                        } else {
                            while (!atomicReferenceFieldUpdater.compareAndSet(fVar, obj, null)) {
                                if (atomicReferenceFieldUpdater.get(fVar) != obj) {
                                    break;
                                }
                            }
                        }
                    }
                }
                gVar.m(cancellationExceptionG);
                if (!gVar.v()) {
                    gVar.o();
                    break;
                }
                break;
            case 1:
                ((g) this.f3680i).n(d3.n.f1059a);
                break;
            default:
                ((o3.c) this.f3680i).h(th);
                break;
        }
    }
}
