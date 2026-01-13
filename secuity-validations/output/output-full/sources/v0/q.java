package v0;

import b1.d1;
import b1.v1;
import c1.w;
import c1.x2;
import java.util.ArrayList;
import w3.a1;
import w3.n0;
import w3.p0;
import w3.u;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q extends h0.l implements w1.c, v1 {

    /* renamed from: r, reason: collision with root package name */
    public Object f3516r;

    /* renamed from: s, reason: collision with root package name */
    public Object f3517s;

    /* renamed from: t, reason: collision with root package name */
    public n f3518t;

    /* renamed from: u, reason: collision with root package name */
    public a1 f3519u;

    /* renamed from: v, reason: collision with root package name */
    public final x.e f3520v;

    /* renamed from: w, reason: collision with root package name */
    public final x.e f3521w;

    /* renamed from: x, reason: collision with root package name */
    public final x.e f3522x;

    /* renamed from: y, reason: collision with root package name */
    public a0.m f3523y;

    public q(Object obj, Object obj2, n nVar) {
        this.f3516r = obj;
        this.f3517s = obj2;
        this.f3518t = nVar;
        a0.m mVar = o.f3514a;
        x.e eVar = new x.e(new p[16]);
        this.f3520v = eVar;
        this.f3521w = eVar;
        this.f3522x = new x.e(new p[16]);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.Collection, java.util.List] */
    @Override // b1.v1
    public final void L(a0.m mVar, f fVar, long j4) {
        h3.d dVar = null;
        if (this.f3519u == null) {
            b4.c cVarA = this.f1355e;
            if (cVarA == null) {
                cVarA = u.a(((w) b1.l.q(this)).getCoroutineContext().t(new p0((n0) ((w) b1.l.q(this)).getCoroutineContext().c(w3.q.f3700e))));
                this.f1355e = cVarA;
            }
            this.f3519u = u.i(cVarA, null, new x2(this, dVar, 2), 1);
        }
        Y(mVar, fVar);
        ?? r4 = mVar.f24b;
        int size = r4.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                mVar = null;
                break;
            } else if (!o.d.g((j) r4.get(i4))) {
                break;
            } else {
                i4++;
            }
        }
        this.f3523y = mVar;
    }

    @Override // h0.l
    public final void S() {
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041 A[Catch: all -> 0x0020, TRY_LEAVE, TryCatch #0 {all -> 0x0020, blocks: (B:6:0x000d, B:13:0x001a, B:14:0x001f, B:17:0x0022, B:20:0x002e, B:21:0x0038, B:23:0x0041), top: B:32:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(a0.m r4, v0.f r5) {
        /*
            r3 = this;
            x.e r4 = r3.f3521w
            monitor-enter(r4)
            x.e r0 = r3.f3522x     // Catch: java.lang.Throwable -> L57
            x.e r1 = r3.f3520v     // Catch: java.lang.Throwable -> L57
            int r2 = r0.f3743f     // Catch: java.lang.Throwable -> L57
            r0.d(r2, r1)     // Catch: java.lang.Throwable -> L57
            monitor-exit(r4)
            int r4 = r5.ordinal()     // Catch: java.lang.Throwable -> L20
            if (r4 == 0) goto L38
            r5 = 1
            if (r4 == r5) goto L22
            r5 = 2
            if (r4 != r5) goto L1a
            goto L38
        L1a:
            d3.d r4 = new d3.d     // Catch: java.lang.Throwable -> L20
            r4.<init>()     // Catch: java.lang.Throwable -> L20
            throw r4     // Catch: java.lang.Throwable -> L20
        L20:
            r4 = move-exception
            goto L51
        L22:
            x.e r4 = r3.f3522x     // Catch: java.lang.Throwable -> L20
            int r0 = r4.f3743f     // Catch: java.lang.Throwable -> L20
            int r0 = r0 - r5
            java.lang.Object[] r4 = r4.f3741d     // Catch: java.lang.Throwable -> L20
            int r5 = r4.length     // Catch: java.lang.Throwable -> L20
            if (r0 >= r5) goto L4b
        L2c:
            if (r0 < 0) goto L4b
            r5 = r4[r0]     // Catch: java.lang.Throwable -> L20
            v0.p r5 = (v0.p) r5     // Catch: java.lang.Throwable -> L20
            r5.getClass()     // Catch: java.lang.Throwable -> L20
            int r0 = r0 + (-1)
            goto L2c
        L38:
            x.e r4 = r3.f3522x     // Catch: java.lang.Throwable -> L20
            java.lang.Object[] r5 = r4.f3741d     // Catch: java.lang.Throwable -> L20
            int r4 = r4.f3743f     // Catch: java.lang.Throwable -> L20
            r0 = 0
        L3f:
            if (r0 >= r4) goto L4b
            r1 = r5[r0]     // Catch: java.lang.Throwable -> L20
            v0.p r1 = (v0.p) r1     // Catch: java.lang.Throwable -> L20
            r1.getClass()     // Catch: java.lang.Throwable -> L20
            int r0 = r0 + 1
            goto L3f
        L4b:
            x.e r4 = r3.f3522x
            r4.g()
            return
        L51:
            x.e r5 = r3.f3522x
            r5.g()
            throw r4
        L57:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.q.Y(a0.m, v0.f):void");
    }

    public final void Z() {
        a1 a1Var = this.f3519u;
        if (a1Var != null) {
            a1Var.x(new h0.n("Pointer input was reset"));
            this.f3519u = null;
        }
    }

    @Override // b1.j
    public final void c() {
        Z();
    }

    @Override // w1.c
    public final float i() {
        return b1.l.p(this).f426y.i();
    }

    @Override // w1.c
    public final float l() {
        return b1.l.p(this).f426y.l();
    }

    @Override // b1.v1
    public final void m() {
        Z();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Collection, java.util.List] */
    @Override // b1.v1
    public final void p() {
        a0.m mVar = this.f3523y;
        if (mVar == null) {
            return;
        }
        ?? r12 = mVar.f24b;
        int size = r12.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (((j) r12.get(i4)).f3486d) {
                ArrayList arrayList = new ArrayList(r12.size());
                int size2 = r12.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    j jVar = (j) r12.get(i5);
                    long j4 = jVar.f3483a;
                    long j5 = jVar.f3485c;
                    long j6 = jVar.f3484b;
                    float f4 = jVar.f3487e;
                    boolean z4 = jVar.f3486d;
                    arrayList.add(new j(j4, j6, j5, false, f4, j6, j5, z4, z4, jVar.f3491i, 0L));
                }
                a0.m mVar2 = new a0.m(arrayList, (d1) null);
                Y(mVar2, f.f3477d);
                Y(mVar2, f.f3478e);
                Y(mVar2, f.f3479f);
                this.f3523y = null;
                return;
            }
        }
    }
}
