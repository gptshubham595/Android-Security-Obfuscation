package z0;

import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q implements m0 {

    /* renamed from: d, reason: collision with root package name */
    public w1.i f3923d = w1.i.f3640e;

    /* renamed from: e, reason: collision with root package name */
    public float f3924e;

    /* renamed from: f, reason: collision with root package name */
    public float f3925f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v f3926g;

    public q(v vVar) {
        this.f3926g = vVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    @Override // z0.m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List N(java.lang.Object r12, o3.e r13) {
        /*
            r11 = this;
            z0.v r0 = r11.f3926g
            r0.d()
            b1.k0 r1 = r0.f3950d
            b1.n0 r2 = r1.G
            b1.e0 r2 = r2.f457d
            b1.e0 r3 = b1.e0.f344f
            b1.e0 r4 = b1.e0.f342d
            if (r2 == r4) goto L21
            if (r2 == r3) goto L21
            b1.e0 r5 = b1.e0.f343e
            if (r2 == r5) goto L21
            b1.e0 r5 = b1.e0.f345g
            if (r2 != r5) goto L1c
            goto L21
        L1c:
            java.lang.String r5 = "subcompose can only be used inside the measure or layout blocks"
            y0.a.b(r5)
        L21:
            i.f0 r5 = r0.f3955i
            java.lang.Object r6 = r5.g(r12)
            r7 = 0
            r8 = 1
            if (r6 != 0) goto L62
            i.f0 r6 = r0.f3958l
            java.lang.Object r6 = r6.j(r12)
            b1.k0 r6 = (b1.k0) r6
            if (r6 == 0) goto L46
            int r9 = r0.f3963q
            if (r9 <= 0) goto L3a
            goto L3f
        L3a:
            java.lang.String r9 = "Check failed."
            y0.a.b(r9)
        L3f:
            int r9 = r0.f3963q
            int r9 = r9 + (-1)
            r0.f3963q = r9
            goto L5f
        L46:
            r6 = r12
            s.t r6 = (s.t) r6
            b1.k0 r6 = r0.h(r6)
            if (r6 != 0) goto L5f
            int r6 = r0.f3952f
            b1.k0 r9 = new b1.k0
            r10 = 2
            r9.<init>(r10)
            r1.f419r = r8
            r1.y(r6, r9)
            r1.f419r = r7
            r6 = r9
        L5f:
            r5.l(r12, r6)
        L62:
            b1.k0 r6 = (b1.k0) r6
            java.util.List r5 = r1.m()
            int r9 = r0.f3952f
            if (r9 < 0) goto L79
            x.b r5 = (x.b) r5
            x.e r10 = r5.f3735d
            int r10 = r10.f3743f
            if (r9 >= r10) goto L79
            java.lang.Object r5 = r5.get(r9)
            goto L7a
        L79:
            r5 = 0
        L7a:
            if (r5 == r6) goto Lae
            java.util.List r5 = r1.m()
            x.b r5 = (x.b) r5
            x.e r5 = r5.f3735d
            int r5 = r5.i(r6)
            int r9 = r0.f3952f
            if (r5 < r9) goto L8d
            goto La3
        L8d:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Key \""
            r9.<init>(r10)
            r9.append(r12)
            java.lang.String r10 = "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item."
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            y0.a.a(r9)
        La3:
            int r9 = r0.f3952f
            if (r9 == r5) goto Lae
            r1.f419r = r8
            r1.I(r5, r9, r8)
            r1.f419r = r7
        Lae:
            int r1 = r0.f3952f
            int r1 = r1 + r8
            r0.f3952f = r1
            s.t r12 = (s.t) r12
            r0.g(r6, r12, r13)
            if (r2 == r4) goto Lc2
            if (r2 != r3) goto Lbd
            goto Lc2
        Lbd:
            java.util.List r12 = r6.k()
            return r12
        Lc2:
            b1.n0 r12 = r6.G
            b1.a1 r12 = r12.f469p
            java.util.List r12 = r12.R()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.q.N(java.lang.Object, o3.e):java.util.List");
    }

    @Override // z0.b0
    public final a0 g(int i4, int i5, Map map, o3.c cVar, o3.c cVar2) {
        if ((i4 & (-16777216)) != 0 || ((-16777216) & i5) != 0) {
            y0.a.b("Size(" + i4 + " x " + i5 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new p(i4, i5, map, cVar, this, this.f3926g, cVar2);
    }

    @Override // z0.b0
    public final w1.i getLayoutDirection() {
        return this.f3923d;
    }

    @Override // w1.c
    public final float i() {
        return this.f3925f;
    }

    @Override // w1.c
    public final float l() {
        return this.f3924e;
    }

    @Override // z0.b0
    public final boolean o() {
        b1.e0 e0Var = this.f3926g.f3950d.G.f457d;
        return e0Var == b1.e0.f345g || e0Var == b1.e0.f343e;
    }
}
