package w3;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class g0 extends h0 implements x {

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3669j = AtomicReferenceFieldUpdater.newUpdater(g0.class, Object.class, "_queue$volatile");

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3670k = AtomicReferenceFieldUpdater.newUpdater(g0.class, Object.class, "_delayed$volatile");

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f3671l = AtomicIntegerFieldUpdater.newUpdater(g0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    public final void A() {
        e0 e0VarB;
        f0 f0Var = (f0) f3670k.get(this);
        if (f0Var == null || b4.w.f637b.get(f0Var) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (f0Var) {
                try {
                    e0[] e0VarArr = f0Var.f638a;
                    e0 e0Var = e0VarArr != null ? e0VarArr[0] : null;
                    if (e0Var != null) {
                        e0VarB = ((jNanoTime - e0Var.f3660d) > 0L ? 1 : ((jNanoTime - e0Var.f3660d) == 0L ? 0 : -1)) >= 0 ? B(e0Var) : false ? f0Var.b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (e0VarB != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x004b, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean B(java.lang.Runnable r7) {
        /*
            r6 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = w3.g0.f3669j
            java.lang.Object r1 = r0.get(r6)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = w3.g0.f3671l
            int r2 = r2.get(r6)
            r3 = 0
            if (r2 == 0) goto L10
            return r3
        L10:
            r2 = 1
            if (r1 != 0) goto L22
        L13:
            r1 = 0
            boolean r1 = r0.compareAndSet(r6, r1, r7)
            if (r1 == 0) goto L1b
            goto L62
        L1b:
            java.lang.Object r1 = r0.get(r6)
            if (r1 == 0) goto L13
            goto L0
        L22:
            boolean r4 = r1 instanceof b4.n
            if (r4 == 0) goto L47
            r4 = r1
            b4.n r4 = (b4.n) r4
            int r5 = r4.a(r7)
            if (r5 == 0) goto L62
            if (r5 == r2) goto L35
            r0 = 2
            if (r5 == r0) goto L4b
            goto L0
        L35:
            b4.n r3 = r4.c()
        L39:
            boolean r2 = r0.compareAndSet(r6, r1, r3)
            if (r2 == 0) goto L40
            goto L0
        L40:
            java.lang.Object r2 = r0.get(r6)
            if (r2 == r1) goto L39
            goto L0
        L47:
            b4.u r4 = w3.u.f3717c
            if (r1 != r4) goto L4c
        L4b:
            return r3
        L4c:
            b4.n r3 = new b4.n
            r4 = 8
            r3.<init>(r4, r2)
            r4 = r1
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            r3.a(r4)
            r3.a(r7)
        L5c:
            boolean r4 = r0.compareAndSet(r6, r1, r3)
            if (r4 == 0) goto L63
        L62:
            return r2
        L63:
            java.lang.Object r4 = r0.get(r6)
            if (r4 == r1) goto L5c
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.g0.B(java.lang.Runnable):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean C() {
        /*
            r7 = this;
            e3.k r0 = r7.f3677h
            r1 = 1
            if (r0 == 0) goto La
            boolean r0 = r0.isEmpty()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 0
            if (r0 != 0) goto Lf
            goto L54
        Lf:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = w3.g0.f3670k
            java.lang.Object r0 = r0.get(r7)
            w3.f0 r0 = (w3.f0) r0
            if (r0 == 0) goto L27
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = b4.w.f637b
            int r0 = r3.get(r0)
            if (r0 != 0) goto L23
            r0 = r1
            goto L24
        L23:
            r0 = r2
        L24:
            if (r0 != 0) goto L27
            goto L54
        L27:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = w3.g0.f3669j
            java.lang.Object r0 = r0.get(r7)
            if (r0 != 0) goto L30
            goto L53
        L30:
            boolean r3 = r0 instanceof b4.n
            if (r3 == 0) goto L4f
            b4.n r0 = (b4.n) r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = b4.n.f622f
            long r3 = r3.get(r0)
            r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r5 = r5 & r3
            int r0 = (int) r5
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r3 = r3 & r5
            r5 = 30
            long r3 = r3 >> r5
            int r3 = (int) r3
            if (r0 != r3) goto L4e
            return r1
        L4e:
            return r2
        L4f:
            b4.u r3 = w3.u.f3717c
            if (r0 != r3) goto L54
        L53:
            return r1
        L54:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.g0.C():boolean");
    }

    public final void D(long j4, e0 e0Var) {
        int iB;
        Thread threadU;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3670k;
        if (f3671l.get(this) != 0) {
            iB = 1;
        } else {
            f0 f0Var = (f0) atomicReferenceFieldUpdater.get(this);
            if (f0Var == null) {
                f0 f0Var2 = new f0();
                f0Var2.f3662c = j4;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, f0Var2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                p3.g.b(obj);
                f0Var = (f0) obj;
            }
            iB = e0Var.b(j4, f0Var, this);
        }
        if (iB != 0) {
            if (iB == 1) {
                y(j4, e0Var);
                return;
            } else {
                if (iB != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        f0 f0Var3 = (f0) atomicReferenceFieldUpdater.get(this);
        if (f0Var3 != null) {
            synchronized (f0Var3) {
                e0[] e0VarArr = f0Var3.f638a;
                e0Var = e0VarArr != null ? e0VarArr[0] : null;
            }
        }
        if (e0Var != e0Var || Thread.currentThread() == (threadU = u())) {
            return;
        }
        LockSupport.unpark(threadU);
    }

    @Override // w3.x
    public final void e(long j4, g gVar) {
        long j5 = j4 > 0 ? j4 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j4 : 0L;
        if (j5 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            d0 d0Var = new d0(this, j5 + jNanoTime, gVar);
            D(jNanoTime, d0Var);
            gVar.u(new e(1, d0Var));
        }
    }

    @Override // w3.p
    public final void i(h3.i iVar, Runnable runnable) {
        z(runnable);
    }

    @Override // w3.h0
    public void shutdown() {
        e0 e0VarB;
        d1.f3657a.set(null);
        f3671l.set(this, 1);
        b4.u uVar = u.f3717c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3669j;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (!(obj instanceof b4.n)) {
                    if (obj != uVar) {
                        b4.n nVar = new b4.n(8, true);
                        nVar.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((b4.n) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, uVar)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (w() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            f0 f0Var = (f0) f3670k.get(this);
            if (f0Var == null) {
                return;
            }
            synchronized (f0Var) {
                e0VarB = b4.w.f637b.get(f0Var) > 0 ? f0Var.b(0) : null;
            }
            if (e0VarB == null) {
                return;
            } else {
                y(jNanoTime, e0VarB);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r7 = null;
     */
    @Override // w3.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long w() {
        /*
            r10 = this;
            b4.u r0 = w3.u.f3717c
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = w3.g0.f3669j
            boolean r2 = r10.x()
            r3 = 0
            if (r2 == 0) goto Le
            goto Lb4
        Le:
            r10.A()
        L11:
            java.lang.Object r2 = r1.get(r10)
            r5 = 0
            if (r2 != 0) goto L1a
        L18:
            r7 = r5
            goto L4a
        L1a:
            boolean r6 = r2 instanceof b4.n
            if (r6 == 0) goto L3e
            r6 = r2
            b4.n r6 = (b4.n) r6
            java.lang.Object r7 = r6.d()
            b4.u r8 = b4.n.f623g
            if (r7 == r8) goto L2c
            java.lang.Runnable r7 = (java.lang.Runnable) r7
            goto L4a
        L2c:
            b4.n r6 = r6.c()
        L30:
            boolean r5 = r1.compareAndSet(r10, r2, r6)
            if (r5 == 0) goto L37
            goto L11
        L37:
            java.lang.Object r5 = r1.get(r10)
            if (r5 == r2) goto L30
            goto L11
        L3e:
            if (r2 != r0) goto L41
            goto L18
        L41:
            boolean r6 = r1.compareAndSet(r10, r2, r5)
            if (r6 == 0) goto Lb9
            r7 = r2
            java.lang.Runnable r7 = (java.lang.Runnable) r7
        L4a:
            if (r7 == 0) goto L50
            r7.run()
            return r3
        L50:
            e3.k r2 = r10.f3677h
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r2 != 0) goto L5b
        L59:
            r8 = r6
            goto L63
        L5b:
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L62
            goto L59
        L62:
            r8 = r3
        L63:
            int r2 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            goto Lb4
        L68:
            java.lang.Object r1 = r1.get(r10)
            if (r1 == 0) goto L90
            boolean r2 = r1 instanceof b4.n
            if (r2 == 0) goto L8d
            b4.n r1 = (b4.n) r1
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = b4.n.f622f
            long r0 = r0.get(r1)
            r8 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r8 = r8 & r0
            int r2 = (int) r8
            r8 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r0 = r0 & r8
            r8 = 30
            long r0 = r0 >> r8
            int r0 = (int) r0
            if (r2 != r0) goto L8c
            goto L90
        L8c:
            return r3
        L8d:
            if (r1 != r0) goto Lb4
            goto Lb8
        L90:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = w3.g0.f3670k
            java.lang.Object r0 = r0.get(r10)
            w3.f0 r0 = (w3.f0) r0
            if (r0 == 0) goto Lb8
            monitor-enter(r0)
            w3.e0[] r1 = r0.f638a     // Catch: java.lang.Throwable -> La3
            if (r1 == 0) goto La5
            r2 = 0
            r5 = r1[r2]     // Catch: java.lang.Throwable -> La3
            goto La5
        La3:
            r1 = move-exception
            goto Lb6
        La5:
            monitor-exit(r0)
            if (r5 != 0) goto La9
            goto Lb8
        La9:
            long r0 = r5.f3660d
            long r5 = java.lang.System.nanoTime()
            long r0 = r0 - r5
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 >= 0) goto Lb5
        Lb4:
            return r3
        Lb5:
            return r0
        Lb6:
            monitor-exit(r0)
            throw r1
        Lb8:
            return r6
        Lb9:
            java.lang.Object r6 = r1.get(r10)
            if (r6 == r2) goto L41
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.g0.w():long");
    }

    public void z(Runnable runnable) {
        A();
        if (!B(runnable)) {
            v.f3727m.z(runnable);
            return;
        }
        Thread threadU = u();
        if (Thread.currentThread() != threadU) {
            LockSupport.unpark(threadU);
        }
    }
}
