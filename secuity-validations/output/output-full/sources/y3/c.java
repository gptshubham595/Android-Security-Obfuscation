package y3;

import b4.u;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import w3.i1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class c implements g {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f3781e = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus$volatile");

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f3782f = AtomicLongFieldUpdater.newUpdater(c.class, "receivers$volatile");

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f3783g = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd$volatile");

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f3784h = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3785i = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment$volatile");

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3786j = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment$volatile");

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3787k = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment$volatile");

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3788l = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause$volatile");

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3789m = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* renamed from: d, reason: collision with root package name */
    public final int f3790d;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public c(int i4) {
        this.f3790d = i4;
        if (i4 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i4 + ", should be >=0").toString());
        }
        k kVar = e.f3792a;
        this.bufferEnd$volatile = i4 != 0 ? i4 != Integer.MAX_VALUE ? i4 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f3783g.get(this);
        k kVar2 = new k(0L, null, this, 3);
        this.sendSegment$volatile = kVar2;
        this.receiveSegment$volatile = kVar2;
        if (t()) {
            kVar2 = e.f3792a;
            p3.g.c(kVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = kVar2;
        this._closeCause$volatile = e.f3810s;
    }

    public static final k b(c cVar, long j4, k kVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objB;
        c cVar2;
        k kVar2 = e.f3792a;
        d dVar = d.f3791l;
        loop0: while (true) {
            objB = b4.a.b(j4, kVar);
            if (!b4.a.e(objB)) {
                b4.s sVarC = b4.a.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3785i;
                    b4.s sVar = (b4.s) atomicReferenceFieldUpdater.get(cVar);
                    if (sVar.f632c >= sVarC.f632c) {
                        break loop0;
                    }
                    if (!sVarC.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(cVar, sVar, sVarC)) {
                        if (atomicReferenceFieldUpdater.get(cVar) != sVar) {
                            if (sVarC.e()) {
                                sVarC.d();
                            }
                        }
                    }
                    if (sVar.e()) {
                        sVar.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zE = b4.a.e(objB);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3782f;
        if (zE) {
            cVar.h();
            if (kVar.f632c * e.f3793b < atomicLongFieldUpdater.get(cVar)) {
                kVar.a();
                return null;
            }
        } else {
            k kVar3 = (k) b4.a.c(objB);
            long j5 = kVar3.f632c;
            if (j5 <= j4) {
                return kVar3;
            }
            long j6 = e.f3793b * j5;
            while (true) {
                long j7 = f3781e.get(cVar);
                long j8 = 1152921504606846975L & j7;
                if (j8 >= j6) {
                    cVar2 = cVar;
                    break;
                }
                cVar2 = cVar;
                if (f3781e.compareAndSet(cVar2, j7, (((int) (j7 >> 60)) << 60) + j8)) {
                    break;
                }
                cVar = cVar2;
            }
            if (j5 * e.f3793b < atomicLongFieldUpdater.get(cVar2)) {
                kVar3.a();
            }
        }
        return null;
    }

    public static final void c(c cVar, Object obj, w3.g gVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        gVar.n(r3.a.o(cVar.o()));
    }

    public static final int d(c cVar, k kVar, int i4, Object obj, long j4, Object obj2, boolean z4) {
        kVar.m(i4, obj);
        if (z4) {
            return cVar.A(kVar, i4, obj, j4, obj2, z4);
        }
        Object objK = kVar.k(i4);
        if (objK == null) {
            if (cVar.e(j4)) {
                if (kVar.j(i4, null, e.f3795d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (kVar.j(i4, null, obj2)) {
                    return 2;
                }
            }
        } else if (objK instanceof i1) {
            kVar.m(i4, null);
            if (cVar.x(objK, obj)) {
                kVar.n(i4, e.f3800i);
                return 0;
            }
            u uVar = e.f3802k;
            if (kVar.f3817f.getAndSet((i4 * 2) + 1, uVar) == uVar) {
                return 5;
            }
            kVar.l(i4, true);
            return 5;
        }
        return cVar.A(kVar, i4, obj, j4, obj2, z4);
    }

    public static void q(c cVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3784h;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(cVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public static boolean y(Object obj) {
        if (obj instanceof w3.f) {
            return e.a((w3.f) obj, d3.n.f1059a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public final int A(k kVar, int i4, Object obj, long j4, Object obj2, boolean z4) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        while (true) {
            Object objK = kVar.k(i4);
            if (objK == null) {
                if (!e(j4) || z4) {
                    if (z4) {
                        if (kVar.j(i4, null, e.f3801j)) {
                            kVar.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (kVar.j(i4, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (kVar.j(i4, null, e.f3795d)) {
                    break;
                }
            } else {
                if (objK != e.f3796e) {
                    u uVar = e.f3802k;
                    if (objK == uVar) {
                        kVar.m(i4, null);
                        return 5;
                    }
                    if (objK == e.f3799h) {
                        kVar.m(i4, null);
                        return 5;
                    }
                    if (objK == e.f3803l) {
                        kVar.m(i4, null);
                        h();
                        return 4;
                    }
                    kVar.m(i4, null);
                    if (objK instanceof s) {
                        objK = ((s) objK).f3820a;
                    }
                    if (x(objK, obj)) {
                        kVar.n(i4, e.f3800i);
                        return 0;
                    }
                    if (kVar.f3817f.getAndSet((i4 * 2) + 1, uVar) != uVar) {
                        kVar.l(i4, true);
                    }
                    return 5;
                }
                if (kVar.j(i4, objK, e.f3795d)) {
                    break;
                }
            }
        }
        return 1;
    }

    @Override // y3.q
    public final void a(CancellationException cancellationException) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        f(cancellationException, true);
    }

    public final boolean e(long j4) {
        return j4 < f3783g.get(this) || j4 < f3782f.get(this) + ((long) this.f3790d);
    }

    public final boolean f(Throwable th, boolean z4) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        c cVar;
        boolean z5;
        long j4;
        long j5;
        long j6;
        Object obj;
        long j7;
        long j8;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3781e;
        if (!z4) {
            cVar = this;
            break;
        }
        do {
            j8 = atomicLongFieldUpdater.get(this);
            if (((int) (j8 >> 60)) != 0) {
                cVar = this;
                break;
            }
            k kVar = e.f3792a;
            cVar = this;
        } while (!atomicLongFieldUpdater.compareAndSet(cVar, j8, (j8 & 1152921504606846975L) + (1 << 60)));
        u uVar = e.f3810s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3788l;
            if (atomicReferenceFieldUpdater.compareAndSet(this, uVar, th)) {
                z5 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != uVar) {
                z5 = false;
                break;
            }
        }
        if (z4) {
            do {
                j7 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(cVar, j7, (3 << 60) + (j7 & 1152921504606846975L)));
        } else {
            do {
                j4 = atomicLongFieldUpdater.get(this);
                int i4 = (int) (j4 >> 60);
                if (i4 == 0) {
                    j5 = j4 & 1152921504606846975L;
                    j6 = 2;
                } else {
                    if (i4 != 1) {
                        break;
                    }
                    j5 = j4 & 1152921504606846975L;
                    j6 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(cVar, j4, (j6 << 60) + j5));
        }
        h();
        if (z5) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3789m;
                obj = atomicReferenceFieldUpdater2.get(this);
                u uVar2 = obj == null ? e.f3808q : e.f3809r;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, uVar2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                p3.q.b(1, obj);
                ((o3.c) obj).h(n());
                return z5;
            }
        }
        return z5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x008d, code lost:
    
        r1 = (y3.k) ((b4.b) b4.b.f597b.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final y3.k g(long r13) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.c.g(long):y3.k");
    }

    public final void h() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        r(f3781e.get(this), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0177, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c2, code lost:
    
        c(r1, r4, r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0163 A[RETURN] */
    @Override // y3.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object i(h3.d r23, java.lang.Object r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.c.i(h3.d, java.lang.Object):java.lang.Object");
    }

    public final void j(long j4) {
        k kVar = (k) f3786j.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3782f;
            long j5 = atomicLongFieldUpdater.get(this);
            if (j4 < Math.max(this.f3790d + j5, f3783g.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j5, 1 + j5)) {
                long j6 = e.f3793b;
                long j7 = j5 / j6;
                int i4 = (int) (j5 % j6);
                if (kVar.f632c != j7) {
                    k kVarM = m(j7, kVar);
                    if (kVarM != null) {
                        kVar = kVarM;
                    }
                }
                k kVar2 = kVar;
                if (z(kVar2, i4, j5, null) != e.f3806o || j5 < p()) {
                    kVar2.a();
                }
                kVar = kVar2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x018e, code lost:
    
        q(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0191, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k() {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.c.k():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00be A[SYNTHETIC] */
    @Override // y3.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object l(java.lang.Object r16) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r15 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = y3.c.f3781e
            long r1 = r8.get(r15)
            r9 = 0
            boolean r3 = r15.r(r1, r9)
            r10 = 1
            r11 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            if (r3 == 0) goto L15
            r1 = r9
            goto L1b
        L15:
            long r1 = r1 & r11
            boolean r1 = r15.e(r1)
            r1 = r1 ^ r10
        L1b:
            y3.i r13 = y3.j.f3815a
            if (r1 == 0) goto L20
            return r13
        L20:
            b4.u r6 = y3.e.f3801j
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = y3.c.f3785i
            java.lang.Object r1 = r1.get(r15)
            y3.k r1 = (y3.k) r1
        L2a:
            long r2 = r8.getAndIncrement(r15)
            long r4 = r2 & r11
            boolean r7 = r15.r(r2, r9)
            int r14 = y3.e.f3793b
            long r2 = (long) r14
            long r11 = r4 / r2
            long r2 = r4 % r2
            int r2 = (int) r2
            long r9 = r1.f632c
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r3 == 0) goto L5d
            y3.k r3 = b(r15, r11, r1)
            if (r3 != 0) goto L5c
            if (r7 == 0) goto L54
            java.lang.Throwable r1 = r15.o()
            y3.h r2 = new y3.h
            r2.<init>(r1)
            return r2
        L54:
            r9 = 0
            r10 = 1
        L56:
            r11 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            goto L2a
        L5c:
            r1 = r3
        L5d:
            r0 = r15
            r3 = r16
            int r9 = d(r0, r1, r2, r3, r4, r6, r7)
            d3.n r3 = d3.n.f1059a
            if (r9 == 0) goto Lbe
            r10 = 1
            if (r9 == r10) goto Lbd
            r3 = 2
            if (r9 == r3) goto L9c
            r2 = 3
            if (r9 == r2) goto L94
            r2 = 4
            if (r9 == r2) goto L7d
            r2 = 5
            if (r9 == r2) goto L78
            goto L7b
        L78:
            r1.a()
        L7b:
            r9 = 0
            goto L56
        L7d:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = y3.c.f3782f
            long r2 = r2.get(r15)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L8a
            r1.a()
        L8a:
            java.lang.Throwable r1 = r15.o()
            y3.h r2 = new y3.h
            r2.<init>(r1)
            return r2
        L94:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "unexpected"
            r1.<init>(r2)
            throw r1
        L9c:
            if (r7 == 0) goto Lab
            r1.h()
            java.lang.Throwable r1 = r15.o()
            y3.h r2 = new y3.h
            r2.<init>(r1)
            return r2
        Lab:
            boolean r3 = r6 instanceof w3.i1
            if (r3 == 0) goto Lb2
            w3.i1 r6 = (w3.i1) r6
            goto Lb3
        Lb2:
            r6 = 0
        Lb3:
            if (r6 == 0) goto Lb9
            int r2 = r2 + r14
            r6.a(r1, r2)
        Lb9:
            r1.h()
            return r13
        Lbd:
            return r3
        Lbe:
            r1.a()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.c.l(java.lang.Object):java.lang.Object");
    }

    public final k m(long j4, k kVar) {
        Object objB;
        long j5;
        k kVar2 = e.f3792a;
        d dVar = d.f3791l;
        loop0: while (true) {
            objB = b4.a.b(j4, kVar);
            if (!b4.a.e(objB)) {
                b4.s sVarC = b4.a.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3786j;
                    b4.s sVar = (b4.s) atomicReferenceFieldUpdater.get(this);
                    if (sVar.f632c >= sVarC.f632c) {
                        break loop0;
                    }
                    if (!sVarC.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, sVar, sVarC)) {
                        if (atomicReferenceFieldUpdater.get(this) != sVar) {
                            if (sVarC.e()) {
                                sVarC.d();
                            }
                        }
                    }
                    if (sVar.e()) {
                        sVar.d();
                    }
                }
            } else {
                break;
            }
        }
        if (b4.a.e(objB)) {
            h();
            if (kVar.f632c * e.f3793b < p()) {
                kVar.a();
                return null;
            }
        } else {
            k kVar3 = (k) b4.a.c(objB);
            long j6 = kVar3.f632c;
            if (!t() && j4 <= f3783g.get(this) / e.f3793b) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3787k;
                    b4.s sVar2 = (b4.s) atomicReferenceFieldUpdater2.get(this);
                    if (sVar2.f632c >= j6 || !kVar3.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, sVar2, kVar3)) {
                        if (atomicReferenceFieldUpdater2.get(this) != sVar2) {
                            if (kVar3.e()) {
                                kVar3.d();
                            }
                        }
                    }
                    if (sVar2.e()) {
                        sVar2.d();
                    }
                }
            }
            if (j6 <= j4) {
                return kVar3;
            }
            long j7 = j6 * e.f3793b;
            do {
                j5 = f3782f.get(this);
                if (j5 >= j7) {
                    break;
                }
            } while (!f3782f.compareAndSet(this, j5, j7));
            if (j6 * e.f3793b < p()) {
                kVar3.a();
            }
        }
        return null;
    }

    public final Throwable n() {
        return (Throwable) f3788l.get(this);
    }

    public final Throwable o() {
        Throwable thN = n();
        return thN == null ? new m("Channel was closed") : thN;
    }

    public final long p() {
        return f3781e.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a2, code lost:
    
        r0 = (y3.k) ((b4.b) b4.b.f597b.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r(long r14, boolean r16) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.c.r(long, boolean):boolean");
    }

    public boolean s() {
        return false;
    }

    public final boolean t() {
        long j4 = f3783g.get(this);
        return j4 == 0 || j4 == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0194, code lost:
    
        r16 = r7;
        r3 = (y3.k) r3.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x019d, code lost:
    
        if (r3 != null) goto L83;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.c.toString():java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(long r5, y3.k r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.f632c
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            b4.b r0 = r7.b()
            y3.k r0 = (y3.k) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.c()
            if (r5 == 0) goto L22
            b4.b r5 = r7.b()
            y3.k r5 = (y3.k) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = y3.c.f3787k
            java.lang.Object r6 = r5.get(r4)
            b4.s r6 = (b4.s) r6
            long r0 = r6.f632c
            long r2 = r7.f632c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.i()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r5 = r6.e()
            if (r5 == 0) goto L49
            r6.d()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.e()
            if (r5 == 0) goto L22
            r7.d()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.c.u(long, y3.k):void");
    }

    public final Object v(h3.d dVar, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        w3.g gVar = new w3.g(1, r3.a.D(dVar));
        gVar.r();
        gVar.n(r3.a.o(o()));
        Object objQ = gVar.q();
        return objQ == i3.a.f1753d ? objQ : d3.n.f1059a;
    }

    public final void w(i1 i1Var, boolean z4) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Throwable thO;
        if (i1Var instanceof w3.f) {
            h3.d dVar = (h3.d) i1Var;
            if (z4) {
                thO = n();
                if (thO == null) {
                    thO = new l("Channel was closed");
                }
            } else {
                thO = o();
            }
            dVar.n(r3.a.o(thO));
            return;
        }
        if (!(i1Var instanceof b)) {
            throw new IllegalStateException(("Unexpected waiter: " + i1Var).toString());
        }
        b bVar = (b) i1Var;
        w3.g gVar = bVar.f3779e;
        p3.g.b(gVar);
        bVar.f3779e = null;
        bVar.f3778d = e.f3803l;
        Throwable thN = bVar.f3780f.n();
        if (thN == null) {
            gVar.n(Boolean.FALSE);
        } else {
            gVar.n(r3.a.o(thN));
        }
    }

    public final boolean x(Object obj, Object obj2) {
        if (!(obj instanceof b)) {
            if (obj instanceof w3.f) {
                return e.a((w3.f) obj, obj2, null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        b bVar = (b) obj;
        w3.g gVar = bVar.f3779e;
        p3.g.b(gVar);
        bVar.f3779e = null;
        bVar.f3778d = obj2;
        Boolean bool = Boolean.TRUE;
        bVar.f3780f.getClass();
        return e.a(gVar, bool, null);
    }

    public final Object z(k kVar, int i4, long j4, b bVar) {
        AtomicReferenceArray atomicReferenceArray = kVar.f3817f;
        Object objK = kVar.k(i4);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3781e;
        if (objK == null) {
            if (j4 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (bVar == null) {
                    return e.f3805n;
                }
                if (kVar.j(i4, objK, bVar)) {
                    k();
                    return e.f3804m;
                }
            }
        } else if (objK == e.f3795d && kVar.j(i4, objK, e.f3800i)) {
            k();
            Object obj = atomicReferenceArray.get(i4 * 2);
            kVar.m(i4, null);
            return obj;
        }
        while (true) {
            Object objK2 = kVar.k(i4);
            if (objK2 == null || objK2 == e.f3796e) {
                if (j4 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (kVar.j(i4, objK2, e.f3799h)) {
                        k();
                        return e.f3806o;
                    }
                } else {
                    if (bVar == null) {
                        return e.f3805n;
                    }
                    if (kVar.j(i4, objK2, bVar)) {
                        k();
                        return e.f3804m;
                    }
                }
            } else if (objK2 != e.f3795d) {
                u uVar = e.f3801j;
                if (objK2 == uVar) {
                    return e.f3806o;
                }
                if (objK2 == e.f3799h) {
                    return e.f3806o;
                }
                if (objK2 == e.f3803l) {
                    k();
                    return e.f3806o;
                }
                if (objK2 != e.f3798g && kVar.j(i4, objK2, e.f3797f)) {
                    boolean z4 = objK2 instanceof s;
                    if (z4) {
                        objK2 = ((s) objK2).f3820a;
                    }
                    if (y(objK2)) {
                        kVar.n(i4, e.f3800i);
                        k();
                        Object obj2 = atomicReferenceArray.get(i4 * 2);
                        kVar.m(i4, null);
                        return obj2;
                    }
                    kVar.n(i4, uVar);
                    kVar.h();
                    if (z4) {
                        k();
                    }
                    return e.f3806o;
                }
            } else if (kVar.j(i4, objK2, e.f3800i)) {
                k();
                Object obj3 = atomicReferenceArray.get(i4 * 2);
                kVar.m(i4, null);
                return obj3;
            }
        }
    }
}
