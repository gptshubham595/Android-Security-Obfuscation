package b4;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h extends w3.p implements w3.x {

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f609k = AtomicIntegerFieldUpdater.newUpdater(h.class, "runningWorkers$volatile");

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w3.x f610f;

    /* renamed from: g, reason: collision with root package name */
    public final w3.p f611g;

    /* renamed from: h, reason: collision with root package name */
    public final int f612h;

    /* renamed from: i, reason: collision with root package name */
    public final l f613i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f614j;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public h(w3.p pVar, int i4) {
        w3.x xVar = pVar instanceof w3.x ? (w3.x) pVar : null;
        this.f610f = xVar == null ? w3.w.f3730a : xVar;
        this.f611g = pVar;
        this.f612h = i4;
        this.f613i = new l();
        this.f614j = new Object();
    }

    @Override // w3.x
    public final void e(long j4, w3.g gVar) {
        this.f610f.e(j4, gVar);
    }

    @Override // w3.p
    public final void i(h3.i iVar, Runnable runnable) {
        boolean z4;
        Runnable runnableM;
        this.f613i.a(runnable);
        if (f609k.get(this) < this.f612h) {
            synchronized (this.f614j) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f609k;
                if (atomicIntegerFieldUpdater.get(this) >= this.f612h) {
                    z4 = false;
                } else {
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                    z4 = true;
                }
            }
            if (!z4 || (runnableM = m()) == null) {
                return;
            }
            this.f611g.i(this, new g(this, runnableM));
        }
    }

    public final Runnable m() {
        while (true) {
            Runnable runnable = (Runnable) this.f613i.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f614j) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f609k;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f613i.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // w3.p
    public final String toString() {
        return this.f611g + ".limitedParallelism(" + this.f612h + ')';
    }
}
