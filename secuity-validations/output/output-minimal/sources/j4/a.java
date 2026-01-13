package j4;

import c4.k0;
import h4.d0;
import h4.y;
import i3.x;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import v3.n;
import v3.z;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a implements Executor, Closeable {

    /* renamed from: t, reason: collision with root package name */
    public static final C0053a f2965t = new C0053a(null);

    /* renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f2966u = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack$volatile");

    /* renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f2967v = AtomicLongFieldUpdater.newUpdater(a.class, "controlState$volatile");

    /* renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f2968w = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated$volatile");

    /* renamed from: x, reason: collision with root package name */
    public static final d0 f2969x = new d0("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;

    /* renamed from: m, reason: collision with root package name */
    public final int f2970m;

    /* renamed from: n, reason: collision with root package name */
    public final int f2971n;

    /* renamed from: o, reason: collision with root package name */
    public final long f2972o;

    /* renamed from: p, reason: collision with root package name */
    public final String f2973p;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* renamed from: q, reason: collision with root package name */
    public final j4.d f2974q;

    /* renamed from: r, reason: collision with root package name */
    public final j4.d f2975r;

    /* renamed from: s, reason: collision with root package name */
    public final y f2976s;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: j4.a$a, reason: collision with other inner class name */
    public static final class C0053a {
        public /* synthetic */ C0053a(v3.h hVar) {
            this();
        }

        private C0053a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2977a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.f2989o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.f2988n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.f2987m.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.f2990p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.f2991q.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f2977a = iArr;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class d {

        /* renamed from: m, reason: collision with root package name */
        public static final d f2987m = new d("CPU_ACQUIRED", 0);

        /* renamed from: n, reason: collision with root package name */
        public static final d f2988n = new d("BLOCKING", 1);

        /* renamed from: o, reason: collision with root package name */
        public static final d f2989o = new d("PARKING", 2);

        /* renamed from: p, reason: collision with root package name */
        public static final d f2990p = new d("DORMANT", 3);

        /* renamed from: q, reason: collision with root package name */
        public static final d f2991q = new d("TERMINATED", 4);

        /* renamed from: r, reason: collision with root package name */
        private static final /* synthetic */ d[] f2992r;

        /* renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ p3.a f2993s;

        static {
            d[] dVarArrA = a();
            f2992r = dVarArrA;
            f2993s = p3.b.a(dVarArrA);
        }

        private d(String str, int i5) {
        }

        private static final /* synthetic */ d[] a() {
            return new d[]{f2987m, f2988n, f2989o, f2990p, f2991q};
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) f2992r.clone();
        }
    }

    public a(int i5, int i6, long j5, String str) {
        this.f2970m = i5;
        this.f2971n = i6;
        this.f2972o = j5;
        this.f2973p = str;
        if (i5 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i5 + " should be at least 1").toString());
        }
        if (i6 < i5) {
            throw new IllegalArgumentException(("Max pool size " + i6 + " should be greater than or equals to core pool size " + i5).toString());
        }
        if (i6 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i6 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j5 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j5 + " must be positive").toString());
        }
        this.f2974q = new j4.d();
        this.f2975r = new j4.d();
        this.f2976s = new y((i5 + 1) * 2);
        this.controlState$volatile = i5 << 42;
        this._isTerminated$volatile = 0;
    }

    private final boolean b(h hVar) {
        return hVar.f3004n ? this.f2975r.a(hVar) : this.f2974q.a(hVar);
    }

    private final int c() {
        synchronized (this.f2976s) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j5 = f2967v.get(this);
                int i5 = (int) (j5 & 2097151);
                int iE = y3.g.e(i5 - ((int) ((j5 & 4398044413952L) >> 21)), 0);
                if (iE >= this.f2970m) {
                    return 0;
                }
                if (i5 >= this.f2971n) {
                    return 0;
                }
                int i6 = ((int) (j().get(this) & 2097151)) + 1;
                if (i6 <= 0 || this.f2976s.b(i6) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i6);
                this.f2976s.c(i6, cVar);
                if (i6 != ((int) (2097151 & f2967v.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i7 = iE + 1;
                cVar.start();
                return i7;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final c f() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !n.a(a.this, this)) {
            return null;
        }
        return cVar;
    }

    public static /* synthetic */ void i(a aVar, Runnable runnable, boolean z4, boolean z5, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        if ((i5 & 4) != 0) {
            z5 = false;
        }
        aVar.h(runnable, z4, z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater j() {
        return f2967v;
    }

    private final int m(c cVar) {
        Object objG = cVar.g();
        while (objG != f2969x) {
            if (objG == null) {
                return 0;
            }
            c cVar2 = (c) objG;
            int iF = cVar2.f();
            if (iF != 0) {
                return iF;
            }
            objG = cVar2.g();
        }
        return -1;
    }

    private final c n() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2966u;
        while (true) {
            long j5 = atomicLongFieldUpdater.get(this);
            c cVar = (c) this.f2976s.b((int) (2097151 & j5));
            if (cVar == null) {
                return null;
            }
            long j6 = (2097152 + j5) & (-2097152);
            int iM = m(cVar);
            if (iM >= 0 && f2966u.compareAndSet(this, j5, iM | j6)) {
                cVar.o(f2969x);
                return cVar;
            }
        }
    }

    private final void s(long j5, boolean z4) {
        if (z4 || x() || v(j5)) {
            return;
        }
        x();
    }

    private final h u(c cVar, h hVar, boolean z4) {
        d dVar;
        if (cVar == null || (dVar = cVar.f2981o) == d.f2991q) {
            return hVar;
        }
        if (!hVar.f3004n && dVar == d.f2988n) {
            return hVar;
        }
        cVar.f2985s = true;
        return cVar.f2979m.a(hVar, z4);
    }

    private final boolean v(long j5) {
        if (y3.g.e(((int) (2097151 & j5)) - ((int) ((j5 & 4398044413952L) >> 21)), 0) < this.f2970m) {
            int iC = c();
            if (iC == 1 && this.f2970m > 1) {
                c();
            }
            if (iC > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean w(a aVar, long j5, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            j5 = f2967v.get(aVar);
        }
        return aVar.v(j5);
    }

    private final boolean x() {
        c cVarN;
        do {
            cVarN = n();
            if (cVarN == null) {
                return false;
            }
        } while (!c.f2978u.compareAndSet(cVarN, -1, 0));
        LockSupport.unpark(cVarN);
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        r(10000L);
    }

    public final h e(Runnable runnable, boolean z4) {
        long jA = j.f3011f.a();
        if (!(runnable instanceof h)) {
            return j.b(runnable, jA, z4);
        }
        h hVar = (h) runnable;
        hVar.f3003m = jA;
        hVar.f3004n = z4;
        return hVar;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        i(this, runnable, false, false, 6, null);
    }

    public final void h(Runnable runnable, boolean z4, boolean z5) {
        c4.c.a();
        h hVarE = e(runnable, z4);
        boolean z6 = hVarE.f3004n;
        long jAddAndGet = z6 ? f2967v.addAndGet(this, 2097152L) : 0L;
        c cVarF = f();
        h hVarU = u(cVarF, hVarE, z5);
        if (hVarU != null && !b(hVarU)) {
            throw new RejectedExecutionException(this.f2973p + " was terminated");
        }
        boolean z7 = z5 && cVarF != null;
        if (z6) {
            s(jAddAndGet, z7);
        } else {
            if (z7) {
                return;
            }
            t();
        }
    }

    public final boolean isTerminated() {
        return f2968w.get(this) != 0;
    }

    public final boolean o(c cVar) {
        long j5;
        int iF;
        if (cVar.g() != f2969x) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2966u;
        do {
            j5 = atomicLongFieldUpdater.get(this);
            iF = cVar.f();
            cVar.o(this.f2976s.b((int) (2097151 & j5)));
        } while (!f2966u.compareAndSet(this, j5, ((2097152 + j5) & (-2097152)) | iF));
        return true;
    }

    public final void p(c cVar, int i5, int i6) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f2966u;
        while (true) {
            long j5 = atomicLongFieldUpdater.get(this);
            int iM = (int) (2097151 & j5);
            long j6 = (2097152 + j5) & (-2097152);
            if (iM == i5) {
                iM = i6 == 0 ? m(cVar) : i6;
            }
            if (iM >= 0) {
                if (f2966u.compareAndSet(this, j5, j6 | iM)) {
                    return;
                }
            }
        }
    }

    public final void q(h hVar) {
        try {
            hVar.run();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            } finally {
                c4.c.a();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(long r8) throws java.lang.InterruptedException {
        /*
            r7 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = l()
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r7, r1, r2)
            if (r0 != 0) goto Ld
            return
        Ld:
            j4.a$c r0 = r7.f()
            h4.y r1 = r7.f2976s
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = a()     // Catch: java.lang.Throwable -> L8f
            long r3 = r3.get(r7)     // Catch: java.lang.Throwable -> L8f
            r5 = 2097151(0x1fffff, double:1.0361303E-317)
            long r3 = r3 & r5
            int r3 = (int) r3
            monitor-exit(r1)
            if (r2 > r3) goto L4d
            r1 = r2
        L25:
            h4.y r4 = r7.f2976s
            java.lang.Object r4 = r4.b(r1)
            v3.n.b(r4)
            j4.a$c r4 = (j4.a.c) r4
            if (r4 == r0) goto L48
        L32:
            java.lang.Thread$State r5 = r4.getState()
            java.lang.Thread$State r6 = java.lang.Thread.State.TERMINATED
            if (r5 == r6) goto L41
            java.util.concurrent.locks.LockSupport.unpark(r4)
            r4.join(r8)
            goto L32
        L41:
            j4.l r4 = r4.f2979m
            j4.d r5 = r7.f2975r
            r4.j(r5)
        L48:
            if (r1 == r3) goto L4d
            int r1 = r1 + 1
            goto L25
        L4d:
            j4.d r8 = r7.f2975r
            r8.b()
            j4.d r8 = r7.f2974q
            r8.b()
        L57:
            if (r0 == 0) goto L5f
            j4.h r8 = r0.e(r2)
            if (r8 != 0) goto L8b
        L5f:
            j4.d r8 = r7.f2974q
            java.lang.Object r8 = r8.e()
            j4.h r8 = (j4.h) r8
            if (r8 != 0) goto L8b
            j4.d r8 = r7.f2975r
            java.lang.Object r8 = r8.e()
            j4.h r8 = (j4.h) r8
            if (r8 != 0) goto L8b
            if (r0 == 0) goto L7a
            j4.a$d r8 = j4.a.d.f2991q
            r0.r(r8)
        L7a:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = k()
            r0 = 0
            r8.set(r7, r0)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = j()
            r8.set(r7, r0)
            return
        L8b:
            r7.q(r8)
            goto L57
        L8f:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: j4.a.r(long):void");
    }

    public final void t() {
        if (x() || w(this, 0L, 1, null)) {
            return;
        }
        x();
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.f2976s.a();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 1; i10 < iA; i10++) {
            c cVar = (c) this.f2976s.b(i10);
            if (cVar != null) {
                int i11 = cVar.f2979m.i();
                int i12 = b.f2977a[cVar.f2981o.ordinal()];
                if (i12 == 1) {
                    i7++;
                } else if (i12 == 2) {
                    i6++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i11);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i12 == 3) {
                    i5++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i11);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i12 == 4) {
                    i8++;
                    if (i11 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i11);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (i12 != 5) {
                        throw new i3.l();
                    }
                    i9++;
                }
            }
        }
        long j5 = f2967v.get(this);
        return this.f2973p + '@' + k0.b(this) + "[Pool Size {core = " + this.f2970m + ", max = " + this.f2971n + "}, Worker States {CPU = " + i5 + ", blocking = " + i6 + ", parked = " + i7 + ", dormant = " + i8 + ", terminated = " + i9 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f2974q.c() + ", global blocking queue size = " + this.f2975r.c() + ", Control State {created workers= " + ((int) (2097151 & j5)) + ", blocking tasks = " + ((int) ((4398044413952L & j5) >> 21)) + ", CPUs acquired = " + (this.f2970m - ((int) ((9223367638808264704L & j5) >> 42))) + "}]";
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public final class c extends Thread {

        /* renamed from: u, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f2978u = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");
        private volatile int indexInArray;

        /* renamed from: m, reason: collision with root package name */
        public final l f2979m;

        /* renamed from: n, reason: collision with root package name */
        private final z f2980n;
        private volatile Object nextParkedWorker;

        /* renamed from: o, reason: collision with root package name */
        public d f2981o;

        /* renamed from: p, reason: collision with root package name */
        private long f2982p;

        /* renamed from: q, reason: collision with root package name */
        private long f2983q;

        /* renamed from: r, reason: collision with root package name */
        private int f2984r;

        /* renamed from: s, reason: collision with root package name */
        public boolean f2985s;
        private volatile /* synthetic */ int workerCtl$volatile;

        private c() {
            setDaemon(true);
            setContextClassLoader(a.this.getClass().getClassLoader());
            this.f2979m = new l();
            this.f2980n = new z();
            this.f2981o = d.f2990p;
            this.nextParkedWorker = a.f2969x;
            int iNanoTime = (int) System.nanoTime();
            this.f2984r = iNanoTime == 0 ? 42 : iNanoTime;
        }

        private final void b(h hVar) {
            this.f2982p = 0L;
            if (this.f2981o == d.f2989o) {
                this.f2981o = d.f2988n;
            }
            if (!hVar.f3004n) {
                a.this.q(hVar);
                return;
            }
            if (r(d.f2988n)) {
                a.this.t();
            }
            a.this.q(hVar);
            a.j().addAndGet(a.this, -2097152L);
            if (this.f2981o != d.f2991q) {
                this.f2981o = d.f2990p;
            }
        }

        private final h c(boolean z4) {
            h hVarL;
            h hVarL2;
            if (z4) {
                boolean z5 = j(a.this.f2970m * 2) == 0;
                if (z5 && (hVarL2 = l()) != null) {
                    return hVarL2;
                }
                h hVarK = this.f2979m.k();
                if (hVarK != null) {
                    return hVarK;
                }
                if (!z5 && (hVarL = l()) != null) {
                    return hVarL;
                }
            } else {
                h hVarL3 = l();
                if (hVarL3 != null) {
                    return hVarL3;
                }
            }
            return s(3);
        }

        private final h d() {
            h hVarL = this.f2979m.l();
            if (hVarL != null) {
                return hVarL;
            }
            h hVar = (h) a.this.f2975r.e();
            return hVar == null ? s(1) : hVar;
        }

        private final boolean i() {
            return this.nextParkedWorker != a.f2969x;
        }

        private final void k() {
            if (this.f2982p == 0) {
                this.f2982p = System.nanoTime() + a.this.f2972o;
            }
            LockSupport.parkNanos(a.this.f2972o);
            if (System.nanoTime() - this.f2982p >= 0) {
                this.f2982p = 0L;
                t();
            }
        }

        private final h l() {
            if (j(2) == 0) {
                h hVar = (h) a.this.f2974q.e();
                return hVar != null ? hVar : (h) a.this.f2975r.e();
            }
            h hVar2 = (h) a.this.f2975r.e();
            return hVar2 != null ? hVar2 : (h) a.this.f2974q.e();
        }

        private final void m() {
            loop0: while (true) {
                boolean z4 = false;
                while (!a.this.isTerminated() && this.f2981o != d.f2991q) {
                    h hVarE = e(this.f2985s);
                    if (hVarE != null) {
                        this.f2983q = 0L;
                        b(hVarE);
                    } else {
                        this.f2985s = false;
                        if (this.f2983q == 0) {
                            q();
                        } else if (z4) {
                            r(d.f2989o);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f2983q);
                            this.f2983q = 0L;
                        } else {
                            z4 = true;
                        }
                    }
                }
                break loop0;
            }
            r(d.f2991q);
        }

        private final boolean p() {
            long j5;
            if (this.f2981o == d.f2987m) {
                return true;
            }
            a aVar = a.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterJ = a.j();
            do {
                j5 = atomicLongFieldUpdaterJ.get(aVar);
                if (((int) ((9223367638808264704L & j5) >> 42)) == 0) {
                    return false;
                }
            } while (!a.j().compareAndSet(aVar, j5, j5 - 4398046511104L));
            this.f2981o = d.f2987m;
            return true;
        }

        private final void q() {
            if (!i()) {
                a.this.o(this);
                return;
            }
            f2978u.set(this, -1);
            while (i() && f2978u.get(this) == -1 && !a.this.isTerminated() && this.f2981o != d.f2991q) {
                r(d.f2989o);
                Thread.interrupted();
                k();
            }
        }

        private final h s(int i5) {
            int i6 = (int) (a.j().get(a.this) & 2097151);
            if (i6 < 2) {
                return null;
            }
            int iJ = j(i6);
            a aVar = a.this;
            long jMin = Long.MAX_VALUE;
            for (int i7 = 0; i7 < i6; i7++) {
                iJ++;
                if (iJ > i6) {
                    iJ = 1;
                }
                c cVar = (c) aVar.f2976s.b(iJ);
                if (cVar != null && cVar != this) {
                    long jR = cVar.f2979m.r(i5, this.f2980n);
                    if (jR == -1) {
                        z zVar = this.f2980n;
                        h hVar = (h) zVar.f5627m;
                        zVar.f5627m = null;
                        return hVar;
                    }
                    if (jR > 0) {
                        jMin = Math.min(jMin, jR);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f2983q = jMin;
            return null;
        }

        private final void t() {
            a aVar = a.this;
            synchronized (aVar.f2976s) {
                try {
                    if (aVar.isTerminated()) {
                        return;
                    }
                    if (((int) (a.j().get(aVar) & 2097151)) <= aVar.f2970m) {
                        return;
                    }
                    if (f2978u.compareAndSet(this, -1, 1)) {
                        int i5 = this.indexInArray;
                        n(0);
                        aVar.p(this, i5, 0);
                        int andDecrement = (int) (a.j().getAndDecrement(aVar) & 2097151);
                        if (andDecrement != i5) {
                            Object objB = aVar.f2976s.b(andDecrement);
                            n.b(objB);
                            c cVar = (c) objB;
                            aVar.f2976s.c(i5, cVar);
                            cVar.n(i5);
                            aVar.p(cVar, andDecrement, i5);
                        }
                        aVar.f2976s.c(andDecrement, null);
                        x xVar = x.f2830a;
                        this.f2981o = d.f2991q;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final h e(boolean z4) {
            return p() ? c(z4) : d();
        }

        public final int f() {
            return this.indexInArray;
        }

        public final Object g() {
            return this.nextParkedWorker;
        }

        public final int j(int i5) {
            int i6 = this.f2984r;
            int i7 = i6 ^ (i6 << 13);
            int i8 = i7 ^ (i7 >> 17);
            int i9 = i8 ^ (i8 << 5);
            this.f2984r = i9;
            int i10 = i5 - 1;
            return (i10 & i5) == 0 ? i9 & i10 : (i9 & Integer.MAX_VALUE) % i5;
        }

        public final void n(int i5) {
            StringBuilder sb = new StringBuilder();
            sb.append(a.this.f2973p);
            sb.append("-worker-");
            sb.append(i5 == 0 ? "TERMINATED" : String.valueOf(i5));
            setName(sb.toString());
            this.indexInArray = i5;
        }

        public final void o(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean r(d dVar) {
            d dVar2 = this.f2981o;
            boolean z4 = dVar2 == d.f2987m;
            if (z4) {
                a.j().addAndGet(a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.f2981o = dVar;
            }
            return z4;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m();
        }

        public c(a aVar, int i5) {
            this();
            n(i5);
        }
    }
}
