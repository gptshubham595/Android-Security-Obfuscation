package e4;

import h4.a0;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class m extends a0 {

    /* renamed from: e, reason: collision with root package name */
    private final e f1992e;

    /* renamed from: f, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f1993f;

    public m(long j5, m mVar, e eVar, int i5) {
        super(j5, mVar, i5);
        this.f1992e = eVar;
        this.f1993f = new AtomicReferenceArray(f.f1966b * 2);
    }

    private final void E(int i5, Object obj) {
        z().set(i5 * 2, obj);
    }

    private final /* synthetic */ AtomicReferenceArray z() {
        return this.f1993f;
    }

    public final Object A(int i5) {
        return z().get(i5 * 2);
    }

    public final Object B(int i5) {
        return z().get((i5 * 2) + 1);
    }

    public final void C(int i5, boolean z4) {
        if (z4) {
            y().U0((this.f2456c * f.f1966b) + i5);
        }
        t();
    }

    public final Object D(int i5) {
        Object objA = A(i5);
        w(i5);
        return objA;
    }

    public final void F(int i5, Object obj) {
        z().set((i5 * 2) + 1, obj);
    }

    public final void G(int i5, Object obj) {
        E(i5, obj);
    }

    @Override // h4.a0
    public int r() {
        return f.f1966b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
    
        w(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0065, code lost:
    
        if (r0 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0067, code lost:
    
        r4 = y().f1960n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006d, code lost:
    
        if (r4 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006f, code lost:
    
        h4.w.a(r4, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0072, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    @Override // h4.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void s(int r4, java.lang.Throwable r5, m3.g r6) {
        /*
            r3 = this;
            int r5 = e4.f.f1966b
            if (r4 < r5) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r4 = r4 - r5
        La:
            java.lang.Object r5 = r3.A(r4)
        Le:
            java.lang.Object r1 = r3.B(r4)
            boolean r2 = r1 instanceof c4.j2
            if (r2 != 0) goto L73
            boolean r2 = r1 instanceof e4.x
            if (r2 == 0) goto L1b
            goto L73
        L1b:
            h4.d0 r2 = e4.f.j()
            if (r1 == r2) goto L62
            h4.d0 r2 = e4.f.i()
            if (r1 != r2) goto L28
            goto L62
        L28:
            h4.d0 r2 = e4.f.p()
            if (r1 == r2) goto Le
            h4.d0 r2 = e4.f.q()
            if (r1 != r2) goto L35
            goto Le
        L35:
            h4.d0 r4 = e4.f.f()
            if (r1 == r4) goto L99
            h4.d0 r4 = e4.f.f1968d
            if (r1 != r4) goto L40
            goto L99
        L40:
            h4.d0 r4 = e4.f.z()
            if (r1 != r4) goto L47
            goto L99
        L47:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "unexpected state: "
            r5.append(r6)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L62:
            r3.w(r4)
            if (r0 == 0) goto L99
            e4.e r4 = r3.y()
            u3.l r4 = r4.f1960n
            if (r4 == 0) goto L99
            h4.w.a(r4, r5, r6)
            return
        L73:
            if (r0 == 0) goto L7a
            h4.d0 r2 = e4.f.j()
            goto L7e
        L7a:
            h4.d0 r2 = e4.f.i()
        L7e:
            boolean r1 = r3.v(r4, r1, r2)
            if (r1 == 0) goto Le
            r3.w(r4)
            r1 = r0 ^ 1
            r3.C(r4, r1)
            if (r0 == 0) goto L99
            e4.e r4 = r3.y()
            u3.l r4 = r4.f1960n
            if (r4 == 0) goto L99
            h4.w.a(r4, r5, r6)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e4.m.s(int, java.lang.Throwable, m3.g):void");
    }

    public final boolean v(int i5, Object obj, Object obj2) {
        return l.a(z(), (i5 * 2) + 1, obj, obj2);
    }

    public final void w(int i5) {
        E(i5, null);
    }

    public final Object x(int i5, Object obj) {
        return z().getAndSet((i5 * 2) + 1, obj);
    }

    public final e y() {
        e eVar = this.f1992e;
        v3.n.b(eVar);
        return eVar;
    }
}
