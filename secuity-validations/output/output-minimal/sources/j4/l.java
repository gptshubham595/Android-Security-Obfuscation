package j4;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import v3.z;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f3013b = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "lastScheduledTask$volatile");

    /* renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f3014c = AtomicIntegerFieldUpdater.newUpdater(l.class, "producerIndex$volatile");

    /* renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f3015d = AtomicIntegerFieldUpdater.newUpdater(l.class, "consumerIndex$volatile");

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f3016e = AtomicIntegerFieldUpdater.newUpdater(l.class, "blockingTasksInBuffer$volatile");

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReferenceArray f3017a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    private final h b(h hVar) {
        if (e() == 127) {
            return hVar;
        }
        if (hVar.f3004n) {
            f3016e.incrementAndGet(this);
        }
        int i5 = f3014c.get(this) & 127;
        while (this.f3017a.get(i5) != null) {
            Thread.yield();
        }
        this.f3017a.lazySet(i5, hVar);
        f3014c.incrementAndGet(this);
        return null;
    }

    private final void c(h hVar) {
        if (hVar == null || !hVar.f3004n) {
            return;
        }
        f3016e.decrementAndGet(this);
    }

    private final int e() {
        return f3014c.get(this) - f3015d.get(this);
    }

    private final h m() {
        h hVar;
        while (true) {
            int i5 = f3015d.get(this);
            if (i5 - f3014c.get(this) == 0) {
                return null;
            }
            int i6 = i5 & 127;
            if (f3015d.compareAndSet(this, i5, i5 + 1) && (hVar = (h) this.f3017a.getAndSet(i6, null)) != null) {
                c(hVar);
                return hVar;
            }
        }
    }

    private final boolean n(d dVar) {
        h hVarM = m();
        if (hVarM == null) {
            return false;
        }
        dVar.a(hVarM);
        return true;
    }

    private final h o(boolean z4) {
        h hVar;
        do {
            hVar = (h) f3013b.get(this);
            if (hVar == null || hVar.f3004n != z4) {
                int i5 = f3015d.get(this);
                int i6 = f3014c.get(this);
                while (i5 != i6) {
                    if (z4 && f3016e.get(this) == 0) {
                        return null;
                    }
                    i6--;
                    h hVarQ = q(i6, z4);
                    if (hVarQ != null) {
                        return hVarQ;
                    }
                }
                return null;
            }
        } while (!androidx.concurrent.futures.b.a(f3013b, this, hVar, null));
        return hVar;
    }

    private final h p(int i5) {
        int i6 = f3015d.get(this);
        int i7 = f3014c.get(this);
        boolean z4 = i5 == 1;
        while (i6 != i7) {
            if (z4 && f3016e.get(this) == 0) {
                return null;
            }
            int i8 = i6 + 1;
            h hVarQ = q(i6, z4);
            if (hVarQ != null) {
                return hVarQ;
            }
            i6 = i8;
        }
        return null;
    }

    private final h q(int i5, boolean z4) {
        int i6 = i5 & 127;
        h hVar = (h) this.f3017a.get(i6);
        if (hVar == null || hVar.f3004n != z4 || !e4.l.a(this.f3017a, i6, hVar, null)) {
            return null;
        }
        if (z4) {
            f3016e.decrementAndGet(this);
        }
        return hVar;
    }

    private final long s(int i5, z zVar) {
        h hVar;
        do {
            hVar = (h) f3013b.get(this);
            if (hVar == null) {
                return -2L;
            }
            if (((hVar.f3004n ? 1 : 2) & i5) == 0) {
                return -2L;
            }
            long jA = j.f3011f.a() - hVar.f3003m;
            long j5 = j.f3007b;
            if (jA < j5) {
                return j5 - jA;
            }
        } while (!androidx.concurrent.futures.b.a(f3013b, this, hVar, null));
        zVar.f5627m = hVar;
        return -1L;
    }

    public final h a(h hVar, boolean z4) {
        if (z4) {
            return b(hVar);
        }
        h hVar2 = (h) f3013b.getAndSet(this, hVar);
        if (hVar2 == null) {
            return null;
        }
        return b(hVar2);
    }

    public final int i() {
        return f3013b.get(this) != null ? e() + 1 : e();
    }

    public final void j(d dVar) {
        h hVar = (h) f3013b.getAndSet(this, null);
        if (hVar != null) {
            dVar.a(hVar);
        }
        while (n(dVar)) {
        }
    }

    public final h k() {
        h hVar = (h) f3013b.getAndSet(this, null);
        return hVar == null ? m() : hVar;
    }

    public final h l() {
        return o(true);
    }

    public final long r(int i5, z zVar) {
        h hVarM = i5 == 3 ? m() : p(i5);
        if (hVarM == null) {
            return s(i5, zVar);
        }
        zVar.f5627m = hVarM;
        return -1L;
    }
}
