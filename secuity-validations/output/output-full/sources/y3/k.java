package y3;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class k extends b4.s {

    /* renamed from: e, reason: collision with root package name */
    public final c f3816e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f3817f;

    public k(long j4, k kVar, c cVar, int i4) {
        super(j4, kVar, i4);
        this.f3816e = cVar;
        this.f3817f = new AtomicReferenceArray(e.f3793b * 2);
    }

    @Override // b4.s
    public final int f() {
        return e.f3793b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0059, code lost:
    
        m(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x005c, code lost:
    
        if (r0 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005e, code lost:
    
        p3.g.b(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0061, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    @Override // b4.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(int r5, h3.i r6) {
        /*
            r4 = this;
            int r6 = y3.e.f3793b
            if (r5 < r6) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r5 = r5 - r6
        La:
            int r6 = r5 * 2
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r4.f3817f
            r1.get(r6)
        L11:
            java.lang.Object r6 = r4.k(r5)
            boolean r1 = r6 instanceof w3.i1
            y3.c r2 = r4.f3816e
            r3 = 0
            if (r1 != 0) goto L62
            boolean r1 = r6 instanceof y3.s
            if (r1 == 0) goto L21
            goto L62
        L21:
            b4.u r1 = y3.e.f3801j
            if (r6 == r1) goto L59
            b4.u r1 = y3.e.f3802k
            if (r6 != r1) goto L2a
            goto L59
        L2a:
            b4.u r1 = y3.e.f3798g
            if (r6 == r1) goto L11
            b4.u r1 = y3.e.f3797f
            if (r6 != r1) goto L33
            goto L11
        L33:
            b4.u r5 = y3.e.f3800i
            if (r6 == r5) goto L7c
            b4.u r5 = y3.e.f3795d
            if (r6 != r5) goto L3c
            goto L7c
        L3c:
            b4.u r5 = y3.e.f3803l
            if (r6 != r5) goto L41
            goto L7c
        L41:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "unexpected state: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L59:
            r4.m(r5, r3)
            if (r0 == 0) goto L7c
            p3.g.b(r2)
            return
        L62:
            if (r0 == 0) goto L67
            b4.u r1 = y3.e.f3801j
            goto L69
        L67:
            b4.u r1 = y3.e.f3802k
        L69:
            boolean r6 = r4.j(r5, r6, r1)
            if (r6 == 0) goto L11
            r4.m(r5, r3)
            r6 = r0 ^ 1
            r4.l(r5, r6)
            if (r0 == 0) goto L7c
            p3.g.b(r2)
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.k.g(int, h3.i):void");
    }

    public final boolean j(int i4, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i5 = (i4 * 2) + 1;
        do {
            atomicReferenceArray = this.f3817f;
            if (atomicReferenceArray.compareAndSet(i5, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i5) == obj);
        return false;
    }

    public final Object k(int i4) {
        return this.f3817f.get((i4 * 2) + 1);
    }

    public final void l(int i4, boolean z4) {
        long j4;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j5;
        if (z4) {
            c cVar = this.f3816e;
            p3.g.b(cVar);
            long j6 = (this.f632c * e.f3793b) + i4;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = c.f3784h;
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = c.f3783g;
            if (!cVar.t()) {
                while (atomicLongFieldUpdater3.get(cVar) <= j6) {
                }
                int i5 = e.f3794c;
                int i6 = 0;
                while (true) {
                    if (i6 < i5) {
                        long j7 = atomicLongFieldUpdater3.get(cVar);
                        if (j7 == (4611686018427387903L & atomicLongFieldUpdater2.get(cVar)) && j7 == atomicLongFieldUpdater3.get(cVar)) {
                            break;
                        } else {
                            i6++;
                        }
                    } else {
                        do {
                            j4 = atomicLongFieldUpdater2.get(cVar);
                        } while (!atomicLongFieldUpdater2.compareAndSet(cVar, j4, (j4 & 4611686018427387903L) + 4611686018427387904L));
                        while (true) {
                            long j8 = atomicLongFieldUpdater3.get(cVar);
                            atomicLongFieldUpdater = c.f3784h;
                            long j9 = atomicLongFieldUpdater.get(cVar);
                            long j10 = j9 & 4611686018427387903L;
                            boolean z5 = (j9 & 4611686018427387904L) != 0;
                            if (j8 == j10 && j8 == atomicLongFieldUpdater3.get(cVar)) {
                                break;
                            } else if (!z5) {
                                atomicLongFieldUpdater.compareAndSet(cVar, j9, 4611686018427387904L + j10);
                            }
                        }
                        do {
                            j5 = atomicLongFieldUpdater.get(cVar);
                        } while (!atomicLongFieldUpdater.compareAndSet(cVar, j5, j5 & 4611686018427387903L));
                    }
                }
            }
        }
        h();
    }

    public final void m(int i4, Object obj) {
        this.f3817f.set(i4 * 2, obj);
    }

    public final void n(int i4, Object obj) {
        this.f3817f.set((i4 * 2) + 1, obj);
    }
}
