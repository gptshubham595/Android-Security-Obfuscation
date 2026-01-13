package h4;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: e, reason: collision with root package name */
    public static final a f2498e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2499f = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_next$volatile");

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f2500g = AtomicLongFieldUpdater.newUpdater(q.class, "_state$volatile");

    /* renamed from: h, reason: collision with root package name */
    public static final d0 f2501h = new d0("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: a, reason: collision with root package name */
    private final int f2502a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f2503b;

    /* renamed from: c, reason: collision with root package name */
    private final int f2504c;

    /* renamed from: d, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f2505d;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final int a(long j5) {
            return (j5 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long b(long j5, int i5) {
            return d(j5, 1073741823L) | i5;
        }

        public final long c(long j5, int i5) {
            return d(j5, 1152921503533105152L) | (i5 << 30);
        }

        public final long d(long j5, long j6) {
            return j5 & (~j6);
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f2506a;

        public b(int i5) {
            this.f2506a = i5;
        }
    }

    public q(int i5, boolean z4) {
        this.f2502a = i5;
        this.f2503b = z4;
        int i6 = i5 - 1;
        this.f2504c = i6;
        this.f2505d = new AtomicReferenceArray(i5);
        if (i6 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i5 & i6) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    private final q b(long j5) {
        q qVar = new q(this.f2502a * 2, this.f2503b);
        int i5 = (int) (1073741823 & j5);
        int i6 = (int) ((1152921503533105152L & j5) >> 30);
        while (true) {
            int i7 = this.f2504c;
            if ((i5 & i7) == (i7 & i6)) {
                f2500g.set(qVar, f2498e.d(j5, 1152921504606846976L));
                return qVar;
            }
            Object bVar = f().get(this.f2504c & i5);
            if (bVar == null) {
                bVar = new b(i5);
            }
            qVar.f().set(qVar.f2504c & i5, bVar);
            i5++;
        }
    }

    private final q c(long j5) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2499f;
        while (true) {
            q qVar = (q) atomicReferenceFieldUpdater.get(this);
            if (qVar != null) {
                return qVar;
            }
            androidx.concurrent.futures.b.a(f2499f, this, null, b(j5));
        }
    }

    private final q e(int i5, Object obj) {
        Object obj2 = f().get(this.f2504c & i5);
        if (!(obj2 instanceof b) || ((b) obj2).f2506a != i5) {
            return null;
        }
        f().set(i5 & this.f2504c, obj);
        return this;
    }

    private final /* synthetic */ AtomicReferenceArray f() {
        return this.f2505d;
    }

    private final long k() {
        long j5;
        long j6;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2500g;
        do {
            j5 = atomicLongFieldUpdater.get(this);
            if ((j5 & 1152921504606846976L) != 0) {
                return j5;
            }
            j6 = 1152921504606846976L | j5;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j5, j6));
        return j6;
    }

    private final q n(int i5, int i6) {
        long j5;
        int i7;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2500g;
        do {
            j5 = atomicLongFieldUpdater.get(this);
            i7 = (int) (1073741823 & j5);
            if ((1152921504606846976L & j5) != 0) {
                return l();
            }
        } while (!f2500g.compareAndSet(this, j5, f2498e.b(j5, i6)));
        f().set(this.f2504c & i7, null);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(java.lang.Object r13) {
        /*
            r12 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = i()
        L4:
            long r3 = r0.get(r12)
            r1 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r1 = r1 & r3
            r7 = 0
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 == 0) goto L18
            h4.q$a r13 = h4.q.f2498e
            int r13 = r13.a(r3)
            return r13
        L18:
            r1 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r1 = r1 & r3
            int r1 = (int) r1
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r5 = r5 & r3
            r2 = 30
            long r5 = r5 >> r2
            int r9 = (int) r5
            int r10 = r12.f2504c
            int r2 = r9 + 2
            r2 = r2 & r10
            r5 = r1 & r10
            r6 = 1
            if (r2 != r5) goto L32
            return r6
        L32:
            boolean r2 = r12.f2503b
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            if (r2 != 0) goto L53
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r12.f()
            r11 = r9 & r10
            java.lang.Object r2 = r2.get(r11)
            if (r2 == 0) goto L53
            int r2 = r12.f2502a
            r3 = 1024(0x400, float:1.435E-42)
            if (r2 < r3) goto L52
            int r9 = r9 - r1
            r1 = r9 & r5
            int r2 = r2 >> 1
            if (r1 <= r2) goto L4
        L52:
            return r6
        L53:
            int r1 = r9 + 1
            r1 = r1 & r5
            r2 = r1
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = i()
            h4.q$a r5 = h4.q.f2498e
            long r5 = r5.c(r3, r2)
            r2 = r12
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto L4
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r12.f()
            r1 = r9 & r10
            r0.set(r1, r13)
            r0 = r12
        L72:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = i()
            long r1 = r1.get(r0)
            r3 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r1 = r1 & r3
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 == 0) goto L8b
            h4.q r0 = r0.l()
            h4.q r0 = r0.e(r9, r13)
            if (r0 != 0) goto L72
        L8b:
            r13 = 0
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: h4.q.a(java.lang.Object):int");
    }

    public final boolean d() {
        long j5;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2500g;
        do {
            j5 = atomicLongFieldUpdater.get(this);
            if ((j5 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j5) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j5, 2305843009213693952L | j5));
        return true;
    }

    public final int g() {
        long j5 = f2500g.get(this);
        return (((int) ((j5 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j5))) & 1073741823;
    }

    public final boolean j() {
        long j5 = f2500g.get(this);
        return ((int) (1073741823 & j5)) == ((int) ((j5 & 1152921503533105152L) >> 30));
    }

    public final q l() {
        return c(k());
    }

    public final Object m() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2500g;
        while (true) {
            long j5 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j5) != 0) {
                return f2501h;
            }
            int i5 = (int) (1073741823 & j5);
            int i6 = this.f2504c;
            if ((((int) ((1152921503533105152L & j5) >> 30)) & i6) == (i6 & i5)) {
                return null;
            }
            Object obj = f().get(this.f2504c & i5);
            if (obj == null) {
                if (this.f2503b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i7 = (i5 + 1) & 1073741823;
                if (f2500g.compareAndSet(this, j5, f2498e.b(j5, i7))) {
                    f().set(this.f2504c & i5, null);
                    return obj;
                }
                if (this.f2503b) {
                    q qVarN = this;
                    do {
                        qVarN = qVarN.n(i5, i7);
                    } while (qVarN != null);
                    return obj;
                }
            }
        }
    }
}
