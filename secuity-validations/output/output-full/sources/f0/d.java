package f0;

import i.n0;
import java.util.ArrayList;
import java.util.HashMap;
import v.n1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class d extends h {

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f1147n = new int[0];

    /* renamed from: e, reason: collision with root package name */
    public final o3.c f1148e;

    /* renamed from: f, reason: collision with root package name */
    public final o3.c f1149f;

    /* renamed from: g, reason: collision with root package name */
    public int f1150g;

    /* renamed from: h, reason: collision with root package name */
    public i.g0 f1151h;

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f1152i;

    /* renamed from: j, reason: collision with root package name */
    public m f1153j;

    /* renamed from: k, reason: collision with root package name */
    public int[] f1154k;

    /* renamed from: l, reason: collision with root package name */
    public int f1155l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1156m;

    public d(long j4, m mVar, o3.c cVar, o3.c cVar2) {
        super(j4, mVar);
        this.f1148e = cVar;
        this.f1149f = cVar2;
        this.f1153j = m.f1197h;
        this.f1154k = f1147n;
        this.f1155l = 1;
    }

    public final void A(long j4) {
        synchronized (p.f1209c) {
            this.f1153j = this.f1153j.e(j4);
        }
    }

    public void B(i.g0 g0Var) {
        this.f1151h = g0Var;
    }

    public d C(o3.c cVar, o3.c cVar2) throws Throwable {
        if (this.f1178c) {
            n1.a("Cannot use a disposed snapshot");
        }
        if (this.f1156m && this.f1179d < 0) {
            n1.b("Unsupported operation on a disposed or applied snapshot");
        }
        A(g());
        Object obj = p.f1209c;
        synchronized (obj) {
            try {
                long j4 = p.f1211e;
                long j5 = 1;
                p.f1211e = j4 + j5;
                p.f1210d = p.f1210d.e(j4);
                m mVarD = d();
                r(mVarD.e(j4));
                try {
                    e eVar = new e(j4, p.e(mVarD, g() + j5, j4), p.l(cVar, e(), true), p.b(cVar2, i()), this);
                    if (this.f1156m || this.f1178c) {
                        return eVar;
                    }
                    long jG = g();
                    synchronized (obj) {
                        long j6 = p.f1211e;
                        p.f1211e = j6 + j5;
                        s(j6);
                        p.f1210d = p.f1210d.e(g());
                    }
                    r(p.e(d(), jG + j5, g()));
                    return eVar;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // f0.h
    public final void b() {
        p.f1210d = p.f1210d.b(g()).a(this.f1153j);
    }

    @Override // f0.h
    public void c() {
        if (this.f1178c) {
            return;
        }
        this.f1178c = true;
        synchronized (p.f1209c) {
            o();
        }
        l();
    }

    @Override // f0.h
    public boolean f() {
        return false;
    }

    @Override // f0.h
    public int h() {
        return this.f1150g;
    }

    @Override // f0.h
    public o3.c i() {
        return this.f1149f;
    }

    @Override // f0.h
    public void k() {
        this.f1155l++;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    @Override // f0.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void l() {
        /*
            r17 = this;
            r0 = r17
            int r1 = r0.f1155l
            if (r1 <= 0) goto L7
            goto Lc
        L7:
            java.lang.String r1 = "no pending nested snapshots"
            v.n1.a(r1)
        Lc:
            int r1 = r0.f1155l
            int r1 = r1 + (-1)
            r0.f1155l = r1
            if (r1 != 0) goto L94
            boolean r1 = r0.f1156m
            if (r1 != 0) goto L94
            i.g0 r1 = r0.x()
            if (r1 == 0) goto L91
            boolean r2 = r0.f1156m
            if (r2 == 0) goto L27
            java.lang.String r2 = "Unsupported operation on a snapshot that has been applied"
            v.n1.b(r2)
        L27:
            r2 = 0
            r0.B(r2)
            long r2 = r0.g()
            java.lang.Object[] r4 = r1.f1509b
            long[] r1 = r1.f1508a
            int r5 = r1.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L91
            r7 = 0
        L39:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L8c
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = 0
        L53:
            if (r12 >= r10) goto L8a
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L86
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            f0.c0 r13 = (f0.c0) r13
            f0.e0 r13 = r13.a()
        L69:
            if (r13 == 0) goto L86
            long r14 = r13.f1160a
            int r16 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r16 == 0) goto L7d
            f0.m r6 = r0.f1153j
            java.lang.Long r14 = java.lang.Long.valueOf(r14)
            boolean r6 = e3.m.Y(r6, r14)
            if (r6 == 0) goto L83
        L7d:
            b.w r6 = f0.p.f1207a
            r14 = 0
            r13.f1160a = r14
        L83:
            f0.e0 r13 = r13.f1161b
            goto L69
        L86:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L53
        L8a:
            if (r10 != r11) goto L91
        L8c:
            if (r7 == r5) goto L91
            int r7 = r7 + 1
            goto L39
        L91:
            r0.a()
        L94:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.d.l():void");
    }

    @Override // f0.h
    public void m() {
        if (this.f1156m || this.f1178c) {
            return;
        }
        v();
    }

    @Override // f0.h
    public void n(c0 c0Var) {
        i.g0 g0VarX = x();
        if (g0VarX == null) {
            int i4 = n0.f1554a;
            g0VarX = new i.g0();
            B(g0VarX);
        }
        g0VarX.a(c0Var);
    }

    @Override // f0.h
    public final void p() {
        int length = this.f1154k.length;
        for (int i4 = 0; i4 < length; i4++) {
            p.u(this.f1154k[i4]);
        }
        o();
    }

    @Override // f0.h
    public void t(int i4) {
        this.f1150g = i4;
    }

    @Override // f0.h
    public h u(o3.c cVar) throws Throwable {
        if (this.f1178c) {
            n1.a("Cannot use a disposed snapshot");
        }
        if (this.f1156m && this.f1179d < 0) {
            n1.b("Unsupported operation on a disposed or applied snapshot");
        }
        long jG = g();
        A(g());
        Object obj = p.f1209c;
        synchronized (obj) {
            try {
                long j4 = p.f1211e;
                long j5 = 1;
                p.f1211e = j4 + j5;
                p.f1210d = p.f1210d.e(j4);
                try {
                    f fVar = new f(j4, p.e(d(), jG + j5, j4), p.l(cVar, e(), true), this);
                    if (this.f1156m || this.f1178c) {
                        return fVar;
                    }
                    long jG2 = g();
                    synchronized (obj) {
                        long j6 = p.f1211e;
                        p.f1211e = j6 + j5;
                        s(j6);
                        p.f1210d = p.f1210d.e(g());
                    }
                    r(p.e(d(), jG2 + j5, g()));
                    return fVar;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public final void v() {
        long j4;
        A(g());
        if (this.f1156m || this.f1178c) {
            return;
        }
        long jG = g();
        synchronized (p.f1209c) {
            long j5 = p.f1211e;
            j4 = 1;
            p.f1211e = j5 + j4;
            s(j5);
            p.f1210d = p.f1210d.e(g());
        }
        r(p.e(d(), jG + j4, g()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f0.v w() {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.d.w():f0.v");
    }

    public i.g0 x() {
        return this.f1151h;
    }

    @Override // f0.h
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public o3.c e() {
        return this.f1148e;
    }

    public final v z(long j4, i.g0 g0Var, HashMap map, m mVar) {
        ArrayList arrayList;
        ArrayList arrayListF0;
        ArrayList arrayList2;
        m mVar2;
        Object[] objArr;
        long[] jArr;
        m mVar3;
        Object[] objArr2;
        long[] jArr2;
        int i4;
        long j5;
        ArrayList arrayList3;
        e0 e0VarB;
        m mVarD = d().e(g()).d(this.f1153j);
        Object[] objArr3 = g0Var.f1509b;
        long[] jArr3 = g0Var.f1508a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i5 = 0;
            arrayList2 = null;
            arrayListF0 = null;
            while (true) {
                long j6 = jArr3[i5];
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    int i7 = 0;
                    while (i7 < i6) {
                        if ((j6 & 255) < 128) {
                            objArr2 = objArr3;
                            c0 c0Var = (c0) objArr3[(i5 << 3) + i7];
                            jArr2 = jArr3;
                            e0 e0VarA = c0Var.a();
                            i4 = i7;
                            ArrayList arrayList4 = arrayList2;
                            e0 e0VarS = p.s(e0VarA, j4, mVar);
                            if (e0VarS == null) {
                                mVar3 = mVarD;
                                arrayList3 = arrayListF0;
                                j5 = j6;
                            } else {
                                arrayList3 = arrayListF0;
                                j5 = j6;
                                e0 e0VarS2 = p.s(e0VarA, g(), mVarD);
                                if (e0VarS2 == null) {
                                    mVar3 = mVarD;
                                } else {
                                    mVar3 = mVarD;
                                    if (e0VarS2.f1160a != 1 && !e0VarS.equals(e0VarS2)) {
                                        e0 e0VarS3 = p.s(e0VarA, g(), d());
                                        if (e0VarS3 == null) {
                                            p.r();
                                            throw null;
                                        }
                                        if (map == null || (e0VarB = (e0) map.get(e0VarS)) == null) {
                                            e0VarB = c0Var.b(e0VarS2, e0VarS, e0VarS3);
                                        }
                                        if (e0VarB == null) {
                                            return new i();
                                        }
                                        if (!e0VarB.equals(e0VarS3)) {
                                            if (e0VarB.equals(e0VarS)) {
                                                ArrayList arrayList5 = arrayList4 == null ? new ArrayList() : arrayList4;
                                                arrayList5.add(new d3.h(c0Var, e0VarS.b(g())));
                                                arrayListF0 = arrayList3 == null ? new ArrayList() : arrayList3;
                                                arrayListF0.add(c0Var);
                                                arrayList2 = arrayList5;
                                            } else {
                                                arrayList2 = arrayList4 == null ? new ArrayList() : arrayList4;
                                                arrayList2.add(!e0VarB.equals(e0VarS2) ? new d3.h(c0Var, e0VarB) : new d3.h(c0Var, e0VarS2.b(g())));
                                            }
                                        }
                                        arrayListF0 = arrayList3;
                                    }
                                }
                            }
                            arrayList2 = arrayList4;
                            arrayListF0 = arrayList3;
                        } else {
                            mVar3 = mVarD;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i4 = i7;
                            j5 = j6;
                        }
                        j6 = j5 >> 8;
                        i7 = i4 + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        mVarD = mVar3;
                    }
                    mVar2 = mVarD;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i6 != 8) {
                        break;
                    }
                } else {
                    mVar2 = mVarD;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i5 == length) {
                    arrayList = arrayList2;
                    break;
                }
                i5++;
                jArr3 = jArr;
                objArr3 = objArr;
                mVarD = mVar2;
            }
        } else {
            arrayList = null;
            arrayListF0 = null;
        }
        arrayList2 = arrayList;
        if (arrayList2 != null) {
            v();
            int size = arrayList2.size();
            for (int i8 = 0; i8 < size; i8++) {
                d3.h hVar = (d3.h) arrayList2.get(i8);
                c0 c0Var2 = (c0) hVar.f1052d;
                e0 e0Var = (e0) hVar.f1053e;
                e0Var.f1160a = j4;
                synchronized (p.f1209c) {
                    e0Var.f1161b = c0Var2.a();
                    c0Var2.c(e0Var);
                }
            }
        }
        if (arrayListF0 != null) {
            int size2 = arrayListF0.size();
            for (int i9 = 0; i9 < size2; i9++) {
                g0Var.k((c0) arrayListF0.get(i9));
            }
            ArrayList arrayList6 = this.f1152i;
            if (arrayList6 != null) {
                arrayListF0 = e3.m.f0(arrayList6, arrayListF0);
            }
            this.f1152i = arrayListF0;
        }
        return j.f1185b;
    }
}
